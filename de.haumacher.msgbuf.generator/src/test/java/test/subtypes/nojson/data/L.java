package test.subtypes.nojson.data;

public interface L extends test.subtypes.nojson.data.K {

	/**
	 * Creates a {@link test.subtypes.nojson.data.L} instance.
	 */
	static test.subtypes.nojson.data.L create() {
		return new test.subtypes.nojson.data.impl.L_Impl();
	}

	/** Identifier for the {@link test.subtypes.nojson.data.L} type in JSON format. */
	String L__TYPE = "L";

	/** @see #getL() */
	String L__PROP = "l";

	/** Identifier for the {@link test.subtypes.nojson.data.L} type in binary format. */
	static final int L__TYPE_ID = 7;

	/** Identifier for the property {@link #getL()} in binary format. */
	static final int L__ID = 3;

	String getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.nojson.data.L setL(String value);

	@Override
	test.subtypes.nojson.data.L setK(String value);

	@Override
	test.subtypes.nojson.data.L setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.L readL(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nojson.data.L result = test.subtypes.nojson.data.impl.L_Impl.readL_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.L_Impl.readL_XmlContent(in);
	}

}
