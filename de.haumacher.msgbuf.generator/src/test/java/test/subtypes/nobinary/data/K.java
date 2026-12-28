package test.subtypes.nobinary.data;

/**
 * Concrete message with subtypes below an abstract root.
 */
public interface K extends test.subtypes.nobinary.data.S {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.K} instance.
	 */
	static test.subtypes.nobinary.data.K create() {
		return new test.subtypes.nobinary.data.impl.K_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.K} type in JSON format. */
	String K__TYPE = "K";

	/** @see #getK() */
	String K__PROP = "k";

	String getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.nobinary.data.K setK(String value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	@Override
	test.subtypes.nobinary.data.K setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.K readK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.nobinary.data.K result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case K.K__TYPE: result = test.subtypes.nobinary.data.K.readK(in); break;
				case L.L__TYPE: result = test.subtypes.nobinary.data.L.readL(in); break;
				case N.N__TYPE: result = test.subtypes.nobinary.data.N.readN(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.nobinary.data.impl.K_Impl result = new test.subtypes.nobinary.data.impl.K_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.K_Impl.readK_XmlContent(in);
	}

}
