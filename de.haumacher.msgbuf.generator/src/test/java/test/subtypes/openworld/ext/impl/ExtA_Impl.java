package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtA}.
 */
public class ExtA_Impl extends test.subtypes.openworld.base.impl.A_Impl implements test.subtypes.openworld.ext.ExtA {

	private int _y = 0;

	/**
	 * Creates a {@link ExtA_Impl} instance.
	 *
	 * @see test.subtypes.openworld.ext.ExtA#create()
	 */
	public ExtA_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return null;
	}

	@Override
	public final int getY() {
		return _y;
	}

	@Override
	public test.subtypes.openworld.ext.ExtA setY(int value) {
		internalSetY(value);
		return this;
	}

	/** Internal setter for {@link #getY()} without chain call utility. */
	protected final void internalSetY(int value) {
		_listener.beforeSet(this, Y__PROP, value);
		_y = value;
		_listener.afterChanged(this, Y__PROP);
	}

	@Override
	public test.subtypes.openworld.ext.ExtA setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.ext.ExtA setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return EXT_A__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			Y__PROP);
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
			case Y__PROP: return getY();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case Y__PROP: internalSetY((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(Y__PROP);
		out.value(getY());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case Y__PROP: setY(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtA} type. */
	public static final String EXT_A__XML_ELEMENT = "ext-a";

	/** XML attribute or element name of a {@link #getY} property. */
	private static final String Y__XML_ATTR = "y";

	@Override
	public String getXmlTagName() {
		return EXT_A__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(Y__XML_ATTR, Integer.toString(getY()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.ext.ExtA} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtA_Impl readExtA_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtA_Impl result = new ExtA_Impl();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case Y__XML_ATTR: {
				setY(Integer.parseInt(value));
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
			case Y__XML_ATTR: {
				setY(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.A.Visitor<R,A,E> v, A arg) throws E {
		if (v instanceof test.subtypes.openworld.ext.ExtA.Visitor) {
			return ((test.subtypes.openworld.ext.ExtA.Visitor<R,A,E>) v).visit(this, arg);
		}
		return v.visitDefault(this, arg);
	}

}
