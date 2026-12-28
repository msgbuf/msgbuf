package test.subtypes.nointerfaces.data;

/**
 * Abstract root of a hierarchy.
 */
public abstract class S extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.nointerfaces.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.nointerfaces.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.nointerfaces.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.nointerfaces.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.nointerfaces.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nointerfaces.data.K}.*/
		R visit(test.subtypes.nointerfaces.data.K self, A arg) throws E;

	}

	/** @see #getS() */
	public static final String S__PROP = "s";

	/** Identifier for the property {@link #getS()} in binary format. */
	static final int S__ID = 1;

	private String _s = "";

	/**
	 * Creates a {@link S} instance.
	 */
	protected S() {
		super();
	}

	/** The type code of this instance. */
	public abstract TypeKind kind();

	public final String getS() {
		return _s;
	}

	/**
	 * @see #getS()
	 */
	public test.subtypes.nointerfaces.data.S setS(String value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(String value) {
		_listener.beforeSet(this, S__PROP, value);
		_s = value;
		_listener.afterChanged(this, S__PROP);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.nointerfaces.data.S registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.nointerfaces.data.S unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			S__PROP);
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
			case S__PROP: return getS();
			default: return null;
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case S__PROP: internalSetS((String) value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.S result;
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

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		out.beginArray();
		out.value(jsonType());
		writeContent(out);
		out.endArray();
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(S__PROP);
		out.value(getS());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case S__PROP: setS(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nointerfaces.data.S} hierarchy. */
	abstract int typeId();

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		out.name(0);
		out.value(typeId());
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
		out.name(S__ID);
		out.value(getS());
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nointerfaces.data.S result;
		switch (type) {
			case test.subtypes.nointerfaces.data.K.K__TYPE_ID: result = test.subtypes.nointerfaces.data.K.readK_Content(in); break;
			case test.subtypes.nointerfaces.data.L.L__TYPE_ID: result = test.subtypes.nointerfaces.data.L.readL_Content(in); break;
			case test.subtypes.nointerfaces.data.N.N__TYPE_ID: result = test.subtypes.nointerfaces.data.N.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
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
			case S__ID: setS(in.nextString()); break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.S} type. */
	public static final String S__XML_ELEMENT = "s";

	/** XML attribute or element name of a {@link #getS} property. */
	private static final String S__XML_ATTR = "s";

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (internalIsXmlTextAttribute(getS())) {
			out.writeAttribute(S__XML_ATTR, getS());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (!internalIsXmlTextAttribute(getS())) {
			out.writeStartElement(S__XML_ATTR);
			out.writeCharacters(getS());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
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
			case S__XML_ATTR: {
				setS(value);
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
			case S__XML_ATTR: {
				setS(in.getElementText());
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

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.S.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
