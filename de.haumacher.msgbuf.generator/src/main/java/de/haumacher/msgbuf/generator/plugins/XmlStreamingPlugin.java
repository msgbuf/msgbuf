/*
 * Copyright (c) 2022 Bernhard Haumacher et al. All Rights Reserved.
 */
package de.haumacher.msgbuf.generator.plugins;

import static de.haumacher.msgbuf.generator.CodeConvention.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import de.haumacher.msgbuf.generator.AbstractMessageGenerator;
import de.haumacher.msgbuf.generator.CodeConvention;
import de.haumacher.msgbuf.generator.GeneratorPlugin;
import de.haumacher.msgbuf.generator.ast.CustomType;
import de.haumacher.msgbuf.generator.ast.Definition;
import de.haumacher.msgbuf.generator.ast.EnumDef;
import de.haumacher.msgbuf.generator.ast.Field;
import de.haumacher.msgbuf.generator.ast.MessageDef;
import de.haumacher.msgbuf.generator.ast.Option;
import de.haumacher.msgbuf.generator.ast.PrimitiveType;
import de.haumacher.msgbuf.generator.ast.StringOption;
import de.haumacher.msgbuf.generator.ast.Type;
import de.haumacher.msgbuf.generator.common.MsgBufJsonProtocol;
import de.haumacher.msgbuf.generator.common.Util;
import de.haumacher.msgbuf.generator.util.CodeUtil;
import de.haumacher.msgbuf.generator.util.FileGenerator;

/**
 * {@link GeneratorPlugin} generating XML reading code for the {@link javax.xml.stream.XMLStreamReader} interface.
 */
public class XmlStreamingPlugin implements GeneratorPlugin {

	/**
	 * Name of the XML format.
	 *
	 * @see #addFormats(Map, Set)
	 */
	public static final String XML_FORMAT = "XML";
	
	private boolean _noXmlNames;

	@Override
	public void init(Map<String, Option> options) {
		_noXmlNames = noXmlNames(options);
	}
	
	@Override
	public void addFormats(Map<String, Option> options, Set<String> formats) {
		if (!noXml(options)) {
			formats.add(XML_FORMAT);
		}
	}

	@Override
	public void addFieldFormats(Map<String, Option> options, Field field, Set<String> formats) {
		// Maps are not supported in XML.
		if (!noXml(options) && xmlSerialized(field) && field.getType().kind() != Type.TypeKind.MAP_TYPE) {
			formats.add(XML_FORMAT);
		}
	}

	/**
	 * Whether the given field is written and read in XML format.
	 *
	 * <p>
	 * Like in JSON and binary format, transient and derived fields (container and reverse
	 * references) are not serialized. Readers skip such attributes and elements in documents of
	 * earlier versions.
	 * </p>
	 */
	static boolean xmlSerialized(Field field) {
		return !field.isTransient() && !field.isDerived();
	}

	@Override
	public void addTypeIds(Map<String, Option> options, MessageDef def, Map<String, String> typeIds) {
		if (!noXml(options)) {
			typeIds.put("XML element name (@XmlName)", xmlTypeName(def, noXmlNames(options)));
		}
	}

	@Override
	public void addInterfaces(Map<String, Option> options, MessageDef def, List<String> generalizations) {
		if (noXml(options)) {
			return;
		}

		if (!def.hasExtends()) {
			generalizations.add("de.haumacher.msgbuf.xml.XmlSerializable");
		}
	}
	
