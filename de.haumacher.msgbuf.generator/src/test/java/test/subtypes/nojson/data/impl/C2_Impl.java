package test.subtypes.nojson.data.impl;

/**
 * Implementation of {@link test.subtypes.nojson.data.C2}.
 */
public class C2_Impl extends test.subtypes.nojson.data.impl.R_Impl implements test.subtypes.nojson.data.C2 {

	private final java.util.List<test.subtypes.nojson.data.R> _children = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nojson.data.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nojson.data.R element) {
			_listener.beforeAdd(C2_Impl.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nojson.data.R element) {
			_listener.afterRemove(C2_Impl.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(C2_Impl.this, CHILDREN__PROP);
		}
	};

	/**
	 * Creates a {@link C2_Impl} instance.
	 *
	 * @see test.subtypes.nojson.data.C2#create()
	 */
	public C2_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.C_2;
	}

	@Override
	public final java.util.List<test.subtypes.nojson.data.R> getChildren() {
		return _children;
	}

	@Override
	public test.subtypes.nojson.data.C2 setChildren(java.util.List<? extends test.subtypes.nojson.data.R> value) {
		internalSetChildren(value);
		return this;
	}

	/** Internal setter for {@link #getChildren()} without chain call utility. */
	protected final void internalSetChildren(java.util.List<? extends test.subtypes.nojson.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
		_children.clear();
		_children.addAll(value);
	}

	@Override
	public test.subtypes.nojson.data.C2 addChildren(test.subtypes.nojson.data.R value) {
		internalAddChildren(value);
		return this;
	}

	/** Implementation of {@link #addChildren(test.subtypes.nojson.data.R)} without chain call utility. */
	protected final void internalAddChildren(test.subtypes.nojson.data.R value) {
		_children.add(value);
	}

	@Override
	public final void removeChildren(test.subtypes.nojson.data.R value) {
		_children.remove(value);
	}

	@Override
	public test.subtypes.nojson.data.C2 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_2__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			CHILDREN__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nojson.data.impl.R_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nojson.data.impl.R_Impl.TRANSIENT_PROPERTIES);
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
			case CHILDREN__PROP: return getChildren();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case CHILDREN__PROP: internalSetChildren(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nojson.data.R.class, value)); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	public int typeId() {
		return C_2__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__ID);
		{
			java.util.List<test.subtypes.nojson.data.R> values = getChildren();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nojson.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Helper for creating an object of type {@link test.subtypes.nojson.data.C2} from a polymorphic composition. */
	public static test.subtypes.nojson.data.C2 readC2_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nojson.data.impl.C2_Impl result = new C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.nojson.data.C2}, with type ID only for a value of a subtype. */
	public static void writeC2_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nojson.data.C2 value) throws java.io.IOException {
		out.beginObject();
		((C2_Impl) value).writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case CHILDREN__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addChildren(test.subtypes.nojson.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nojson.data.C2} type. */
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
		for (test.subtypes.nojson.data.R element : getChildren()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.nojson.data.C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2_Impl readC2_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C2_Impl result = new C2_Impl();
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

			addChildren(test.subtypes.nojson.data.impl.R_Impl.readR_XmlElement(in));
		}
	}

}
