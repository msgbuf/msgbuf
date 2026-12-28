package test.subtypes.notypekind.data.impl;

/**
 * Implementation of {@link test.subtypes.notypekind.data.R}.
 */
public class R_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.notypekind.data.R {

	private String _a = "";

	/**
	 * Creates a {@link R_Impl} instance.
	 *
	 * @see test.subtypes.notypekind.data.R#create()
	 */
	public R_Impl() {
		super();
	}

	@Override
	public final String getA() {
		return _a;
	}

	@Override
	public test.subtypes.notypekind.data.R setA(String value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(String value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.notypekind.data.R registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.notypekind.data.R unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return R__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			A__PROP);
		PROPERTIES = java.util.Collections.unmodifiableList(local);
	}

	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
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
			case A__PROP: return getA();
			default: return test.subtypes.notypekind.data.R.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case A__PROP: internalSetA((String) value); break;
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(A__PROP);
		out.value(getA());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case A__PROP: setA(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return R__TYPE_ID;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		int typeId = typeId();
		if (typeId != R__TYPE_ID) {
			// A subtype.
			out.name(0);
			out.value(typeId);
		}
		writeFields(out);
		out.endObject();
	}

	/**
	 * Serializes all fields of this instance to the given binary output.
	 *
	 * @param out
	 *        The binary output to write to.
	 * @throws java.io.IOException If writing fails.
	 */
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.name(A__ID);
		out.value(getA());
	}

	/** Helper for creating an object of type {@link test.subtypes.notypekind.data.R} from a polymorphic composition. */
	public static test.subtypes.notypekind.data.R readR_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.impl.R_Impl result = new R_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.notypekind.data.R}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.subtypes.notypekind.data.R readR_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.subtypes.notypekind.data.impl.R_Impl result = new R_Impl();
		if (field >= 0) {
			result.readField(in, field);
		}
		result.readContent(in);
		return result;
	}

	/** Helper for reading all fields of this instance. */
	protected final void readContent(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		while (in.hasNext()) {
			int field = in.nextName();
			readField(in, field);
		}
	}

	/** Consumes the value for the field with the given ID and assigns its value. */
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case A__ID: setA(in.nextString()); break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.notypekind.data.R} type. */
	public static final String R__XML_ELEMENT = "r";

	/** XML attribute or element name of a {@link #getA} property. */
	private static final String A__XML_ATTR = "a";

	@Override
	public String getXmlTagName() {
		return R__XML_ELEMENT;
	}

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (internalIsXmlTextAttribute(getA())) {
			out.writeAttribute(A__XML_ATTR, getA());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (!internalIsXmlTextAttribute(getA())) {
			out.writeStartElement(A__XML_ATTR);
			out.writeCharacters(getA());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.notypekind.data.R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R_Impl readR_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		R_Impl result = new R_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.notypekind.data.R} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static R_Impl readR_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case R_Impl.R__XML_ELEMENT: {
				return test.subtypes.notypekind.data.impl.R_Impl.readR_XmlContent(in);
			}

			case C1_Impl.C_1__XML_ELEMENT: {
				return test.subtypes.notypekind.data.impl.C1_Impl.readC1_XmlContent(in);
			}

			case D_Impl.D__XML_ELEMENT: {
				return test.subtypes.notypekind.data.impl.D_Impl.readD_XmlContent(in);
			}

			case C2_Impl.C_2__XML_ELEMENT: {
				return test.subtypes.notypekind.data.impl.C2_Impl.readC2_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.notypekind.data.R} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static R_Impl readR_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		R_Impl result = new R_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case C1_Impl.C_1__XML_ELEMENT: {
					R_Impl value = test.subtypes.notypekind.data.impl.C1_Impl.readC1_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case D_Impl.D__XML_ELEMENT: {
					R_Impl value = test.subtypes.notypekind.data.impl.D_Impl.readD_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case C2_Impl.C_2__XML_ELEMENT: {
					R_Impl value = test.subtypes.notypekind.data.impl.C2_Impl.readC2_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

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

	/** Reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	protected final void readContentXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		for (int n = 0, cnt = in.getAttributeCount(); n < cnt; n++) {
			String name = in.getAttributeLocalName(n);
			String value = in.getAttributeValue(n);

			readFieldXmlAttribute(name, value);
		}
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}
			assert event == javax.xml.stream.XMLStreamConstants.START_ELEMENT;

			String localName = in.getLocalName();
			readFieldXmlElement(in, localName);
		}
	}

	/** Parses the given attribute value and assigns it to the field with the given name. */
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case A__XML_ATTR: {
				setA(value);
				break;
			}
			default: {
				// Skip unknown attribute.
			}
		}
	}

	/** Reads the element under the cursor and assigns its contents to the field with the given name. */
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case A__XML_ATTR: {
				setA(in.getElementText());
				break;
			}
			default: {
				internalSkipUntilMatchingEndElement(in);
			}
		}
	}

	protected static final void internalSkipUntilMatchingEndElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		int level = 0;
		while (true) {
			switch (in.next()) {
				case javax.xml.stream.XMLStreamConstants.START_ELEMENT: level++; break;
				case javax.xml.stream.XMLStreamConstants.END_ELEMENT: if (level == 0) { return; } else { level--; break; }
			}
		}
	}

	/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
	private static boolean internalIsXmlTextAttribute(String text) {
		return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
	}

}
