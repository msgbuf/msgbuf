package test.xmllists.nointerfaces.data;

public class Derived extends test.xmllists.nointerfaces.data.Base {

	/**
	 * Creates a {@link test.xmllists.nointerfaces.data.Derived} instance.
	 */
	public static test.xmllists.nointerfaces.data.Derived create() {
		return new test.xmllists.nointerfaces.data.Derived();
	}

	/** Identifier for the {@link test.xmllists.nointerfaces.data.Derived} type in JSON format. */
	public static final String DERIVED__TYPE = "Derived";

	/** @see #getId() */
	public static final String ID__PROP = "id";

	/** @see #getTags() */
	public static final String TAGS__PROP = "tags";

	/** @see #getChildren() */
	public static final String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.xmllists.nointerfaces.data.Derived} type in binary format. */
	static final int DERIVED__TYPE_ID = 2;

	/** Identifier for the property {@link #getId()} in binary format. */
	static final int ID__ID = 8;

	/** Identifier for the property {@link #getTags()} in binary format. */
	static final int TAGS__ID = 9;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 10;

	private String _id = "";

	private final java.util.List<String> _tags = new de.haumacher.msgbuf.util.ReferenceList<String>() {
		@Override
		protected void beforeAdd(int index, String element) {
			_listener.beforeAdd(Derived.this, TAGS__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, String element) {
			_listener.afterRemove(Derived.this, TAGS__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Derived.this, TAGS__PROP);
		}
	};

	private final java.util.List<test.xmllists.nointerfaces.data.Derived> _children = new de.haumacher.msgbuf.util.ReferenceList<test.xmllists.nointerfaces.data.Derived>() {
		@Override
		protected void beforeAdd(int index, test.xmllists.nointerfaces.data.Derived element) {
			_listener.beforeAdd(Derived.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.xmllists.nointerfaces.data.Derived element) {
			_listener.afterRemove(Derived.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Derived.this, CHILDREN__PROP);
		}
	};

	/**
	 * Creates a {@link Derived} instance.
	 *
	 * @see test.xmllists.nointerfaces.data.Derived#create()
	 */
	protected Derived() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.DERIVED;
	}

	public final String getId() {
		return _id;
	}

	/**
	 * @see #getId()
	 */
	public test.xmllists.nointerfaces.data.Derived setId(String value) {
		internalSetId(value);
		return this;
	}

	/** Internal setter for {@link #getId()} without chain call utility. */
	protected final void internalSetId(String value) {
		_listener.beforeSet(this, ID__PROP, value);
		_id = value;
		_listener.afterChanged(this, ID__PROP);
	}

	public final java.util.List<String> getTags() {
		return _tags;
	}

	/**
	 * @see #getTags()
	 */
	public test.xmllists.nointerfaces.data.Derived setTags(java.util.List<? extends String> value) {
		internalSetTags(value);
		return this;
	}

	/** Internal setter for {@link #getTags()} without chain call utility. */
	protected final void internalSetTags(java.util.List<? extends String> value) {
		_tags.clear();
		_tags.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getTags()} list.
	 */
	public test.xmllists.nointerfaces.data.Derived addTag(String value) {
		internalAddTag(value);
		return this;
	}

	/** Implementation of {@link #addTag(String)} without chain call utility. */
	protected final void internalAddTag(String value) {
		_tags.add(value);
	}

	/**
	 * Removes a value from the {@link #getTags()} list.
	 */
	public final void removeTag(String value) {
		_tags.remove(value);
	}

	public final java.util.List<test.xmllists.nointerfaces.data.Derived> getChildren() {
		return _children;
	}

	/**
	 * @see #getChildren()
	 */
	public test.xmllists.nointerfaces.data.Derived setChildren(java.util.List<? extends test.xmllists.nointerfaces.data.Derived> value) {
		internalSetChildren(value);
		return this;
	}

	/** Internal setter for {@link #getChildren()} without chain call utility. */
	protected final void internalSetChildren(java.util.List<? extends test.xmllists.nointerfaces.data.Derived> value) {
		if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
		_children.clear();
		_children.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	public test.xmllists.nointerfaces.data.Derived addChildren(test.xmllists.nointerfaces.data.Derived value) {
		internalAddChildren(value);
		return this;
	}

	/** Implementation of {@link #addChildren(test.xmllists.nointerfaces.data.Derived)} without chain call utility. */
	protected final void internalAddChildren(test.xmllists.nointerfaces.data.Derived value) {
		_children.add(value);
	}

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	public final void removeChildren(test.xmllists.nointerfaces.data.Derived value) {
		_children.remove(value);
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setNames(java.util.List<? extends String> value) {
		internalSetNames(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addName(String value) {
		internalAddName(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setValues(java.util.List<? extends Object> value) {
		internalSetValues(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addValue(Object value) {
		internalAddValue(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setRenamed(java.util.List<? extends String> value) {
		internalSetRenamed(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addRenamed(String value) {
		internalAddRenamed(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setOptional(java.util.List<? extends String> value) {
		internalSetOptional(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addOptional(String value) {
		internalAddOptional(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setModes(java.util.List<? extends test.xmllists.nointerfaces.data.Mode> value) {
		internalSetModes(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addMode(test.xmllists.nointerfaces.data.Mode value) {
		internalAddMode(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setNumbers(java.util.List<? extends Integer> value) {
		internalSetNumbers(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived addNumber(int value) {
		internalAddNumber(value);
		return this;
	}

	@Override
	public test.xmllists.nointerfaces.data.Derived setLabel(String value) {
		internalSetLabel(value);
		return this;
	}

	@Override
	public String jsonType() {
		return DERIVED__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			ID__PROP, 
			TAGS__PROP, 
			CHILDREN__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.xmllists.nointerfaces.data.Base.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.xmllists.nointerfaces.data.Base.TRANSIENT_PROPERTIES);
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
			case ID__PROP: return getId();
			case TAGS__PROP: return getTags();
			case CHILDREN__PROP: return getChildren();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case ID__PROP: internalSetId((String) value); break;
			case TAGS__PROP: internalSetTags(de.haumacher.msgbuf.util.Conversions.asList(String.class, value)); break;
			case CHILDREN__PROP: internalSetChildren(de.haumacher.msgbuf.util.Conversions.asList(test.xmllists.nointerfaces.data.Derived.class, value)); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.xmllists.nointerfaces.data.Derived readDerived(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.xmllists.nointerfaces.data.Derived result = new test.xmllists.nointerfaces.data.Derived();
		result.readContent(in);
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(ID__PROP);
		out.value(getId());
		out.name(TAGS__PROP);
		out.beginArray();
		for (String x : getTags()) {
			out.value(x);
		}
		out.endArray();
		out.name(CHILDREN__PROP);
		out.beginArray();
		for (test.xmllists.nointerfaces.data.Derived x : getChildren()) {
			x.writeContent(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case ID__PROP: setId(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			case TAGS__PROP: {
				java.util.List<String> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in));
				}
				in.endArray();
				setTags(newValue);
			}
			break;
			case CHILDREN__PROP: {
				java.util.List<test.xmllists.nointerfaces.data.Derived> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.xmllists.nointerfaces.data.Derived.readDerived(in));
				}
				in.endArray();
				setChildren(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.xmllists.nointerfaces.data.Derived} hierarchy. */
	public int typeId() {
		return DERIVED__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(ID__ID);
		out.value(getId());
		out.name(TAGS__ID);
		{
			java.util.List<String> values = getTags();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.STRING, values.size());
			for (String x : values) {
				out.value(x);
			}
			out.endArray();
		}
		out.name(CHILDREN__ID);
		{
			java.util.List<test.xmllists.nointerfaces.data.Derived> values = getChildren();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.xmllists.nointerfaces.data.Derived x : values) {
				test.xmllists.nointerfaces.data.Derived.writeDerived_Content(out, x);
			}
			out.endArray();
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.xmllists.nointerfaces.data.Derived readDerived(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.xmllists.nointerfaces.data.Derived result = test.xmllists.nointerfaces.data.Derived.readDerived_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.xmllists.nointerfaces.data.Derived} from a polymorphic composition. */
	public static test.xmllists.nointerfaces.data.Derived readDerived_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.xmllists.nointerfaces.data.Derived result = new Derived();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.xmllists.nointerfaces.data.Derived}, with type ID only for a value of a subtype. */
	public static void writeDerived_Content(de.haumacher.msgbuf.binary.DataWriter out, test.xmllists.nointerfaces.data.Derived value) throws java.io.IOException {
		out.beginObject();
		value.writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case ID__ID: setId(in.nextString()); break;
			case TAGS__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addTag(in.nextString());
				}
				in.endArray();
			}
			break;
			case CHILDREN__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addChildren(test.xmllists.nointerfaces.data.Derived.readDerived(in));
				}
				in.endArray();
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.xmllists.nointerfaces.data.Derived} type. */
	public static final String DERIVED__XML_ELEMENT = "derived";

	/** XML attribute or element name of a {@link #getId} property. */
	private static final String ID__XML_ATTR = "id";

	/** XML attribute or element name of a {@link #getTags} property. */
	private static final String TAGS__XML_ATTR = "tags";

	/** XML attribute or element name of a {@link #getChildren} property. */
	private static final String CHILDREN__XML_ATTR = "children";

	@Override
	public String getXmlTagName() {
		return DERIVED__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		if (internalIsXmlTextAttribute(getId())) {
			out.writeAttribute(ID__XML_ATTR, getId());
		}
		{
			java.util.List<String> texts = getTags().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(TAGS__XML_ATTR, String.join(", ", texts));
			}
		}
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		if (!internalIsXmlTextAttribute(getId())) {
			out.writeStartElement(ID__XML_ATTR);
			out.writeCharacters(getId());
			out.writeEndElement();
		}
		{
			java.util.List<String> texts = getTags().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(TAGS__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		out.writeStartElement(CHILDREN__XML_ATTR);
		for (test.xmllists.nointerfaces.data.Derived element : getChildren()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.xmllists.nointerfaces.data.Derived} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Derived readDerived_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Derived result = new Derived();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case ID__XML_ATTR: {
				setId(value);
				break;
			}
			case TAGS__XML_ATTR: {
				setTags(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> x).collect(java.util.stream.Collectors.toList()));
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
			case ID__XML_ATTR: {
				setId(in.getElementText());
				break;
			}
			case TAGS__XML_ATTR: {
				setTags(internalReadXmlTextList(in).stream().map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case CHILDREN__XML_ATTR: {
				internalReadChildrenListXml(in);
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

	/** Whether the given values can be read back from a comma-separated attribute value. */
	private static boolean internalIsXmlTextListAttribute(java.util.List<String> texts) {
		String value = String.join(", ", texts);
		return internalIsXmlTextAttribute(value) && texts.equals(internalSplitXmlTextList(value));
	}

	private static java.util.List<String> internalSplitXmlTextList(String value) {
		return java.util.Arrays.asList(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*"));
	}

	/** Reads the values from the element under the cursor, either one child element per value, or a comma-separated text. */
	private static java.util.List<String> internalReadXmlTextList(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		java.util.List<String> texts = new java.util.ArrayList<>();
		StringBuilder value = new StringBuilder();
		while (true) {
			switch (in.next()) {
				case javax.xml.stream.XMLStreamConstants.START_ELEMENT:
				texts.add(in.getElementText());
				break;
				case javax.xml.stream.XMLStreamConstants.CHARACTERS:
				case javax.xml.stream.XMLStreamConstants.CDATA:
				case javax.xml.stream.XMLStreamConstants.SPACE:
				case javax.xml.stream.XMLStreamConstants.ENTITY_REFERENCE:
				value.append(in.getText());
				break;
				case javax.xml.stream.XMLStreamConstants.END_ELEMENT:
				return texts.isEmpty() ? internalSplitXmlTextList(value.toString()) : texts;
			}
		}
	}

	private void internalReadChildrenListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addChildren(test.xmllists.nointerfaces.data.Derived.readDerived_XmlContent(in));
		}
	}

	/** Creates a new {@link Derived} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Derived readDerived(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.xmllists.nointerfaces.data.Derived.readDerived_XmlContent(in);
	}

}
