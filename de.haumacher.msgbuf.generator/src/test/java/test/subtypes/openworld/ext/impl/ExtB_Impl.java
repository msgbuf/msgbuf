package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtB}.
 */
public abstract class ExtB_Impl extends test.subtypes.openworld.ext.impl.ExtR_Impl implements test.subtypes.openworld.ext.ExtB {

	private String _z = "";

	/**
	 * Creates a {@link ExtB_Impl} instance.
	 */
	public ExtB_Impl() {
		super();
	}

	@Override
	public final String getZ() {
		return _z;
	}

	@Override
	public test.subtypes.openworld.ext.ExtB setZ(String value) {
		internalSetZ(value);
		return this;
	}

	/** Internal setter for {@link #getZ()} without chain call utility. */
	protected final void internalSetZ(String value) {
		_listener.beforeSet(this, Z__PROP, value);
		_z = value;
		_listener.afterChanged(this, Z__PROP);
	}

	@Override
	public test.subtypes.openworld.ext.ExtB setX(int value) {
		internalSetX(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.ext.ExtB setA(String value) {
		internalSetA(value);
		return this;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			Z__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.ext.impl.ExtR_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.ext.impl.ExtR_Impl.TRANSIENT_PROPERTIES);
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
			case Z__PROP: return getZ();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case Z__PROP: internalSetZ((String) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(Z__PROP);
		out.value(getZ());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case Z__PROP: setZ(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtB} type. */
	public static final String EXT_B__XML_ELEMENT = "ext-b";

	/** XML attribute or element name of a {@link #getZ} property. */
	private static final String Z__XML_ATTR = "z";

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		if (internalIsXmlTextAttribute(getZ())) {
			out.writeAttribute(Z__XML_ATTR, getZ());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		if (!internalIsXmlTextAttribute(getZ())) {
			out.writeStartElement(Z__XML_ATTR);
			out.writeCharacters(getZ());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.openworld.ext.ExtB} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtB_Impl readExtB_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case ExtD_Impl.EXT_D__XML_ELEMENT: {
				return test.subtypes.openworld.ext.impl.ExtD_Impl.readExtD_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case Z__XML_ATTR: {
				setZ(value);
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
			case Z__XML_ATTR: {
				setZ(in.getElementText());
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

}
