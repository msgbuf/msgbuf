package test.subtypes.nobinary.data;

public interface N extends test.subtypes.nobinary.data.M {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.N} instance.
	 */
	static test.subtypes.nobinary.data.N create() {
		return new test.subtypes.nobinary.data.impl.N_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.N} type in JSON format. */
	String N__TYPE = "N";

	/** @see #getN() */
	String N__PROP = "n";

	int getN();

	/**
	 * @see #getN()
	 */
	test.subtypes.nobinary.data.N setN(int value);

	@Override
	test.subtypes.nobinary.data.N setK(String value);

	@Override
	test.subtypes.nobinary.data.N setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.N_Impl result = new test.subtypes.nobinary.data.impl.N_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.N_Impl.readN_XmlContent(in);
	}

}
