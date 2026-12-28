package test.subtypes.noreflection.data.impl;

/**
 * Implementation of {@link test.subtypes.noreflection.data.D}.
 */
public class D_Impl extends test.subtypes.noreflection.data.impl.B_Impl implements test.subtypes.noreflection.data.D {

	private int _d = 0;

	/**
	 * Creates a {@link D_Impl} instance.
	 *
	 * @see test.subtypes.noreflection.data.D#create()
	 */
	public D_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.D;
	}

	@Override
	public final int getD() {
		return _d;
	}

	@Override
	public test.subtypes.noreflection.data.D setD(int value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(int value) {
		_d = value;
	}

	@Override
	public test.subtypes.noreflection.data.D setInner(test.subtypes.noreflection.data.R value) {
		internalSetInner(value);
		return this;
	}

	@Override
	public test.subtypes.noreflection.data.D setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.noreflection.data.D setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.noreflection.data.D setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return D__TYPE;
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

	@Override
	public int typeId() {
		return D__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__ID);
		out.value(getD());
	}

	/** Helper for creating an object of type {@link test.subtypes.noreflection.data.D} from a polymorphic composition. */
	public static test.subtypes.noreflection.data.D readD_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.impl.D_Impl result = new D_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.noreflection.data.D}, with type ID only for a value of a subtype. */
	public static void writeD_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.noreflection.data.D value) throws java.io.IOException {
		out.beginObject();
		((D_Impl) value).writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case D__ID: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.noreflection.data.D} type. */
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

	/** Creates a new {@link test.subtypes.noreflection.data.D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D_Impl readD_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		D_Impl result = new D_Impl();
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

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.noreflection.data.B.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
