package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtD}.
 */
public class ExtD_Impl extends test.subtypes.openworld.ext.impl.ExtB_Impl implements test.subtypes.openworld.ext.ExtD {

	/**
	 * Creates a {@link ExtD_Impl} instance.
	 *
	 * @see test.subtypes.openworld.ext.ExtD#create()
	 */
	public ExtD_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return null;
	}

	@Override
	public test.subtypes.openworld.ext.ExtD setZ(String value) {
		internalSetZ(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.ext.ExtD setX(int value) {
		internalSetX(value);
		return this;
	}

	@Override
	public test.subtypes.openworld.ext.ExtD setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return EXT_D__TYPE;
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtD} type. */
	public static final String EXT_D__XML_ELEMENT = "ext-d";

	@Override
	public String getXmlTagName() {
		return EXT_D__XML_ELEMENT;
	}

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

	/** Creates a new {@link test.subtypes.openworld.ext.ExtD} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtD_Impl readExtD_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtD_Impl result = new ExtD_Impl();
		result.readContentXml(in);
		return result;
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
	public <R,A,E extends Throwable> R visit(test.subtypes.openworld.ext.ExtB.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
