package test.subtypes.nointerfaces.data;

public class D extends test.subtypes.nointerfaces.data.B {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.D} instance.
	 */
	public static test.subtypes.nointerfaces.data.D create() {
		return new test.subtypes.nointerfaces.data.D();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.D} type in JSON format. */
	public static final String D__TYPE = "D";

	/** @see #getD() */
	public static final String D__PROP = "d";

	/** Identifier for the {@link test.subtypes.nointerfaces.data.D} type in binary format. */
	static final int D__TYPE_ID = 3;

	/** Identifier for the property {@link #getD()} in binary format. */
	static final int D__ID = 5;

	private int _d = 0;

	/**
	 * Creates a {@link D} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.D#create()
	 */
	protected D() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.D;
	}

	public final int getD() {
		return _d;
	}

	/**
	 * @see #getD()
	 */
	public test.subtypes.nointerfaces.data.D setD(int value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(int value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public test.subtypes.nointerfaces.data.D setInner(test.subtypes.nointerfaces.data.R value) {
		internalSetInner(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.D setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.D setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.D setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return D__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			D__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nointerfaces.data.B.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nointerfaces.data.B.TRANSIENT_PROPERTIES);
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
			case D__PROP: return getD();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case D__PROP: internalSetD((int) value); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.D result = new test.subtypes.nointerfaces.data.D();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__PROP);
		out.value(getD());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case D__PROP: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.D} hierarchy. */
	public int typeId() {
		return D__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__ID);
		out.value(getD());
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.D readD(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.D result = test.subtypes.nointerfaces.data.D.readD_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.D} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.D readD_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.D result = new D();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.nointerfaces.data.D}, with type ID only for a value of a subtype. */
	public static void writeD_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nointerfaces.data.D value) throws java.io.IOException {
		out.beginObject();
		value.writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case D__ID: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.D} type. */
	public static final String D__XML_ELEMENT = "d";

	/** XML attribute or element name of a {@link #getD} property. */
	private static final String D__XML_ATTR = "d";

	@Override
	public String getXmlTagName() {
		return D__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(D__XML_ATTR, Integer.toString(getD()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		D result = new D();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case D__XML_ATTR: {
				setD(Integer.parseInt(value));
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
			case D__XML_ATTR: {
				setD(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.D.readD_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.B.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
