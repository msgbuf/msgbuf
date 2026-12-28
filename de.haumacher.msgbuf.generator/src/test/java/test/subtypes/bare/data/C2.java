package test.subtypes.bare.data;

public class C2 extends test.subtypes.bare.data.R {

	/**
	 * Creates a {@link test.subtypes.bare.data.C2} instance.
	 */
	public static test.subtypes.bare.data.C2 create() {
		return new test.subtypes.bare.data.C2();
	}

	/** Identifier for the {@link test.subtypes.bare.data.C2} type in JSON format. */
	public static final String C_2__TYPE = "C2";

	/** @see #getChildren() */
	private static final String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.subtypes.bare.data.C2} type in binary format. */
	static final int C_2__TYPE_ID = 4;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 2;

	private final java.util.List<test.subtypes.bare.data.R> _children = new java.util.ArrayList<>();

	/**
	 * Creates a {@link C2} instance.
	 *
	 * @see test.subtypes.bare.data.C2#create()
	 */
	protected C2() {
		super();
	}

	public final java.util.List<test.subtypes.bare.data.R> getChildren() {
		return _children;
	}

	/**
	 * @see #getChildren()
	 */
	public test.subtypes.bare.data.C2 setChildren(java.util.List<? extends test.subtypes.bare.data.R> value) {
		internalSetChildren(value);
		return this;
	}

	/** Internal setter for {@link #getChildren()} without chain call utility. */
	protected final void internalSetChildren(java.util.List<? extends test.subtypes.bare.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
		_children.clear();
		_children.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	public test.subtypes.bare.data.C2 addChildren(test.subtypes.bare.data.R value) {
		internalAddChildren(value);
		return this;
	}

	/** Implementation of {@link #addChildren(test.subtypes.bare.data.R)} without chain call utility. */
	protected final void internalAddChildren(test.subtypes.bare.data.R value) {
		_children.add(value);
	}

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	public final void removeChildren(test.subtypes.bare.data.R value) {
		_children.remove(value);
	}

	@Override
	public test.subtypes.bare.data.C2 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_2__TYPE;
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.bare.data.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.bare.data.C2 result = new test.subtypes.bare.data.C2();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__PROP);
		out.beginArray();
		for (test.subtypes.bare.data.R x : getChildren()) {
			if (test.subtypes.bare.data.R.R__TYPE.equals(x.jsonType())) {
				x.writeTo(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case CHILDREN__PROP: {
				java.util.List<test.subtypes.bare.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.R.readR(in));
				}
				in.endArray();
				setChildren(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.bare.data.C2} hierarchy. */
	public int typeId() {
		return C_2__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__ID);
		{
			java.util.List<test.subtypes.bare.data.R> values = getChildren();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.bare.data.C2 readC2(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.bare.data.C2 result = test.subtypes.bare.data.C2.readC2_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.bare.data.C2} from a polymorphic composition. */
	public static test.subtypes.bare.data.C2 readC2_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.bare.data.C2 result = new C2();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.bare.data.C2}, with type ID only for a value of a subtype. */
	public static void writeC2_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.bare.data.C2 value) throws java.io.IOException {
		out.beginObject();
		value.writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case CHILDREN__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addChildren(test.subtypes.bare.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.bare.data.C2} type. */
	public static final String C_2__XML_ELEMENT = "c-2";

	/** XML attribute or element name of a {@link #getChildren} property. */
	private static final String CHILDREN__XML_ATTR = "children";

	@Override
	public String getXmlTagName() {
		return C_2__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		out.writeStartElement(CHILDREN__XML_ATTR);
		for (test.subtypes.bare.data.R element : getChildren()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.bare.data.C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C2 result = new C2();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			default: {
				super.readFieldXmlAttribute(name, value);
			}
		}
	}

	@Override
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case CHILDREN__XML_ATTR: {
				internalReadChildrenListXml(in);
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	private void internalReadChildrenListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addChildren(test.subtypes.bare.data.R.readR_XmlElement(in));
		}
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.bare.data.C2.readC2_XmlContent(in);
	}

}
