package test.subtypes.notypekind.data.impl;

/**
 * Implementation of {@link test.subtypes.notypekind.data.B}.
 */
public abstract class B_Impl extends test.subtypes.notypekind.data.impl.C1_Impl implements test.subtypes.notypekind.data.B {

	private test.subtypes.notypekind.data.R _inner = null;

	/**
	 * Creates a {@link B_Impl} instance.
	 */
	public B_Impl() {
		super();
	}

	@Override
	public final test.subtypes.notypekind.data.R getInner() {
		return _inner;
	}

	@Override
	public test.subtypes.notypekind.data.B setInner(test.subtypes.notypekind.data.R value) {
		internalSetInner(value);
		return this;
	}

	/** Internal setter for {@link #getInner()} without chain call utility. */
	protected final void internalSetInner(test.subtypes.notypekind.data.R value) {
		_listener.beforeSet(this, INNER__PROP, value);
		_inner = value;
		_listener.afterChanged(this, INNER__PROP);
	}

	@Override
	public final boolean hasInner() {
		return _inner != null;
	}

	@Override
	public test.subtypes.notypekind.data.B setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.notypekind.data.B setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.notypekind.data.B setA(String value) {
		internalSetA(value);
		return this;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			INNER__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.notypekind.data.impl.C1_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.notypekind.data.impl.C1_Impl.TRANSIENT_PROPERTIES);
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
			case INNER__PROP: internalSetInner((test.subtypes.notypekind.data.R) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__PROP);
			if (test.subtypes.notypekind.data.R.R__TYPE.equals(getInner().jsonType())) {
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
			case INNER__PROP: setInner(test.subtypes.notypekind.data.R.readR(in)); break;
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

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case INNER__ID: setInner(test.subtypes.notypekind.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.notypekind.data.B} type. */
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
			if (test.subtypes.notypekind.data.impl.R_Impl.R__XML_ELEMENT.equals(getInner().getXmlTagName())) {
				getInner().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getInner().writeTo(out);
			}
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.notypekind.data.B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B_Impl readB_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case D_Impl.D__XML_ELEMENT: {
				return test.subtypes.notypekind.data.impl.D_Impl.readD_XmlContent(in);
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
				setInner(test.subtypes.notypekind.data.impl.R_Impl.readR_XmlField(in));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

}
