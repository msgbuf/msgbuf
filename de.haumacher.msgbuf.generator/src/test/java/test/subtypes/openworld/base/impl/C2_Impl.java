package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.C2}.
 */
public class C2_Impl extends test.subtypes.openworld.base.impl.R_Impl implements test.subtypes.openworld.base.C2 {

	private final java.util.List<test.subtypes.openworld.base.R> _children = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.R element) {
			_listener.beforeAdd(C2_Impl.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.R element) {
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
	 * @see test.subtypes.openworld.base.C2#create()
	 */
	public C2_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.C_2;
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.R> getChildren() {
		return _children;
	}

	@Override
	public test.subtypes.openworld.base.C2 setChildren(java.util.List<? extends test.subtypes.openworld.base.R> value) {
		internalSetChildren(value);
		return this;
	}

	/** Internal setter for {@link #getChildren()} without chain call utility. */
	protected final void internalSetChildren(java.util.List<? extends test.subtypes.openworld.base.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
		_children.clear();
		_children.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.C2 addChildren(test.subtypes.openworld.base.R value) {
		internalAddChildren(value);
		return this;
	}

	/** Implementation of {@link #addChildren(test.subtypes.openworld.base.R)} without chain call utility. */
	protected final void internalAddChildren(test.subtypes.openworld.base.R value) {
		_children.add(value);
	}

	@Override
	public final void removeChildren(test.subtypes.openworld.base.R value) {
		_children.remove(value);
	}

	@Override
	public test.subtypes.openworld.base.C2 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_2__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			CHILDREN__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.R_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.base.impl.R_Impl.TRANSIENT_PROPERTIES);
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
			case CHILDREN__PROP: internalSetChildren(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.R.class, value)); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.R x : getChildren()) {
			if (test.subtypes.openworld.base.R.R__TYPE.equals(x.jsonType())) {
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
				java.util.List<test.subtypes.openworld.base.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.R.readR(in));
				}
				in.endArray();
				setChildren(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.C2} type. */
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
		for (test.subtypes.openworld.base.R element : getChildren()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.openworld.base.C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2_Impl readC2_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C2_Impl result = new C2_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.C2} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static C2_Impl readC2_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case C2_Impl.C_2__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.C2_Impl.readC2_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
				if (instance instanceof C2_Impl) {
					C2_Impl result = (C2_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.C2} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static C2_Impl readC2_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C2_Impl result = new C2_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case "children":
				case "a":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof C2_Impl) {
						C2_Impl value = (C2_Impl) instance;
						value.readContentXml(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}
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

			addChildren(test.subtypes.openworld.base.impl.R_Impl.readR_XmlElement(in));
		}
	}

}
