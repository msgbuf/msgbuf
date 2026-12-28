package test.subtypes.nointerfaces.data;

/**
 * Concrete message with subtypes below an abstract root.
 */
public class K extends test.subtypes.nointerfaces.data.S {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.K} instance.
	 */
	public static test.subtypes.nointerfaces.data.K create() {
		return new test.subtypes.nointerfaces.data.K();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.K} type in JSON format. */
	public static final String K__TYPE = "K";

	/** @see #getK() */
	public static final String K__PROP = "k";

	/** Identifier for the {@link test.subtypes.nointerfaces.data.K} type in binary format. */
	static final int K__TYPE_ID = 1;

	/** Identifier for the property {@link #getK()} in binary format. */
	static final int K__ID = 2;

	private String _k = null;

	/**
	 * Creates a {@link K} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.K#create()
	 */
	protected K() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.K;
	}

	public final String getK() {
		return _k;
	}

	/**
	 * @see #getK()
	 */
	public test.subtypes.nointerfaces.data.K setK(String value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(String value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public test.subtypes.nointerfaces.data.K setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return K__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			K__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nointerfaces.data.S.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nointerfaces.data.S.TRANSIENT_PROPERTIES);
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
			case K__PROP: return getK();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case K__PROP: internalSetK((String) value); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.K readK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.nointerfaces.data.K result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case K.K__TYPE: result = test.subtypes.nointerfaces.data.K.readK(in); break;
				case L.L__TYPE: result = test.subtypes.nointerfaces.data.L.readL(in); break;
				case N.N__TYPE: result = test.subtypes.nointerfaces.data.N.readN(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.nointerfaces.data.K result = new test.subtypes.nointerfaces.data.K();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasK()) {
			out.name(K__PROP);
			out.value(getK());
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case K__PROP: setK(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.K} hierarchy. */
	public int typeId() {
		return K__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasK()) {
			out.name(K__ID);
			out.value(getK());
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.K readK(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.K result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.nointerfaces.data.K.K__TYPE_ID: result = test.subtypes.nointerfaces.data.K.readK_Content(in); break;
				case test.subtypes.nointerfaces.data.L.L__TYPE_ID: result = test.subtypes.nointerfaces.data.L.readL_Content(in); break;
				case test.subtypes.nointerfaces.data.N.N__TYPE_ID: result = test.subtypes.nointerfaces.data.N.readN_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.nointerfaces.data.K.readK_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.K} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.K readK_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.K result = new K();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.K}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.subtypes.nointerfaces.data.K readK_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.subtypes.nointerfaces.data.K result = new K();
		if (field >= 0) {
			result.readField(in, field);
		}
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case K__ID: setK(in.nextString()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.K} type. */
	public static final String K__XML_ELEMENT = "k";

	/** XML attribute or element name of a {@link #getK} property. */
	private static final String K__XML_ATTR = "k";

	@Override
	public String getXmlTagName() {
		return K__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		if (hasK() && internalIsXmlTextAttribute(getK())) {
			out.writeAttribute(K__XML_ATTR, getK());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		if (hasK() && !internalIsXmlTextAttribute(getK())) {
			out.writeStartElement(K__XML_ATTR);
			out.writeCharacters(getK());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		K result = new K();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.nointerfaces.data.K} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static K readK_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case K.K__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.K.readK_XmlContent(in);
			}

			case L.L__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.L.readL_XmlContent(in);
			}

			case N.N__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.N.readN_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.nointerfaces.data.K} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static K readK_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		K result = new K();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case L.L__XML_ELEMENT: {
					K value = test.subtypes.nointerfaces.data.L.readL_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case N.N__XML_ELEMENT: {
					K value = test.subtypes.nointerfaces.data.N.readN_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case "k":
				case "s":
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
			case K__XML_ATTR: {
				setK(value);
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
			case K__XML_ATTR: {
				setK(in.getElementText());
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

	/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.K.readK_XmlContent(in);
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.S.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
