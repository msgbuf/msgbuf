package test.subtypes.nojson.data;

public interface N extends test.subtypes.nojson.data.M {

	/**
	 * Creates a {@link test.subtypes.nojson.data.N} instance.
	 */
	static test.subtypes.nojson.data.N create() {
		return new test.subtypes.nojson.data.impl.N_Impl();
	}

	/** Identifier for the {@link test.subtypes.nojson.data.N} type in JSON format. */
	String N__TYPE = "N";

	/** @see #getN() */
	String N__PROP = "n";

	/** Identifier for the {@link test.subtypes.nojson.data.N} type in binary format. */
	static final int N__TYPE_ID = 2;

	/** Identifier for the property {@link #getN()} in binary format. */
	static final int N__ID = 3;

	int getN();

	/**
	 * @see #getN()
	 */
	test.subtypes.nojson.data.N setN(int value);

	@Override
	test.subtypes.nojson.data.N setK(String value);

	@Override
	test.subtypes.nojson.data.N setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.N readN(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nojson.data.N result = test.subtypes.nojson.data.impl.N_Impl.readN_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.N_Impl.readN_XmlContent(in);
	}

}
