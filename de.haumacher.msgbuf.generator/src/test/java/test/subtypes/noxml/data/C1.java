package test.subtypes.noxml.data;

public interface C1 extends test.subtypes.noxml.data.A {

	/**
	 * Creates a {@link test.subtypes.noxml.data.C1} instance.
	 */
	static test.subtypes.noxml.data.C1 create() {
		return new test.subtypes.noxml.data.impl.C1_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.C1} type in JSON format. */
	String C_1__TYPE = "C1";

	/** @see #getC() */
	String C__PROP = "c";

	/** Identifier for the {@link test.subtypes.noxml.data.C1} type in binary format. */
	static final int C_1__TYPE_ID = 2;

	/** Identifier for the property {@link #getC()} in binary format. */
	static final int C__ID = 3;

	int getC();

	/**
	 * @see #getC()
	 */
	test.subtypes.noxml.data.C1 setC(int value);

	@Override
	test.subtypes.noxml.data.C1 setB(String value);

	@Override
	test.subtypes.noxml.data.C1 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.C1 readC1(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.noxml.data.C1 result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case C1.C_1__TYPE: result = test.subtypes.noxml.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.noxml.data.D.readD(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.noxml.data.impl.C1_Impl result = new test.subtypes.noxml.data.impl.C1_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.C1 readC1(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.C1 result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.noxml.data.C1.C_1__TYPE_ID: result = test.subtypes.noxml.data.impl.C1_Impl.readC1_Content(in); break;
				case test.subtypes.noxml.data.D.D__TYPE_ID: result = test.subtypes.noxml.data.impl.D_Impl.readD_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.noxml.data.impl.C1_Impl.readC1_Content(in, field);
		}
		in.endObject();
		return result;
	}

}
