package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.L}.
 */
public class L_Impl extends test.subtypes.openworld.base.impl.K_Impl implements test.subtypes.openworld.base.L {

	private String _l = "";

	/**
	 * Creates a {@link L_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.L#create()
	 */
	public L_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.L;
	}

	@Override
	public final String getL() {
		return _l;
	}

	@Override
	public test.subtypes.openworld.base.L setL(String value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(String value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	@Override
	public test.subtypes.openworld.base.L setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.L setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return L__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			L__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.K_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.base.impl.K_Impl.TRANSIENT_PROPERTIES);
		tmp.addAll(java.util.Arrays.asList(
				));
		TRANSIENT_PROPERTIES = java.util.Collections.unmodifiableSet(tmp);
	}

	@Override
	public java.util.List<String> properties() {
		return PROPERTIES;
	}

	@Override
	public java.util.Set<String> transientProperties() {
		return TRANSIENT_PROPERTIES;
	}

	@Override
	public Object get(String field) {
		switch (field) {
			case L__PROP: return getL();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case L__PROP: internalSetL((String) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(L__PROP);
		out.value(getL());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case L__PROP: setL(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.L} type. */
	public static final String L__XML_ELEMENT = "l";

	/** XML attribute or element name of a {@link #getL} property. */
	private static final String L__XML_ATTR = "l";

	@Override
	public String getXmlTagName() {
		return L__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		if (internalIsXmlTextAttribute(getL())) {
			out.writeAttribute(L__XML_ATTR, getL());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		if (!internalIsXmlTextAttribute(getL())) {
			out.writeStartElement(L__XML_ATTR);
			out.writeCharacters(getL());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.openworld.base.L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L_Impl readL_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		L_Impl result = new L_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.L} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static L_Impl readL_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case L_Impl.L__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.L_Impl.readL_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
				if (instance instanceof L_Impl) {
					L_Impl result = (L_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.L} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static L_Impl readL_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		L_Impl result = new L_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case "l":
				case "k":
				case "s":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
					if (instance instanceof L_Impl) {
						L_Impl value = (L_Impl) instance;
						value.readContentXml(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}
					internalSkipUntilMatchingEndElement(in);
					if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
						// The only element, a value of an unknown type.
						return null;
					}
					// An unknown property of a value of exactly this type.
					break;
				}
			}
		}

		do {
			result.readFieldXmlElement(in, in.getLocalName());
		} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case L__XML_ATTR: {
				setL(value);
				break;
			}
			default: {
				super.readFieldXmlAttribute(name, value);
			}
		}
	}

	@Override
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case L__XML_ATTR: {
				setL(in.getElementText());
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
	private static boolean internalIsXmlTextAttribute(String text) {
		return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.S.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
