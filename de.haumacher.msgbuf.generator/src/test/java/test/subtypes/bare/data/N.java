package test.subtypes.bare.data;

public class N extends test.subtypes.bare.data.M {

	/**
	 * Creates a {@link test.subtypes.bare.data.N} instance.
	 */
	public static test.subtypes.bare.data.N create() {
		return new test.subtypes.bare.data.N();
	}

	/** Identifier for the {@link test.subtypes.bare.data.N} type in JSON format. */
	public static final String N__TYPE = "N";

	/** @see #getN() */
	private static final String N__PROP = "n";

	/** Identifier for the {@link test.subtypes.bare.data.N} type in binary format. */
	static final int N__TYPE_ID = 2;

	/** Identifier for the property {@link #getN()} in binary format. */
	static final int N__ID = 3;

	private int _n = 0;

	/**
	 * Creates a {@link N} instance.
	 *
	 * @see test.subtypes.bare.data.N#create()
	 */
	protected N() {
		super();
	}

	public final int getN() {
		return _n;
	}

	/**
	 * @see #getN()
	 */
	public test.subtypes.bare.data.N setN(int value) {
		internalSetN(value);
		return this;
	}

	/** Internal setter for {@link #getN()} without chain call utility. */
	protected final void internalSetN(int value) {
		_n = value;
	}

	@Override
	public test.subtypes.bare.data.N setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.bare.data.N setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return N__TYPE;
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.bare.data.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.bare.data.N result = new test.subtypes.bare.data.N();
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

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.bare.data.N} hierarchy. */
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
	public static test.subtypes.bare.data.N readN(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.bare.data.N result = test.subtypes.bare.data.N.readN_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.bare.data.N} from a polymorphic composition. */
	public static test.subtypes.bare.data.N readN_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.bare.data.N result = new N();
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

	/** XML element name representing a {@link test.subtypes.bare.data.N} type. */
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

	/** Creates a new {@link test.subtypes.bare.data.N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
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
		return test.subtypes.bare.data.N.readN_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.bare.data.M.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
