package test.subtypes.nobinary.data;

public interface D extends test.subtypes.nobinary.data.B {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.D} instance.
	 */
	static test.subtypes.nobinary.data.D create() {
		return new test.subtypes.nobinary.data.impl.D_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.D} type in JSON format. */
	String D__TYPE = "D";

	/** @see #getD() */
	String D__PROP = "d";

	int getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.nobinary.data.D setD(int value);

	@Override
	test.subtypes.nobinary.data.D setInner(test.subtypes.nobinary.data.R value);

	@Override
	test.subtypes.nobinary.data.D setC(int value);

	@Override
	test.subtypes.nobinary.data.D setB(String value);

	@Override
	test.subtypes.nobinary.data.D setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.D_Impl result = new test.subtypes.nobinary.data.impl.D_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.D_Impl.readD_XmlContent(in);
	}

}