	@Override
	public FileGenerator messageInterfaceContents(Map<String, Option> options, MessageDef def) {
		if (noXml(options)) {
			return GeneratorPlugin.super.messageInterfaceContents(options, def);
		}

		return new AbstractMessageGenerator(options) {
			@Override
			protected void generate() {
				if (isOpenWorld(options) && def.isAbstract() && !def.hasExtends()) {
					nl();
					line("/** Registry for dynamically registered subtypes by their XML element names. */");
					line("static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends " + qTypeName(def) + ">> " + XML_REGISTRY + " = new java.util.HashMap<>();");
					nl();
					line("/**");
					line(" * Registers a subtype factory for reading elements with the given name in XML format.");
					line(" */");
					line("static void " + REGISTER_XML + "(String elementName, de.haumacher.msgbuf.data.Factory<? extends " + qTypeName(def) + "> factory) {");
					{
						line(XML_REGISTRY + ".put(elementName, factory);");
					}
					line("}");
				}

				nl();
				line("/** Creates a new {@link " + typeName(def) + "} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */");
				line("public static " + typeName(def) + " " + readerMethod(def) + "(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
				{
					line("in.nextTag();");
					line("return " + qImplName(def) + "." + readXmlContent(def) + "(in);");
				}
				line("}");
			}
		};
	}

	@Override
	public FileGenerator messageImplContents(Map<String, Option> options, MessageDef def) {
		if (noXml(options)) {
			return GeneratorPlugin.super.messageImplContents(options, def);
		}
		
		return new AbstractMessageGenerator(options) {
			@Override
			protected void generate() {
				nl();
				line("/** XML element name representing a {@link " + qTypeName(def) + "} type. */");
				line("public static final String " + xmlTypeNameConstant(def) + " = \"" + xmlTypeName(def) + "\";");
				
				for (Field field : def.getFields()) {
					if (!xmlSerialized(field)) {
						continue;
					}
					nl();
					line("/** XML attribute or element name of a {@link #" + getterName(field) + "} property. */");
					line("private static final String " + xmlFieldNameConstant(field) + " = \"" + xmlFieldName(field) + "\";");
				}

				if (!def.isAbstract()) {
					nl();
					line("@Override");
					line("public String getXmlTagName() {");
					{
						line("return " + xmlTypeNameConstant(def) + ";");
					}
					line("}");
				}
				
				if (!def.hasExtends()) {
					nl();
					line("@Override");
					line("public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {");
					{
						line("writeAttributes(out);");
						line("writeElements(out);");
					}
					line("}");
				}
				
				nl();
				line("/** Serializes all fields that are written as XML attributes. */");
				if (def.hasExtends()) {
					line("@Override");
				}
				line("protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {");
				{
					if (def.hasExtends()) {
						line("super.writeAttributes(out);");
					}
					for (Field field : def.getFields()) {
						if (!xmlSerialized(field)) {
							continue;
						}
						if (field.getType().kind() == Type.TypeKind.PRIMITIVE_TYPE || isEnum(field.getType())) {
							// A missing value is omitted (a missing JSON value is written as JSON null).
							boolean omitMissing = Util.isNullable(field) && !isJson(field);
							// The default value of a bytes field is null, even if it is not nullable.
							boolean omitNull = !Util.isNullable(field) && Util.isSingleBytes(field);
							if (isTextList(field)) {
								writeTextListAttribute(field);
								continue;
							}
							if (isText(field)) {
								writeTextAttribute(field);
								continue;
							}
							if (omitMissing) {
								line("if (" + CodeConvention.hasName(field) + "()) {");
							} else if (omitNull) {
								line("if (" + CodeConvention.getterName(field) + "() != null) {");
							}
							line("out.writeAttribute(" + xmlFieldNameConstant(field) + ", " + asString(field, CodeConvention.getterName(field) + "()") + ");");
							if (omitMissing || omitNull) {
								line("}");
							}
						}
					}
				}
				line("}");

				nl();
				line("/** Serializes all fields that are written as XML elements. */");
				if (def.hasExtends()) {
					line("@Override");
				}
				line("protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {");
				{
					if (def.hasExtends()) {
						line("super.writeElements(out);");
					}

					boolean hasElementFields = false;
					for (Field field : def.getFields()) {
						if (!xmlSerialized(field)) {
							continue;
						}
						if (isTextList(field)) {
							hasElementFields = true;
							writeTextListElement(field);
							continue;
						}
						if (isText(field)) {
							hasElementFields = true;
							writeTextElement(field);
							continue;
						}
						Type type = field.getType();
						switch (type.kind()) {
							case PRIMITIVE_TYPE: {
								continue;
							}
							
							case CUSTOM_TYPE: {
								Definition typeDefinition = ((CustomType) type).getDefinition();
								if (typeDefinition instanceof EnumDef) {
									continue;
								}

								hasElementFields = true;
								boolean nullable = Util.isNullable(field);
								if (nullable) {
									line("if (" + CodeConvention.hasName(field) + "()" + ") {");
								}
								{
									line("out.writeStartElement(" + xmlFieldNameConstant(field) + ");");
									if (field.isRepeated()) {
										line("for (" + qTypeName(typeDefinition) + " element : " + getterName(field) + "()) {");
										{
											line("element.writeTo(out);");
										}
										line("}");
									} else {
										if (((MessageDef) typeDefinition).isAbstract()) {
											// Create element encoding the type.
											line(CodeConvention.getterName(field) + "()" + ".writeTo(out);");
										} else {
											// Embed into field element.
											line(CodeConvention.getterName(field) + "()" + ".writeContent(out);");
										}
									}
									line("out.writeEndElement();");
								}
								if (nullable) {
									line("}");
								}
							}
						}
					}
					
					if (!hasElementFields) {
						line("// No element fields.");
					}
				}
				line("}");
				
				nl();
				line("/** Creates a new {@link " + qTypeName(def) + "} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */");
				line("public static " + implName(def) + " " + readXmlContent(def) + "(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
				{
					if (def.isAbstract()) {
						line("switch (in.getLocalName()) {");
						{
							for (MessageDef specialization : concreteSpecializations(def)) {
								line("case " + xmlTypeNameRef(specialization) + ": {");
								{
									line("return " + qImplName(specialization) + "." + readXmlContent(specialization) + "(in);");
								}
								line("}");
								nl();
							}
							
							line("default: {");
							{
								if (isOpenWorld(options)) {
									// Types of other files are only known through the registry of the hierarchy root.
									String root = qTypeName(openWorldRoot(def));
									line("de.haumacher.msgbuf.data.Factory<? extends " + root + "> factory = " + root + "." + XML_REGISTRY + ".get(in.getLocalName());");
									line(root + " instance = factory == null ? null : factory.create();");
									line("if (instance instanceof " + implName(def) + ") {");
									{
										line(implName(def) + " result = (" + implName(def) + ") instance;");
										line("result.readContentXml(in);");
										line("return result;");
									}
									line("}");
								}
								line("internalSkipUntilMatchingEndElement(in);");
								line("return null;");
							}
							line("}");
						}
						line("}");
					} else {
						line(implName(def) + " result = new " + implName(def) + "();");
						line("result.readContentXml(in);");
						line("return result;");
					}
				}
				line("}");
				
				if (!def.hasExtends()) {
					nl();
					line("/** Reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */");
					line("protected final void readContentXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
					{
						line("for (int n = 0, cnt = in.getAttributeCount(); n < cnt; n++) {");
						{
							line("String name = in.getAttributeLocalName(n);");
							line("String value = in.getAttributeValue(n);");
							nl();
							line("readFieldXmlAttribute(name, value);");
						}
						line("}");
						
						line("while (true) {");
						{
							line("int event = in.nextTag();");
							line("if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {");
							{
								line("break;");
							}
							line("}");
							line("assert event == javax.xml.stream.XMLStreamConstants.START_ELEMENT;");
							nl();
							
							line("String localName = in.getLocalName();");
							line("readFieldXmlElement(in, localName);");
						}
						line("}");
					}
					line("}");
				}
				
				nl();
				if (def.hasExtends()) {
					line("@Override");
				} else {
					line("/** Parses the given attribute value and assigns it to the field with the given name. */");
				}
				line("protected void readFieldXmlAttribute(String name, String value) {");
				{
					line("switch (name) {");
					{
						for (Field field : def.getFields()) {
							if (!xmlSerialized(field)) {
								continue;
							}
							if (field.getType().kind() == Type.TypeKind.PRIMITIVE_TYPE || isEnum(field.getType())) {
								line("case " + xmlFieldNameConstant(field) + ": {");
								{
									line(setterName(field) + "(" + fromString(field, "value") + ");");
									line("break;");
								}
								line("}");
							}
						}

						line("default: {");
						{
							if (def.hasExtends()) {
								line("super.readFieldXmlAttribute(name, value);");
							} else {
								line("// Skip unknown attribute.");
							}
						}
						line("}");
					}
					line("}");
				}
				line("}");

				List<Field> repeatedFields = new ArrayList<>();
				
				nl();
				if (def.hasExtends()) {
					line("@Override");
				} else {
					line("/** Reads the element under the cursor and assigns its contents to the field with the given name. */");
				}
				line("protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {");
				{
					line("switch (localName) {");
					{
						Set<String> names = new HashSet<>();
						for (Field field : def.getFields()) {
							if (!xmlSerialized(field)) {
								continue;
							}
							if (!names.add(xmlFieldName(field))) {
								System.err.println("ERROR: Ambiguous element name '" + xmlFieldName(field) + "' in type '" + def.getName() + "'.");
								continue;
							}
							
							Type type = field.getType();
							
							switch (type.kind()) {
								case PRIMITIVE_TYPE: {
									readPrimitiveXmlElement(field);
									break;
								}
								
								case CUSTOM_TYPE: {
									Definition typeDefinition = ((CustomType) type).getDefinition();
									if (typeDefinition instanceof EnumDef) {
										readPrimitiveXmlElement(field);
										break;
									}
									
									if (field.getOptions().get("Embedded") != null) {
										if (!(typeDefinition instanceof MessageDef)) {
											System.err.println("ERROR: Only other messages can be embedded from '" + field.getName() + "'.");
											continue;
										}
										
										for (MessageDef targetDef : concreteSpecializations((MessageDef) typeDefinition)) {
											if (!names.add(xmlTypeName(targetDef))) {
												System.err.println("ERROR: Ambiguous element name '" + xmlTypeName(targetDef) + "' in type '" + def.getName() + "'.");
												continue;
											}
											line("case " + qImplName(targetDef) + "." + xmlTypeNameConstant(targetDef) + ": {");
											{
												line((field.isRepeated() ? adderName(field) : setterName(field)) + "(" + qImplName(targetDef) + "." + readXmlContent(targetDef) + "(in));");
												line("break;");
											}
											line("}");
										}
									}
									
									if (typeDefinition instanceof MessageDef) {
										line("case " + xmlFieldNameConstant(field) + ": {");
										if (field.isRepeated()) {
											repeatedFields.add(field);
											line(readListFieldMethod(field) + "(in);");
										} else {
											MessageDef targetDef = (MessageDef) typeDefinition;
											if (targetDef.isAbstract()) {
												// Polymorphic field requires wrapper element.
												line("in.nextTag();");
												line(setterName(field) + "(" + qImplName(targetDef) + "." + readXmlContent(targetDef) + "(in)" + ");"); 
												line("internalSkipUntilMatchingEndElement(in);");
											} else {
												line(setterName(field) + "(" + qImplName(targetDef) + "." + readXmlContent(targetDef) + "(in)" + ");"); 
											}
										}
										line("break;");
										line("}");
									}
									break;
								}
								
								case MAP_TYPE: {
									System.err.println("ERROR: Map types not supported in XML: " + field.getName());
									break;
								}
							}
						}
						
						line("default: {");
						{
							if (def.hasExtends()) {
								line("super.readFieldXmlElement(in, localName);");
							} else {
								line("internalSkipUntilMatchingEndElement(in);");
							}
						}
						line("}");
					}
					line("}");
				}
				line("}");
				
				if (!def.hasExtends()) {
					nl();
					line("protected static final void internalSkipUntilMatchingEndElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
					{
						line("int level = 0;");
						line("while (true) {");
						{
							line("switch (in.next()) {");
							{
								line("case javax.xml.stream.XMLStreamConstants.START_ELEMENT: level++; break;");
								line("case javax.xml.stream.XMLStreamConstants.END_ELEMENT: if (level == 0) { return; } else { level--; break; }");
							}
							line("}");
						}
						line("}");
					}
					line("}");
				}				

				if (def.getFields().stream().anyMatch(field -> xmlSerialized(field) && (isText(field) || isTextList(field)))) {
					generateTextHelper();
				}
				if (def.getFields().stream().anyMatch(field -> xmlSerialized(field) && isTextList(field))) {
					generateTextListHelpers();
				}

				for (Field field : repeatedFields) {
					nl();
					line("private void " + readListFieldMethod(field) +"(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
					{
						line("while (true) {");
						{
							line("int event = in.nextTag();");
							line("if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {");
							{
								line("break;");
							}
							line("}");
							nl();
							
							MessageDef targetMessage = (MessageDef) ((CustomType) field.getType()).getDefinition();
							
							line(adderName(field) + "(" + qImplName(targetMessage) + "." + readXmlContent(targetMessage) + "(in));");
						}
						line("}");
					}
					line("}");
				}
			}

			/**
			 * Writes a text as attribute, if it survives this form.
			 *
			 * @see #writeTextElement(Field)
			 */
			private void writeTextAttribute(Field field) {
				String value = CodeConvention.getterName(field) + "()";
				line("if (" + hasCondition(field) + IS_TEXT_ATTRIBUTE + "(" + value + ")) {");
				{
					line("out.writeAttribute(" + xmlFieldNameConstant(field) + ", " + value + ");");
				}
				line("}");
			}

			/**
			 * Writes a text as element, if it does not survive the attribute form.
			 *
			 * @see #writeTextAttribute(Field)
			 */
			private void writeTextElement(Field field) {
				String value = CodeConvention.getterName(field) + "()";
				line("if (" + hasCondition(field) + "!" + IS_TEXT_ATTRIBUTE + "(" + value + ")) {");
				{
					line("out.writeStartElement(" + xmlFieldNameConstant(field) + ");");
					line("out.writeCharacters(" + value + ");");
					line("out.writeEndElement();");
				}
				line("}");
			}

			private String hasCondition(Field field) {
				return Util.isNullable(field) ? CodeConvention.hasName(field) + "() && " : "";
			}

			/**
			 * Generates the helper method for texts, see {@link #generateTextListHelpers()}.
			 */
			private void generateTextHelper() {
				nl();
				line("/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */");
				line("private static boolean " + IS_TEXT_ATTRIBUTE + "(String text) {");
				{
					line("return text == null || (text.indexOf('\\n') < 0 && text.indexOf('\\r') < 0 && text.indexOf('\\t') < 0);");
				}
				line("}");
			}

			/**
			 * Writes a list of texts as attribute, if its values survive this form.
			 *
			 * @see #writeTextListElement(Field)
			 */
			private void writeTextListAttribute(Field field) {
				line((Util.isNullable(field) ? "if (" + CodeConvention.hasName(field) + "()) " : "") + "{");
				{
					line("java.util.List<String> texts = " + textList(field) + ";");
					line("if (" + IS_TEXT_LIST_ATTRIBUTE + "(texts)) {");
					{
						line("out.writeAttribute(" + xmlFieldNameConstant(field) + ", String.join(\", \", texts));");
					}
					line("}");
				}
				line("}");
			}

			/**
			 * Writes a list of texts as element with one child element per value, if its values do not
			 * survive the attribute form.
			 *
			 * @see #writeTextListAttribute(Field)
			 */
			private void writeTextListElement(Field field) {
				line((Util.isNullable(field) ? "if (" + CodeConvention.hasName(field) + "()) " : "") + "{");
				{
					line("java.util.List<String> texts = " + textList(field) + ";");
					line("if (!" + IS_TEXT_LIST_ATTRIBUTE + "(texts)) {");
					{
						line("out.writeStartElement(" + xmlFieldNameConstant(field) + ");");
						line("for (String text : texts) {");
						{
							line("out.writeStartElement(\"" + TEXT_LIST_ELEMENT + "\");");
							line("out.writeCharacters(text);");
							line("out.writeEndElement();");
						}
						line("}");
						line("out.writeEndElement();");
					}
					line("}");
				}
				line("}");
			}

			/**
			 * Generates the helper methods for lists of texts.
			 *
			 * <p>
			 * The methods are private in each class using them, since a generalization may come from
			 * another file generated by an earlier version.
			 * </p>
			 */
			private void generateTextListHelpers() {
				nl();
				line("/** Whether the given values can be read back from a comma-separated attribute value. */");
				line("private static boolean " + IS_TEXT_LIST_ATTRIBUTE + "(java.util.List<String> texts) {");
				{
					line("String value = String.join(\", \", texts);");
					line("return " + IS_TEXT_ATTRIBUTE + "(value) && texts.equals(" + SPLIT_TEXT_LIST + "(value));");
				}
				line("}");

				nl();
				line("private static java.util.List<String> " + SPLIT_TEXT_LIST + "(String value) {");
				{
					line("return java.util.Arrays.asList(" + splitList("value") + ");");
				}
				line("}");

				nl();
				line("/** Reads the values from the element under the cursor, either one child element per value, or a comma-separated text. */");
				line("private static java.util.List<String> " + READ_TEXT_LIST + "(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {");
				{
					line("java.util.List<String> texts = new java.util.ArrayList<>();");
					line("StringBuilder value = new StringBuilder();");
					line("while (true) {");
					{
						line("switch (in.next()) {");
						{
							line("case javax.xml.stream.XMLStreamConstants.START_ELEMENT:");
							line("texts.add(in.getElementText());");
							line("break;");
							line("case javax.xml.stream.XMLStreamConstants.CHARACTERS:");
							line("case javax.xml.stream.XMLStreamConstants.CDATA:");
							line("case javax.xml.stream.XMLStreamConstants.SPACE:");
							line("case javax.xml.stream.XMLStreamConstants.ENTITY_REFERENCE:");
							line("value.append(in.getText());");
							line("break;");
							line("case javax.xml.stream.XMLStreamConstants.END_ELEMENT:");
							line("return texts.isEmpty() ? " + SPLIT_TEXT_LIST + "(value.toString()) : texts;");
						}
						line("}");
					}
					line("}");
				}
				line("}");
			}

			private void readPrimitiveXmlElement(Field field) {
				line("case " + xmlFieldNameConstant(field) + ": {");
				{
					if (isTextList(field)) {
						line(setterName(field) + "(" + READ_TEXT_LIST + "(in).stream().map(x -> " + fromStringSingle(field.getType(), "x")
							+ ").collect(java.util.stream.Collectors.toList()));");
					} else if (field.isRepeated()) {
						// The list parser evaluates its input twice.
						line("String text = in.getElementText();");
						line(setterName(field) + "(" + fromString(field, "text") + ");");
					} else {
						line(setterName(field) + "(" + fromString(field, "in.getElementText()") + ");");
					}
					line("break;");
				}
				line("}");
			}

			String xmlTypeNameRef(MessageDef def) {
				String implRef = simpleNameInScopeOfGeneralizations(def) ? implName(def) : qImplName(def);
				return implRef + "." + xmlTypeNameConstant(def);
			}
		};
	}

	/**
	 * Name of the registry of XML element names in the root interface of an
	 * <code>option OpenWorld</code> hierarchy.
	 */
	public static final String XML_REGISTRY = "XML_REGISTRY";

	/**
	 * Name of the method in the root interface of an <code>option OpenWorld</code> hierarchy
	 * that registers a factory for an XML element name.
	 */
	public static final String REGISTER_XML = "registerXml";

	/**
	 * Name of the constant with the XML element name of the given message in its implementation class.
	 */
	public static String xmlElementConstant(MessageDef def) {
		return CodeUtil.allUpperCase(def.getName()) + "__XML_ELEMENT";
	}

	/**
	 * Name of the element with a single value of a list of texts.
	 */
	private static final String TEXT_LIST_ELEMENT = "value";

	private static final String IS_TEXT_ATTRIBUTE = "internalIsXmlTextAttribute";

	private static final String IS_TEXT_LIST_ATTRIBUTE = "internalIsXmlTextListAttribute";

	private static final String SPLIT_TEXT_LIST = "internalSplitXmlTextList";

	private static final String READ_TEXT_LIST = "internalReadXmlTextList";

	private static boolean isOpenWorld(Map<String, Option> options) {
		return AbstractMessageGenerator.isTrue(options.get("OpenWorld"), false);
	}

	private static MessageDef openWorldRoot(MessageDef def) {
		MessageDef result = def;
		while (result.getExtendedDef() != null) {
			result = result.getExtendedDef();
		}
		return result;
	}

	private boolean noXml(Map<String, Option> options) {
		return options.get("NoXml") != null;
	}

	private boolean noXmlNames(Map<String, Option> options) {
		return options.get("NoXmlNames") != null;
	}
	
	String readerMethod(MessageDef def) {
		return "read" + CodeUtil.firstUpperCase(def.getName());
	}

	String xmlTypeName(MessageDef def) {
		return xmlTypeName(def, _noXmlNames);
	}

	private static String xmlTypeName(MessageDef def, boolean noXmlNames) {
		Optional<Option> xmlName = Util.getOption(def, "XmlName");
		if (xmlName.isPresent()) {
			return ((StringOption) xmlName.get()).getValue();
		}
		Optional<Option> fieldName = Util.getOption(def, "Name");
		if (fieldName.isPresent()) {
			return ((StringOption) fieldName.get()).getValue();
		}
		return noXmlNames ? def.getName() : CodeUtil.xmlName(def.getName());
	}

	String xmlFieldName(Field def) {
		Optional<Option> xmlName = Util.getOption(def, "XmlName");
		if (xmlName.isPresent()) {
			return ((StringOption) xmlName.get()).getValue();
		}
		Optional<Option> fieldName = Util.getOption(def, "Name");
		if (fieldName.isPresent()) {
			return ((StringOption) fieldName.get()).getValue();
		}
		return xmlName(def.getName());
	}

	private String xmlName(String name) {
		return _noXmlNames ? name : CodeUtil.xmlName(name);
	}

	String fromString(Field field, String value) {
		Type type = field.getType();
		if (field.isRepeated()) {
			return fromStringList(type, value);
		} else {
			return fromStringSingle(type, value);
		}
	}

	String asString(Field field, String value) {
		Type type = field.getType();
		if (field.isRepeated()) {
			return toStringList(type, value);
		} else {
			return toStringSingle(type, value);
		}
	}
	
	/**
	 * Expression parsing a comma-separated list.
	 *
	 * <p>
	 * The given value expression is evaluated twice, it must not have side effects. An empty value
	 * is an empty list (as written for an empty list by {@link #toStringList(Type, String)}).
	 * </p>
	 */
	String fromStringList(de.haumacher.msgbuf.generator.ast.Type type, String value) {
		return "java.util.Arrays.stream(" + splitList(value) + ").map(x -> " + fromStringSingle(type, "x")
				+ ").collect(java.util.stream.Collectors.toList())";
	}

	/**
	 * Expression splitting a comma-separated list into an array of strings.
	 */
	private static String splitList(String value) {
		return value + ".isEmpty() ? new String[0] : " + value + ".split(\"\\\\s*,\\\\s*\")";
	}

	/**
	 * Expression for the list of the encoded values of the given repeated field.
	 */
	String textList(Field field) {
		return CodeConvention.getterName(field) + "().stream().map(x -> String.valueOf(" + toStringSingle(field.getType(), "x")
			+ ")).collect(java.util.stream.Collectors.toList())";
	}

	/**
	 * Whether the given field is a single string, which may contain arbitrary text.
	 *
	 * <p>
	 * The encoded values of all other primitive types contain no line breaks (in JSON, they are escaped).
	 * </p>
	 */
	static boolean isText(Field field) {
		Type type = field.getType();
		return !field.isRepeated() && type instanceof PrimitiveType && ((PrimitiveType) type).getKind() == PrimitiveType.Kind.STRING;
	}

	/**
	 * Whether the given field is a list whose encoded values may contain arbitrary text.
	 *
	 * <p>
	 * Such values do not necessarily survive being joined to a comma-separated list. The values of all
	 * other lists do.
	 * </p>
	 */
	boolean isTextList(Field field) {
		if (!field.isRepeated()) {
			return false;
		}
		Type type = field.getType();
		if (type instanceof PrimitiveType) {
			PrimitiveType.Kind kind = ((PrimitiveType) type).getKind();
			return kind == PrimitiveType.Kind.STRING || kind == PrimitiveType.Kind.JSON;
		}
		return isEnum(type) && ((EnumDef) ((CustomType) type).getDefinition()).getConstants().stream()
			.map(MsgBufJsonProtocol::classifierId)
			.anyMatch(name -> name.isEmpty() || !name.equals(name.trim()) || !name.matches("[^,\\n\\r\\t]*"));
	}

	String toStringList(de.haumacher.msgbuf.generator.ast.Type type, String value) {
		return value + ".stream().map(x -> " + toStringSingle(type, "x") + ").collect(java.util.stream.Collectors.joining(\", \"))";
	}
	
	String fromStringSingle(de.haumacher.msgbuf.generator.ast.Type type, String value) {
		if (isEnum(type)) {
			return CodeConvention.qTypeName(((CustomType) type).getDefinition()) + "." + CodeConvention.ENUM_VALUE_OF_PROTOCOL + "(" + value + ")";
		}
		
		PrimitiveType primitiveType = (PrimitiveType) type;
		switch (primitiveType.getKind()) {
		case BOOL: 
			return "Boolean.parseBoolean(" + value + ")";
		
		case SFIXED_32: 
		case SINT_32:
		case INT_32: 
			return "Integer.parseInt(" + value + ")";
		
		case FIXED_32:
		case UINT_32: 
			return "(int) Long.parseLong(" + value + ")";
			
		case FIXED_64:
		case INT_64: 
		case UINT_64:
		case SFIXED_64:
		case SINT_64:
			return "Long.parseLong(" + value + ")";
			
		case DOUBLE:
			return "Double.parseDouble(" + value + ")";
			
		case FLOAT:
			return "Float.parseFloat(" + value + ")";
			
		case STRING:
			return value;
			
		case BYTES:
			return "java.util.Base64.getDecoder().decode(" + value + ")";

		case JSON:
			// JSON values are encoded as JSON text strings in XML instead of using the JsonValue
			// envelope types. The JsonValue classes (in msgbuf-api) cannot have XML serialization
			// because msgbuf-api must be GWT-compatible, and GWT does not support javax.xml.stream.
			return "de.haumacher.msgbuf.json.JsonUtil.parseJsonValue(" + value + ")";
		}

		throw new UnsupportedOperationException("Cannot read values of type: " + primitiveType);
	}

	String toStringSingle(de.haumacher.msgbuf.generator.ast.Type type, String value) {
		if (isEnum(type)) {
			return value + "." + CodeConvention.ENUM_PROTOCOL_NAME_FUN + "()";
		}
		
		PrimitiveType primitiveType = (PrimitiveType) type;
		switch (primitiveType.getKind()) {
		case BOOL: 
			return "Boolean.toString(" + value + ")";
			
		case SFIXED_32: 
		case SINT_32:
		case INT_32: 
			return "Integer.toString(" + value + ")";
			
		case FIXED_32:
		case UINT_32: 
			// Unsigned decimal, the inverse of fromStringSingle().
			return "Long.toString(Integer.toUnsignedLong(" + value + "))";
			
		case FIXED_64:
		case INT_64: 
		case UINT_64:
		case SFIXED_64:
		case SINT_64:
			return "Long.toString(" + value + ")";
			
		case DOUBLE:
			return "Double.toString(" + value + ")";
			
		case FLOAT:
			return "Float.toString(" + value + ")";
			
		case STRING:
			return value;
			
		case BYTES:
			return "java.util.Base64.getEncoder().encodeToString(" + value + ")";

		case JSON:
			// See fromStringSingle(): JSON values are transmitted as JSON text strings in XML.
			return "de.haumacher.msgbuf.json.JsonUtil.jsonStringValue(" + value + ")";
		}

		throw new UnsupportedOperationException("Cannot read values of type: " + primitiveType);
	}
	
	private static boolean isJson(Field field) {
		Type type = field.getType();
		return !field.isRepeated() && type instanceof PrimitiveType && ((PrimitiveType) type).getKind() == PrimitiveType.Kind.JSON;
	}

	boolean isEnum(Type type) {
		return type instanceof CustomType && ((CustomType) type).getDefinition() instanceof EnumDef;
	}

	String xmlFieldNameConstant(Field field) {
		return CodeUtil.allUpperCase(field.getName()) + "__XML_ATTR";
	}

	String xmlTypeNameConstant(MessageDef def) {
		return xmlElementConstant(def);
	}

	String readListFieldMethod(Field field) {
		return "internalRead" + CodeUtil.firstUpperCase(field.getName()) + "ListXml";
	}

	String readXmlContent(MessageDef def) {
		return "read" + CodeUtil.firstUpperCase(def.getName()) + "_XmlContent";
	}

}
