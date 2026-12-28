package test.subtypes.data.impl;

/**
 * Implementation of {@link test.subtypes.data.N}.
 */
public class N_Impl extends test.subtypes.data.impl.M_Impl implements test.subtypes.data.N {

	private int _n = 0;

	/**
	 * Creates a {@link N_Impl} instance.
	 *
	 * @see test.subtypes.data.N#create()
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
	public test.subtypes.data.N setN(int value) {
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
	public test.subtypes.data.N setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.data.N setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return N__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			N__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.data.impl.K_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.data.impl.K_Impl.TRANSIENT_PROPERTIES);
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

	@Override
	public int typeId() {
		return N__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(N__ID);
		out.value(getN());
	}

	/** Helper for creating an object of type {@link test.subtypes.data.N} from a polymorphic composition. */
	public static test.subtypes.data.N readN_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.data.impl.N_Impl result = new N_Impl();
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case N__ID: setN(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.data.N} type. */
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

	/** Creates a new {@link test.subtypes.data.N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N_Impl readN_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		N_Impl result = new N_Impl();
		result.readContentXml(in);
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
	public <R,A,E extends Throwable> R visit(test.subtypes.data.M.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
