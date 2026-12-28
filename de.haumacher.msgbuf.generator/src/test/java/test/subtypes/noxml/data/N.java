package test.subtypes.noxml.data;

public interface N extends test.subtypes.noxml.data.M {

	/**
	 * Creates a {@link test.subtypes.noxml.data.N} instance.
	 */
	static test.subtypes.noxml.data.N create() {
		return new test.subtypes.noxml.data.impl.N_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.N} type in JSON format. */
	String N__TYPE = "N";

	/** @see #getN() */
	String N__PROP = "n";

	/** Identifier for the {@link test.subtypes.noxml.data.N} type in binary format. */
	static final int N__TYPE_ID = 2;

	/** Identifier for the property {@link #getN()} in binary format. */
	static final int N__ID = 3;

	int getN();

	/**
	 * @see #getN()
	 */
	test.subtypes.noxml.data.N setN(int value);

	@Override
	test.subtypes.noxml.data.N setK(String value);

	@Override
	test.subtypes.noxml.data.N setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.N_Impl result = new test.subtypes.noxml.data.impl.N_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.N readN(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.N result = test.subtypes.noxml.data.impl.N_Impl.readN_Content(in);
		in.endObject();
		return result;
	}

}
