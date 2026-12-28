package test.subtypes.nobinary.data;

public interface L extends test.subtypes.nobinary.data.K {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.L} instance.
	 */
	static test.subtypes.nobinary.data.L create() {
		return new test.subtypes.nobinary.data.impl.L_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.L} type in JSON format. */
	String L__TYPE = "L";

	/** @see #getL() */
	String L__PROP = "l";

	String getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.nobinary.data.L setL(String value);

	@Override
	test.subtypes.nobinary.data.L setK(String value);

	@Override
	test.subtypes.nobinary.data.L setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.L readL(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.L_Impl result = new test.subtypes.nobinary.data.impl.L_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.L_Impl.readL_XmlContent(in);
	}

}
