/*
 * Copyright (c) 2021 Bernhard Haumacher et al. All Rights Reserved.
 */
package de.haumacher.msgbuf.generator;

import static de.haumacher.msgbuf.generator.util.CodeUtil.*;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import java.util.Optional;

import de.haumacher.msgbuf.generator.ast.Constant;
import de.haumacher.msgbuf.generator.ast.CustomType;
import de.haumacher.msgbuf.generator.ast.Definition;
import de.haumacher.msgbuf.generator.ast.DefinitionFile;
import de.haumacher.msgbuf.generator.ast.Field;
import de.haumacher.msgbuf.generator.ast.MapType;
import de.haumacher.msgbuf.generator.ast.MessageDef;
import de.haumacher.msgbuf.generator.ast.Option;
import de.haumacher.msgbuf.generator.ast.PrimitiveType;
import de.haumacher.msgbuf.generator.ast.QName;
import de.haumacher.msgbuf.generator.ast.StringOption;
import de.haumacher.msgbuf.generator.ast.Type;
import de.haumacher.msgbuf.generator.common.Util;
import de.haumacher.msgbuf.generator.util.CodeUtil;

/**
 * Utility methods defining technical names of generated classes.
 *
 * @author <a href="mailto:haui@haumacher.de">Bernhard Haumacher</a>
 */
public class CodeConvention {

	public static String qTypeName(CustomType def) {
		Definition definition = def.getDefinition();
		if (definition == null) {
			return qTypeName(def.getName());
		} else {
			return qTypeName(definition);
		}
	}
	
	public static String qTypeName(Definition def) {
		return qName(null, def, CodeConvention::typeName);
	}
	
	public static String qImplName(String packageSuffix, Definition def) {
		return qName(packageSuffix, def, CodeConvention::implName);
	}
	
	public static String qName(String packageSuffix, Definition def, Function<String, String> localNameConvention) {
		String scope;
		
		DefinitionFile file = def.getFile();
		if (file == null) {
			scope = qName(packageSuffix, def.getOuter(), localNameConvention) + ".";
		} else {
			QName pkg = file.getPackage();
			scope = pkg.getNames().size() == 0 ? (packageSuffix == null ? "" : packageSuffix + ".") : qName(pkg) + "." + (packageSuffix == null ? "" : packageSuffix + ".");
		}
		
		return scope + localNameConvention.apply(def.getName());
	}

	public static String qTypeName(QName qName) {
		return qName(qName, CodeConvention::typeName);
	}
	
	public static String qImplName(QName qName) {
		return qName(qName, CodeConvention::implName);
	}
	
	public static String qName(QName qName, Function<String, String> localNameConvention) {
		StringBuilder result = new StringBuilder();
		List<String> names = qName.getNames();
		for (int n = 0, cnt = names.size(); n < cnt; n++) {
			if (n > 0) {
				result.append('.');
			}
			String part = names.get(n);
			result.append(localNameConvention.apply(part));
		}
		return result.toString();
	}

	public static String typeName(Definition def) {
		return typeName(def.getName());
	}

	public static String typeName(String name) {
		return camelCase(name);
	}

	public static String implName(Definition def) {
		return implName(def.getName());
	}

	public static String implName(String name) {
		return typeName(name) + "_Impl";
	}
	
	public static String suffix(Field field) {
		return camelCase(field.getName());
	}

	public static String binaryConstant(Field field) {
		return allUpperCase(field.getName()) + "__ID";
	}

	public static String constant(Field field) {
		return allUpperCase(field.getName()) + "__PROP";
	}

	/**
	 * Name of the factory method for the given {@link MessageDef}.
	 * 
	 * @param def
	 *        The {@link MessageDef} to produce a factory name for.
	 */
	public static String factoryName(MessageDef def) {
		return "create";
	}

	public static String getterName(Field field) {
		Type type = field.getType();
		if (type instanceof PrimitiveType && ((PrimitiveType) type).getKind() == PrimitiveType.Kind.BOOL && !Util.isNullable(field)) {
			return "is" + suffix(field);
		} else {
			return "get" + suffix(field);
		}
	}

