package test.subtypes.noxml.data;

public interface D extends test.subtypes.noxml.data.B {

	/**
	 * Creates a {@link test.subtypes.noxml.data.D} instance.
	 */
	static test.subtypes.noxml.data.D create() {
		return new test.subtypes.noxml.data.impl.D_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.D} type in JSON format. */
	String D__TYPE = "D";

	/** @see #getD() */
	String D__PROP = "d";

	/** Identifier for the {@link test.subtypes.noxml.data.D} type in binary format. */
	static final int D__TYPE_ID = 3;

	/** Identifier for the property {@link #getD()} in binary format. */
	static final int D__ID = 5;

	int getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.noxml.data.D setD(int value);

	@Override
	test.subtypes.noxml.data.D setInner(test.subtypes.noxml.data.R value);

	@Override
	test.subtypes.noxml.data.D setC(int value);

	@Override
	test.subtypes.noxml.data.D setB(String value);

	@Override
	test.subtypes.noxml.data.D setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.D_Impl result = new test.subtypes.noxml.data.impl.D_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.D readD(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.D result = test.subtypes.noxml.data.impl.D_Impl.readD_Content(in);
		in.endObject();
		return result;
	}

}
