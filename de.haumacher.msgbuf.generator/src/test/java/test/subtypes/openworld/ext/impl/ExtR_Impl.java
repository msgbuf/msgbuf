package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtR}.
 */
public class ExtR_Impl extends test.subtypes.openworld.base.impl.R_Impl implements test.subtypes.openworld.ext.ExtR {

	private int _x = 0;

	/**
	 * Creates a {@link ExtR_Impl} instance.
	 *
	 * @see test.subtypes.openworld.ext.ExtR#create()
	 */
	public ExtR_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return null;
	}

	@Override
	public final int getX() {
		return _x;
	}

	@Override
	public test.subtypes.openworld.ext.ExtR setX(int value) {
		internalSetX(value);
		return this;
	}

	/** Internal setter for {@link #getX()} without chain call utility. */
	protected final void internalSetX(int value) {
		_listener.beforeSet(this, X__PROP, value);
		_x = value;
		_listener.afterChanged(this, X__PROP);
	}

	@Override
	public test.subtypes.openworld.ext.ExtR setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return EXT_R__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			X__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.openworld.base.impl.R_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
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
			case X__PROP: return getX();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case X__PROP: internalSetX((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(X__PROP);
		out.value(getX());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case X__PROP: setX(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtR} type. */
	public static final String EXT_R__XML_ELEMENT = "ext-r";

	/** XML attribute or element name of a {@link #getX} property. */
	private static final String X__XML_ATTR = "x";

	@Override
	public String getXmlTagName() {
		return EXT_R__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(X__XML_ATTR, Integer.toString(getX()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.ext.ExtR} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtR_Impl readExtR_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtR_Impl result = new ExtR_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.ext.ExtR} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static ExtR_Impl readExtR_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case ExtR_Impl.EXT_R__XML_ELEMENT: {
				return test.subtypes.openworld.ext.impl.ExtR_Impl.readExtR_XmlContent(in);
			}

			case ExtD_Impl.EXT_D__XML_ELEMENT: {
				return test.subtypes.openworld.ext.impl.ExtD_Impl.readExtD_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.ext.ExtR} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static ExtR_Impl readExtR_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtR_Impl result = new ExtR_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case ExtD_Impl.EXT_D__XML_ELEMENT: {
					ExtR_Impl value = test.subtypes.openworld.ext.impl.ExtD_Impl.readExtD_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case "x":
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

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case X__XML_ATTR: {
				setX(Integer.parseInt(value));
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
			case X__XML_ATTR: {
				setX(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

}
