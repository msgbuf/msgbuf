package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.D}.
 */
public class D_Impl extends test.subtypes.openworld.base.impl.B_Impl implements test.subtypes.openworld.base.D {

	private int _d = 0;

	/**
	 * Creates a {@link D_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.D#create()
	 */
	public D_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.D;
	}

	@Override
	public final int getD() {
		return _d;
	}

	@Override
	public test.subtypes.openworld.base.D setD(int value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(int value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public test.subtypes.openworld.base.D setInner(test.subtypes.openworld.base.R value) {
		internalSetInner(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.D setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.D setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.D setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return D__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			D__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.B_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.openworld.base.impl.B_Impl.TRANSIENT_PROPERTIES);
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
			case D__PROP: return getD();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case D__PROP: internalSetD((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__PROP);
		out.value(getD());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case D__PROP: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.D} type. */
	public static final String D__XML_ELEMENT = "d";

	/** XML attribute or element name of a {@link #getD} property. */
	private static final String D__XML_ATTR = "d";

	@Override
	public String getXmlTagName() {
		return D__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(D__XML_ATTR, Integer.toString(getD()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.base.D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D_Impl readD_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		D_Impl result = new D_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.D} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static D_Impl readD_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case D_Impl.D__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.D_Impl.readD_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
				if (instance instanceof D_Impl) {
					D_Impl result = (D_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.D} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static D_Impl readD_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		D_Impl result = new D_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case "d":
				case "inner":
				case "c":
				case "b":
				case "a":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof D_Impl) {
						D_Impl value = (D_Impl) instance;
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
			case D__XML_ATTR: {
				setD(Integer.parseInt(value));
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
			case D__XML_ATTR: {
				setD(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.B.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
