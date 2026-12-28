package test.subtypes.noreflection.data.impl;

/**
 * Implementation of {@link test.subtypes.noreflection.data.B}.
 */
public abstract class B_Impl extends test.subtypes.noreflection.data.impl.C1_Impl implements test.subtypes.noreflection.data.B {

	private test.subtypes.noreflection.data.R _inner = null;

	/**
	 * Creates a {@link B_Impl} instance.
	 */
	public B_Impl() {
		super();
	}

	@Override
	public final test.subtypes.noreflection.data.R getInner() {
		return _inner;
	}

	@Override
	public test.subtypes.noreflection.data.B setInner(test.subtypes.noreflection.data.R value) {
		internalSetInner(value);
		return this;
	}

	/** Internal setter for {@link #getInner()} without chain call utility. */
	protected final void internalSetInner(test.subtypes.noreflection.data.R value) {
		_inner = value;
	}

	@Override
	public final boolean hasInner() {
		return _inner != null;
	}

	@Override
	public test.subtypes.noreflection.data.B setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.noreflection.data.B setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.noreflection.data.B setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__PROP);
			if (test.subtypes.noreflection.data.R.R__TYPE.equals(getInner().jsonType())) {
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
			case INNER__PROP: setInner(test.subtypes.noreflection.data.R.readR(in)); break;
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
			case INNER__ID: setInner(test.subtypes.noreflection.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.noreflection.data.B} type. */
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
			if (test.subtypes.noreflection.data.impl.R_Impl.R__XML_ELEMENT.equals(getInner().getXmlTagName())) {
				getInner().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getInner().writeTo(out);
			}
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.subtypes.noreflection.data.B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B_Impl readB_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case D_Impl.D__XML_ELEMENT: {
				return test.subtypes.noreflection.data.impl.D_Impl.readD_XmlContent(in);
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
				setInner(test.subtypes.noreflection.data.impl.R_Impl.readR_XmlField(in));
				break;
			}
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.noreflection.data.A.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.noreflection.data.B.Visitor<R,A,E>) v, arg);
	}

}
