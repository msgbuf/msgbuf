package test.subtypes.noxml.data;

public interface C2 extends test.subtypes.noxml.data.R {

	/**
	 * Creates a {@link test.subtypes.noxml.data.C2} instance.
	 */
	static test.subtypes.noxml.data.C2 create() {
		return new test.subtypes.noxml.data.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.subtypes.noxml.data.C2} type in binary format. */
	static final int C_2__TYPE_ID = 4;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 2;

	java.util.List<test.subtypes.noxml.data.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.noxml.data.C2 setChildren(java.util.List<? extends test.subtypes.noxml.data.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.noxml.data.C2 addChildren(test.subtypes.noxml.data.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.noxml.data.R value);

	@Override
	test.subtypes.noxml.data.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.C2_Impl result = new test.subtypes.noxml.data.impl.C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.C2 readC2(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.C2 result = test.subtypes.noxml.data.impl.C2_Impl.readC2_Content(in);
		in.endObject();
		return result;
	}

}
