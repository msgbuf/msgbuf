package test.subtypes.nointerfaces.data;

public class N extends test.subtypes.nointerfaces.data.M {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.N} instance.
	 */
	public static test.subtypes.nointerfaces.data.N create() {
		return new test.subtypes.nointerfaces.data.N();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.N} type in JSON format. */
	public static final String N__TYPE = "N";

	/** @see #getN() */
	public static final String N__PROP = "n";

	/** Identifier for the {@link test.subtypes.nointerfaces.data.N} type in binary format. */
	static final int N__TYPE_ID = 2;

	/** Identifier for the property {@link #getN()} in binary format. */
	static final int N__ID = 3;

	private int _n = 0;

	/**
	 * Creates a {@link N} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.N#create()
	 */
	protected N() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.N;
	}

	public final int getN() {
		return _n;
	}

	/**
	 * @see #getN()
	 */
	public test.subtypes.nointerfaces.data.N setN(int value) {
		internalSetN(value);
		return this;
	}

	/** Internal setter for {@link #getN()} without chain call utility. */
	protected final void internalSetN(int value) {
		_listener.beforeSet(this, N__PROP, value);
		_n = value;
		_listener.afterChanged(this, N__PROP);
	}

	@Override
	public test.subtypes.nointerfaces.data.N setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.N setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return N__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			N__PROP);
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
			case N__PROP: return getN();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case N__PROP: internalSetN((int) value); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.N result = new test.subtypes.nointerfaces.data.N();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(N__PROP);
		out.value(getN());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case N__PROP: setN(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.N} hierarchy. */
	public int typeId() {
		return N__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(N__ID);
		out.value(getN());
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.N readN(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.N result = test.subtypes.nointerfaces.data.N.readN_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.N} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.N readN_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.N result = new N();
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case N__ID: setN(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.N} type. */
	public static final String N__XML_ELEMENT = "n";

	/** XML attribute or element name of a {@link #getN} property. */
	private static final String N__XML_ATTR = "n";

	@Override
	public String getXmlTagName() {
		return N__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(N__XML_ATTR, Integer.toString(getN()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		N result = new N();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case N__XML_ATTR: {
				setN(Integer.parseInt(value));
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
			case N__XML_ATTR: {
				setN(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.N.readN_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.M.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