	public static String adderName(Field field) {
		String suffix = singularSuffix(field);
		if (field.getType() instanceof MapType) {
			return "put" + suffix;
		} else {
			return "add" + suffix;
		}
	}

	public static String internalAdderName(Field field) {
		String suffix = singularSuffix(field);
		if (field.getType() instanceof MapType) {
			return "internalPut" + suffix;
		} else {
			return "internalAdd" + suffix;
		}
	}
	
	public static String removerName(Field field) {
		String suffix = singularSuffix(field);
		return "remove" + suffix;
	}

	private static String singularSuffix(Field field) {
		// Check for explicit @Singular annotation first
		Optional<Option> singularOption = Util.getOption(field, "Singular");
		if (singularOption.isPresent()) {
			String explicitSingular = ((StringOption) singularOption.get()).getValue();
			return camelCase(explicitSingular);
		}

		String suffix = suffix(field);
		String name = field.getName();

		// Try to compute the singular form using heuristics
		String singularSuffix = toSingular(suffix);
		String singularName = toSingular(name);

		// Check if we successfully converted to singular and it doesn't clash with existing field
		if (!singularSuffix.equals(suffix)) {
			MessageDef owner = (MessageDef) field.getOwner();
			if (getField(owner, singularName) == null) {
				// No clash with other singular field.
				return singularSuffix;
			}
		}

		return suffix;
	}

	/**
	 * Converts a plural word to its singular form using common English pluralization rules.
	 *
	 * @param plural The plural form
	 * @return The singular form, or the original word if no conversion rule applies
	 */
	private static String toSingular(String plural) {
		if (plural.isEmpty()) {
			return plural;
		}

		// Words ending in "ies" -> change to "y" (e.g., "properties" -> "property")
		if (plural.endsWith("ies") && plural.length() > 3) {
			char beforeIes = plural.charAt(plural.length() - 4);
			// Make sure it's not "eies" which would suggest "eie" -> "eies" isn't a valid pattern
			if (beforeIes != 'e' && beforeIes != 'a' && beforeIes != 'i' && beforeIes != 'o' && beforeIes != 'u') {
				return plural.substring(0, plural.length() - 3) + "y";
			}
		}

		// Words ending in "xes", "sses", "shes", "ches" -> remove "es" (e.g., "boxes" -> "box", "classes" -> "class")
		if (plural.endsWith("xes") || plural.endsWith("sses") || plural.endsWith("shes") || plural.endsWith("ches")) {
			return plural.substring(0, plural.length() - 2);
		}

		// Words ending in "oes" -> change to "o" (e.g., "tomatoes" -> "tomato", "heroes" -> "hero")
		// But not "shoes" -> "sho", so check the character before "oes"
		if (plural.endsWith("oes") && plural.length() > 3) {
			char beforeOes = plural.charAt(plural.length() - 4);
			if (beforeOes != 'o' && beforeOes != 'e') {
				return plural.substring(0, plural.length() - 2);
			}
		}

		// Words ending in "ves" -> change to "fe" or "f" (e.g., "knives" -> "knife", "wolves" -> "wolf")
		// Use "fe" for words ending in "ife" pattern (knife, wife, life)
		if (plural.endsWith("ives") && plural.length() > 4) {
			return plural.substring(0, plural.length() - 4) + "ife";
		}
		if (plural.endsWith("ves") && plural.length() > 3) {
			return plural.substring(0, plural.length() - 3) + "f";
		}

		// Words ending in "s" but not "ss" -> remove "s" (e.g., "items" -> "item", "entries" -> "entry")
		if (plural.endsWith("s") && !plural.endsWith("ss")) {
			return plural.substring(0, plural.length() - 1);
		}

		// No rule applies, return as-is
		return plural;
	}
	
	public static String hasName(Field field) {
		return "has" + suffix(field);
	}

