package test.embedded.data.impl;

/**
 * Implementation of {@link test.embedded.data.EmbeddingSingleContainer}.
 */
public class EmbeddingSingleContainer_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.embedded.data.EmbeddingSingleContainer {

	private String _name = "";

	private test.embedded.data.Base _contents = null;

	/**
	 * Creates a {@link EmbeddingSingleContainer_Impl} instance.
	 *
	 * @see test.embedded.data.EmbeddingSingleContainer#create()
	 */
	public EmbeddingSingleContainer_Impl() {
		super();
	}

	@Override
	public final String getName() {
		return _name;
	}

	@Override
	public test.embedded.data.EmbeddingSingleContainer setName(String value) {
		internalSetName(value);
		return this;
	}

	/** Internal setter for {@link #getName()} without chain call utility. */
	protected final void internalSetName(String value) {
		_listener.beforeSet(this, NAME__PROP, value);
		_name = value;
		_listener.afterChanged(this, NAME__PROP);
	}

	@Override
	public final test.embedded.data.Base getContents() {
		return _contents;
	}

	@Override
	public test.embedded.data.EmbeddingSingleContainer setContents(test.embedded.data.Base value) {
		internalSetContents(value);
		return this;
	}

	/** Internal setter for {@link #getContents()} without chain call utility. */
	protected final void internalSetContents(test.embedded.data.Base value) {
		_listener.beforeSet(this, CONTENTS__PROP, value);
		_contents = value;
		_listener.afterChanged(this, CONTENTS__PROP);
	}

	@Override
	public final boolean hasContents() {
		return _contents != null;
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.embedded.data.EmbeddingSingleContainer registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.embedded.data.EmbeddingSingleContainer unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return EMBEDDING_SINGLE_CONTAINER__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			NAME__PROP, 
			CONTENTS__PROP);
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
			case NAME__PROP: return getName();
			case CONTENTS__PROP: return getContents();
			default: return test.embedded.data.EmbeddingSingleContainer.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case NAME__PROP: internalSetName((String) value); break;
			case CONTENTS__PROP: internalSetContents((test.embedded.data.Base) value); break;
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(NAME__PROP);
		out.value(getName());
		if (hasContents()) {
			out.name(CONTENTS__PROP);
			getContents().writeTo(out);
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case NAME__PROP: setName(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			case CONTENTS__PROP: setContents(test.embedded.data.Base.readBase(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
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
		out.name(NAME__ID);
		out.value(getName());
		if (hasContents()) {
			out.name(CONTENTS__ID);
			getContents().writeTo(out);
		}
	}

	/** Helper for creating an object of type {@link test.embedded.data.EmbeddingSingleContainer} from a polymorphic composition. */
	public static test.embedded.data.EmbeddingSingleContainer readEmbeddingSingleContainer_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.embedded.data.impl.EmbeddingSingleContainer_Impl result = new EmbeddingSingleContainer_Impl();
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
			case NAME__ID: setName(in.nextString()); break;
			case CONTENTS__ID: setContents(test.embedded.data.Base.readBase(in)); break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.embedded.data.EmbeddingSingleContainer} type. */
	public static final String EMBEDDING_SINGLE_CONTAINER__XML_ELEMENT = "embedding-single-container";

	/** XML attribute or element name of a {@link #getName} property. */
	private static final String NAME__XML_ATTR = "name";

	/** XML attribute or element name of a {@link #getContents} property. */
	private static final String CONTENTS__XML_ATTR = "contents";

	@Override
	public String getXmlTagName() {
		return EMBEDDING_SINGLE_CONTAINER__XML_ELEMENT;
	}

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (internalIsXmlTextAttribute(getName())) {
			out.writeAttribute(NAME__XML_ATTR, getName());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (!internalIsXmlTextAttribute(getName())) {
			out.writeStartElement(NAME__XML_ATTR);
			out.writeCharacters(getName());
			out.writeEndElement();
		}
		if (hasContents()) {
			out.writeStartElement(CONTENTS__XML_ATTR);
			getContents().writeTo(out);
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.embedded.data.EmbeddingSingleContainer} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static EmbeddingSingleContainer_Impl readEmbeddingSingleContainer_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		EmbeddingSingleContainer_Impl result = new EmbeddingSingleContainer_Impl();
		result.readContentXml(in);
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
			case NAME__XML_ATTR: {
				setName(value);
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
			case NAME__XML_ATTR: {
				setName(in.getElementText());
				break;
			}
			case test.embedded.data.impl.A_Impl.A__XML_ELEMENT: {
				setContents(test.embedded.data.impl.A_Impl.readA_XmlContent(in));
				break;
			}
			case test.embedded.data.impl.B_Impl.B__XML_ELEMENT: {
				setContents(test.embedded.data.impl.B_Impl.readB_XmlContent(in));
				break;
			}
			case CONTENTS__XML_ATTR: {
				in.nextTag();
				setContents(test.embedded.data.impl.Base_Impl.readBase_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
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
