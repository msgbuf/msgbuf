package test.subtypes.nointerfaces.data;

public abstract class M extends test.subtypes.nointerfaces.data.K {

	/** Visitor interface for the {@link test.subtypes.nointerfaces.data.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nointerfaces.data.N}.*/
		R visit(test.subtypes.nointerfaces.data.N self, A arg) throws E;

	}

	/**
	 * Creates a {@link M} instance.
	 */
	protected M() {
		super();
	}

	@Override
	public test.subtypes.nointerfaces.data.M setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.nointerfaces.data.M setS(String value) {
		internalSetS(value);
		return this;
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.M result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.nointerfaces.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.M readM(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nointerfaces.data.M result;
		switch (type) {
			case test.subtypes.nointerfaces.data.N.N__TYPE_ID: result = test.subtypes.nointerfaces.data.N.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.M} type. */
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

	/** Creates a new {@link test.subtypes.nointerfaces.data.M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case N.N__XML_ELEMENT: {
				return test.subtypes.nointerfaces.data.N.readN_XmlContent(in);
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
			default: {
				super.readFieldXmlElement(in, localName);
			}
		}
	}

	/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.M.readM_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.nointerfaces.data.S.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.nointerfaces.data.M.Visitor<R,A,E>) v, arg);
	}

}
