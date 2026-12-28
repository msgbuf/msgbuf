package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.N}.
 */
public class N_Impl extends test.subtypes.openworld.base.impl.M_Impl implements test.subtypes.openworld.base.N {

	private int _n = 0;

	/**
	 * Creates a {@link N_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.N#create()
	 */
	public N_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.N;
	}

	@Override
	public final int getN() {
		return _n;
	}

	@Override
	public test.subtypes.openworld.base.N setN(int value) {
		internalSetN(value);
		return this;
	}

	/** Internal setter for {@link #getN()} without chain call utility. */
	protected final void internalSetN(int value) {
		_listener.beforeSet(this, N__PROP, value);
		_n = value;
		_listener.afterChanged(this, N__PROP);
	}

	@Override
	public test.subtypes.openworld.base.N setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.N setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return N__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			N__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.K_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.base.impl.K_Impl.TRANSIENT_PROPERTIES);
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
			case N__PROP: return getN();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case N__PROP: internalSetN((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(N__PROP);
		out.value(getN());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case N__PROP: setN(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.N} type. */
	public static final String N__XML_ELEMENT = "n";

	/** XML attribute or element name of a {@link #getN} property. */
	private static final String N__XML_ATTR = "n";

	@Override
	public String getXmlTagName() {
		return N__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(N__XML_ATTR, Integer.toString(getN()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.base.N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N_Impl readN_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		N_Impl result = new N_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.N} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static N_Impl readN_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case N_Impl.N__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.N_Impl.readN_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
				if (instance instanceof N_Impl) {
					N_Impl result = (N_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.N} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static N_Impl readN_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		N_Impl result = new N_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case "n":
				case "k":
				case "s":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
					if (instance instanceof N_Impl) {
						N_Impl value = (N_Impl) instance;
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
			case N__XML_ATTR: {
				setN(Integer.parseInt(value));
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
			case N__XML_ATTR: {
				setN(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.M.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
