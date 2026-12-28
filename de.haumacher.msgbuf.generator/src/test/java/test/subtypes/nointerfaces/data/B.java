package test.subtypes.nointerfaces.data;

/**
 * Abstract message below a concrete message.
 */
public abstract class B extends test.subtypes.nointerfaces.data.C1 {

	/** Visitor interface for the {@link test.subtypes.nointerfaces.data.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nointerfaces.data.D}.*/
		R visit(test.subtypes.nointerfaces.data.D self, A arg) throws E;

	}

	/** @see #getInner() */
	public static final String INNER__PROP = "inner";

	/** Identifier for the property {@link #getInner()} in binary format. */
	static final int INNER__ID = 4;

	private test.subtypes.nointerfaces.data.R _inner = null;

	/**
	 * Creates a {@link B} instance.
	 */
	protected B() {
		super();
	}

	/**
	 * Referencing the root recursively.
	 */
	public final test.subtypes.nointerfaces.data.R getInner() {
		return _inner;
	}

	/**
	 * @see #getInner()
	 */
	public test.subtypes.nointerfaces.data.B setInner(test.subtypes.nointerfaces.data.R value) {
		internalSetInner(value);
		return this;
	}

	/** Internal setter for {@link #getInner()} without chain call utility. */
	protected final void internalSetInner(test.subtypes.nointerfaces.data.R value) {
		_listener.beforeSet(this, INNER__PROP, value);
		_inner = value;
		_listener.afterChanged(this, INNER__PROP);
	}

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	public final boolean hasInner() {
		return _inner != null;
	}

	@Override
	public test.subtypes.nointerfaces.data.B setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.B setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.B setA(String value) {
		internalSetA(value);
		return this;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			INNER__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.nointerfaces.data.C1.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.nointerfaces.data.C1.TRANSIENT_PROPERTIES);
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
			case INNER__PROP: return getInner();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case INNER__PROP: internalSetInner((test.subtypes.nointerfaces.data.R) value); break;
			default: super.set(field, value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.B result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.nointerfaces.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__PROP);
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(getInner().jsonType())) {
				getInner().writeTo(out);
			} else {
				out.beginArray();
				out.value(getInner().jsonType());
				getInner().writeContent(out);
				out.endArray();
			}
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case INNER__PROP: setInner(test.subtypes.nointerfaces.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__ID);
			getInner().writeTo(out);
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nointerfaces.data.B result;
		switch (type) {
			case test.subtypes.nointerfaces.data.D.D__TYPE_ID: result = test.subtypes.nointerfaces.data.D.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case INNER__ID: setInner(test.subtypes.nointerfaces.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.B} type. */
	public static final String B__XML_ELEMENT = "b";

	/** XML attribute or element name of a {@link #getInner} property. */
	private static final String INNER__XML_ATTR = "inner";

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		if (hasInner()) {
			out.writeStartElement(INNER__XML_ATTR);
			if (test.subtypes.nointerfaces.data.R.R__XML_ELEMENT.equals(getInner().getXmlTagName())) {
				getInner().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getInner().writeTo(out);
			}
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case D.D__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.D.readD_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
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
			case INNER__XML_ATTR: {
				setInner(test.subtypes.nointerfaces.data.R.readR_XmlField(in));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.B.readB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.A.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.nointerfaces.data.B.Visitor<R,A,E>) v, arg);
	}

}
