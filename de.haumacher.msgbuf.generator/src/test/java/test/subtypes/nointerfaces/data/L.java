package test.subtypes.nointerfaces.data;

public class L extends test.subtypes.nointerfaces.data.K {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.L} instance.
	 */
	public static test.subtypes.nointerfaces.data.L create() {
		return new test.subtypes.nointerfaces.data.L();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.L} type in JSON format. */
	public static final String L__TYPE = "L";

	/** @see #getL() */
	public static final String L__PROP = "l";

	/** Identifier for the {@link test.subtypes.nointerfaces.data.L} type in binary format. */
	static final int L__TYPE_ID = 7;

	/** Identifier for the property {@link #getL()} in binary format. */
	static final int L__ID = 3;

	private String _l = "";

	/**
	 * Creates a {@link L} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.L#create()
	 */
	protected L() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.L;
	}

	public final String getL() {
		return _l;
	}

	/**
	 * @see #getL()
	 */
	public test.subtypes.nointerfaces.data.L setL(String value) {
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
	public test.subtypes.nointerfaces.data.L setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.L setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return L__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			L__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nointerfaces.data.K.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nointerfaces.data.K.TRANSIENT_PROPERTIES);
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

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.L readL(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.L result = new test.subtypes.nointerfaces.data.L();
		result.readContent(in);
		return result;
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

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.L} hierarchy. */
	public int typeId() {
		return L__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(L__ID);
		out.value(getL());
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.L readL(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.L result = test.subtypes.nointerfaces.data.L.readL_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.L} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.L readL_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.L result = new L();
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case L__ID: setL(in.nextString()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.L} type. */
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

	/** Creates a new {@link test.subtypes.nointerfaces.data.L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		L result = new L();
		result.readContentXml(in);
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

	/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.L.readL_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.S.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
