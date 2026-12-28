package test.subtypes.noxml.data;

public interface L extends test.subtypes.noxml.data.K {

	/**
	 * Creates a {@link test.subtypes.noxml.data.L} instance.
	 */
	static test.subtypes.noxml.data.L create() {
		return new test.subtypes.noxml.data.impl.L_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.L} type in JSON format. */
	String L__TYPE = "L";

	/** @see #getL() */
	String L__PROP = "l";

	/** Identifier for the {@link test.subtypes.noxml.data.L} type in binary format. */
	static final int L__TYPE_ID = 7;

	/** Identifier for the property {@link #getL()} in binary format. */
	static final int L__ID = 3;

	String getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.noxml.data.L setL(String value);

	@Override
	test.subtypes.noxml.data.L setK(String value);

	@Override
	test.subtypes.noxml.data.L setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.L readL(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.L_Impl result = new test.subtypes.noxml.data.impl.L_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.L readL(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.L result = test.subtypes.noxml.data.impl.L_Impl.readL_Content(in);
		in.endObject();
		return result;
	}

}