	public static String name(Field field) {
		return firstLowerCase(camelCase(field.getName()));
	}

	public static String setterName(Field field) {
		return "set" + suffix(field);
	}

	public static String internalSetterName(Field field) {
		return "internalSet" + suffix(field);
	}
	
	public static String readerName(String name) {
		return "read" + name;
	}

	public static String readerNameContent(String name) {
		return "read" + name + "_Content";
	}
	
	/**
	 * Name of the method writing a value of a field of the given type in binary format.
	 */
	public static String writerNameContent(Definition def) {
		return "write" + def.getName() + "_Content";
	}

	public static String readerName(Definition def) {
		return readerName(def.getName());
	}

	public static String readerNameContent(Definition def) {
		return readerNameContent(def.getName());
	}
	
	public static String packageName(QName packageName) {
		return qName(packageName);
	}

	public static String qName(QName qName) {
		return qName.getNames().stream().collect(Collectors.joining("."));
	}

	public static String jsonTypeConstant(MessageDef def) {
		return allUpperCase(def.getName()) + "__TYPE";
	}

	public static String jsonTypeConstantRef(MessageDef def) {
		String typeRef = simpleNameInScopeOfGeneralizations(def) ? typeName(def) : qTypeName(def);
		return typeRef + "." + jsonTypeConstant(def);
	}

	/**
	 * Whether the given message can be referenced by its simple name (the simple name of its
	 * interface or implementation class) from the generated code of its generalizations.
	 *
	 * <p>
	 * A nested specialization is not in scope by its simple name in the code of its generalization.
	 * A top-level specialization is in scope, unless a nested definition with the same name
	 * shadows it: a nested definition of a generalization, of one of its outer messages, or of one
	 * of their generalizations. In these cases, the qualified name must be used.
	 * </p>
	 */
	public static boolean simpleNameInScopeOfGeneralizations(MessageDef def) {
		if (def.getFile() == null) {
			return false;
		}
		String name = def.getName();
		java.util.Set<MessageDef> seen = new java.util.HashSet<>();
		for (MessageDef generalization = def.getExtendedDef(); generalization != null && seen.add(generalization);
				generalization = generalization.getExtendedDef()) {
			for (MessageDef scope = generalization; scope != null; scope = scope.getOuter()) {
				java.util.Set<MessageDef> seenInherited = new java.util.HashSet<>();
				for (MessageDef inherited = scope; inherited != null && seenInherited.add(inherited);
						inherited = inherited.getExtendedDef()) {
					for (Definition member : inherited.getDefinitions()) {
						if (member.getName().equals(name)) {
							return false;
						}
					}
				}
			}
		}
		return true;
	}

	public static String mkBinaryTypeConstant(MessageDef def) {
		return allUpperCase(def.getName()) + "__TYPE_ID";
	}

	public static String fieldMemberName(Field field) {
		return "_" + name(field);
	}

	public static String typeKindConstant(MessageDef caseDef) {
		return CodeUtil.allUpperCase(caseDef.getName());
	}

	static final String TYPE_KIND_NAME = "TypeKind";

	public static Field getField(MessageDef def, String name) {
		Field result = MessageGenerator.getLocalField(def, name);
		if (result != null) {
			return result;
		}
		MessageDef extendedDef = def.getExtendedDef();
		if (extendedDef != null) {
			return getField(extendedDef, name);
		}
		return null;
	}

	/** 
	 * The Java name of an enumeration classifier.
	 */
	public static String classifierName(Constant constant) {
		return CodeUtil.allUpperCase(constant.getName());
	}

	/**
	 * Enum method that resolves an enum value from a protocol string.
	 */
	public static final String ENUM_VALUE_OF_PROTOCOL = "valueOfProtocol";
	
	/**
	 * Enum method that returns the protocol string for the classifier.
	 */
	public static final String ENUM_PROTOCOL_NAME_FUN = "protocolName";

	/**
	 * The sub-package where to place implementations.
	 */
	public static final String IMPL_PACKAGE_SUFFIX = "impl";

}
