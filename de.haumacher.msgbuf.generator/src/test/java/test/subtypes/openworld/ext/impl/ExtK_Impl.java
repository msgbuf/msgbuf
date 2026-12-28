package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtK}.
 */
public class ExtK_Impl extends test.subtypes.openworld.base.impl.K_Impl implements test.subtypes.openworld.ext.ExtK {

	private int _v = 0;

	/**
	 * Creates a {@link ExtK_Impl} instance.
	 *
	 * @see test.subtypes.openworld.ext.ExtK#create()
	 */
	public ExtK_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return null;
	}

	@Override
	public final int getV() {
		return _v;
	}

	@Override
	public test.subtypes.openworld.ext.ExtK setV(int value) {
		internalSetV(value);
		return this;
	}

	/** Internal setter for {@link #getV()} without chain call utility. */
	protected final void internalSetV(int value) {
		_listener.beforeSet(this, V__PROP, value);
		_v = value;
		_listener.afterChanged(this, V__PROP);
	}

	@Override
	public test.subtypes.openworld.ext.ExtK setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.ext.ExtK setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return EXT_K__TYPE;
	}

	@SuppressWarnings("hiding")
	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			V__PROP);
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
			case V__PROP: return getV();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case V__PROP: internalSetV((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(V__PROP);
		out.value(getV());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case V__PROP: setV(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtK} type. */
	public static final String EXT_K__XML_ELEMENT = "ext-k";

	/** XML attribute or element name of a {@link #getV} property. */
	private static final String V__XML_ATTR = "v";

	@Override
	public String getXmlTagName() {
		return EXT_K__XML_ELEMENT;
	}

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
		out.writeAttribute(V__XML_ATTR, Integer.toString(getV()));
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.ext.ExtK} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtK_Impl readExtK_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtK_Impl result = new ExtK_Impl();
		result.readContentXml(in);
		return result;
	}

	@Override
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case V__XML_ATTR: {
				setV(Integer.parseInt(value));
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
			case V__XML_ATTR: {
				setV(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.S.Visitor<R,A,E> v, A arg) throws E {
		if (v instanceof test.subtypes.openworld.ext.ExtK.Visitor) {
			return ((test.subtypes.openworld.ext.ExtK.Visitor<R,A,E>) v).visit(this, arg);
		}
		return v.visitDefault(this, arg);
	}

}
