package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.C1}.
 */
public class C1_Impl extends test.subtypes.openworld.base.impl.A_Impl implements test.subtypes.openworld.base.C1 {

	private int _c = 0;

	/**
	 * Creates a {@link C1_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.C1#create()
	 */
	public C1_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.C_1;
	}

	@Override
	public final int getC() {
		return _c;
	}

	@Override
	public test.subtypes.openworld.base.C1 setC(int value) {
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
	public test.subtypes.openworld.base.C1 setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.C1 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_1__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			C__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.A_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.base.impl.A_Impl.TRANSIENT_PROPERTIES);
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

	/** XML element name representing a {@link test.subtypes.openworld.base.C1} type. */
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

	/** Creates a new {@link test.subtypes.openworld.base.C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1_Impl readC1_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C1_Impl result = new C1_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.C1} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static C1_Impl readC1_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case C1_Impl.C_1__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.C1_Impl.readC1_XmlContent(in);
			}

			case D_Impl.D__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.D_Impl.readD_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
				if (instance instanceof C1_Impl) {
					C1_Impl result = (C1_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.C1} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static C1_Impl readC1_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		C1_Impl result = new C1_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case D_Impl.D__XML_ELEMENT: {
					C1_Impl value = test.subtypes.openworld.base.impl.D_Impl.readD_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case "c":
				case "b":
				case "a":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof C1_Impl) {
						C1_Impl value = (C1_Impl) instance;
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

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.A.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
