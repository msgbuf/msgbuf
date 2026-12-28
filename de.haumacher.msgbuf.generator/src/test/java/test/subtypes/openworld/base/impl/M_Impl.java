package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.M}.
 */
public abstract class M_Impl extends test.subtypes.openworld.base.impl.K_Impl implements test.subtypes.openworld.base.M {

	/**
	 * Creates a {@link M_Impl} instance.
	 */
	public M_Impl() {
		super();
	}

	@Override
	public test.subtypes.openworld.base.M setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.base.M setS(String value) {
		internalSetS(value);
		return this;
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.M} type. */
	public static final String M__XML_ELEMENT = "m";

	/** Serializes all fields that are written as XML attributes. */
	@Override
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeAttributes(out);
	}

	/** Serializes all fields that are written as XML elements. */
	@Override
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		super.writeElements(out);
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.openworld.base.M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M_Impl readM_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case N_Impl.N__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.N_Impl.readN_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
				if (instance instanceof M_Impl) {
					M_Impl result = (M_Impl) instance;
					result.readContentXml(in);
					return result;
				}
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
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.openworld.base.S.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.openworld.base.M.Visitor<R,A,E>) v, arg);
	}

}
