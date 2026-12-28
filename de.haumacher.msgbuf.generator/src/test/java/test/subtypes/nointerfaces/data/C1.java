package test.subtypes.nointerfaces.data;

public class C1 extends test.subtypes.nointerfaces.data.A {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.C1} instance.
	 */
	public static test.subtypes.nointerfaces.data.C1 create() {
		return new test.subtypes.nointerfaces.data.C1();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.C1} type in JSON format. */
	public static final String C_1__TYPE = "C1";

	/** @see #getC() */
	public static final String C__PROP = "c";

	/** Identifier for the {@link test.subtypes.nointerfaces.data.C1} type in binary format. */
	static final int C_1__TYPE_ID = 2;

	/** Identifier for the property {@link #getC()} in binary format. */
	static final int C__ID = 3;

	private int _c = 0;

	/**
	 * Creates a {@link C1} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.C1#create()
	 */
	protected C1() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.C_1;
	}

	public final int getC() {
		return _c;
	}

	/**
	 * @see #getC()
	 */
	public test.subtypes.nointerfaces.data.C1 setC(int value) {
		internalSetC(value);
		return this;
	}

	/** Internal setter for {@link #getC()} without chain call utility. */
	protected final void internalSetC(int value) {
		_listener.beforeSet(this, C__PROP, value);
		_c = value;
		_listener.afterChanged(this, C__PROP);
	}

	@Override
	public test.subtypes.nointerfaces.data.C1 setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.C1 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_1__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			C__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nointerfaces.data.A.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nointerfaces.data.A.TRANSIENT_PROPERTIES);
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
			case C__PROP: return getC();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case C__PROP: internalSetC((int) value); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.C1 readC1(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.nointerfaces.data.C1 result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case C1.C_1__TYPE: result = test.subtypes.nointerfaces.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.nointerfaces.data.D.readD(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.nointerfaces.data.C1 result = new test.subtypes.nointerfaces.data.C1();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(C__PROP);
		out.value(getC());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case C__PROP: setC(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.C1} hierarchy. */
	public int typeId() {
		return C_1__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(C__ID);
		out.value(getC());
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.C1 readC1(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.C1 result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.nointerfaces.data.C1.C_1__TYPE_ID: result = test.subtypes.nointerfaces.data.C1.readC1_Content(in); break;
				case test.subtypes.nointerfaces.data.D.D__TYPE_ID: result = test.subtypes.nointerfaces.data.D.readD_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.nointerfaces.data.C1.readC1_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.C1} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.C1 readC1_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.C1 result = new C1();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.C1}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.subtypes.nointerfaces.data.C1 readC1_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.subtypes.nointerfaces.data.C1 result = new C1();
		if (field >= 0) {
			result.readField(in, field);
		}
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.nointerfaces.data.C1}, with type ID only for a value of a subtype. */
	public static void writeC1_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nointerfaces.data.C1 value) throws java.io.IOException {
		if (value.typeId() != C_1__TYPE_ID) {
			value.writeTo(out);
			return;
		}
		out.beginObject();
		value.writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case C__ID: setC(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.C1} type. */
	public static final String C_1__XML_ELEMENT = "c-1";

	/** XML attribute or element name of a {@link #getC} property. */
	private static final String C__XML_ATTR = "c";

	@Override
	public String getXmlTagName() {
		return C_1__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(C__XML_ATTR, Integer.toString(getC()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C1 result = new C1();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.nointerfaces.data.C1} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static C1 readC1_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case C1.C_1__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.C1.readC1_XmlContent(in);
			}

			case D.D__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.D.readD_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.nointerfaces.data.C1} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static C1 readC1_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C1 result = new C1();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case D.D__XML_ELEMENT: {
					C1 value = test.subtypes.nointerfaces.data.D.readD_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case "c":
				case "b":
				case "a":
				// A property of a value of exactly this type.
				break;

				default: {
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
			case C__XML_ATTR: {
				setC(Integer.parseInt(value));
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
			case C__XML_ATTR: {
				setC(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.C1.readC1_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.A.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
