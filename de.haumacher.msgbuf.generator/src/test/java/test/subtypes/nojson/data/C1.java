package test.subtypes.nojson.data;

public interface C1 extends test.subtypes.nojson.data.A {

	/**
	 * Creates a {@link test.subtypes.nojson.data.C1} instance.
	 */
	static test.subtypes.nojson.data.C1 create() {
		return new test.subtypes.nojson.data.impl.C1_Impl();
	}

	/** Identifier for the {@link test.subtypes.nojson.data.C1} type in JSON format. */
	String C_1__TYPE = "C1";

	/** @see #getC() */
	String C__PROP = "c";

	/** Identifier for the {@link test.subtypes.nojson.data.C1} type in binary format. */
	static final int C_1__TYPE_ID = 2;

	/** Identifier for the property {@link #getC()} in binary format. */
	static final int C__ID = 3;

	int getC();

	/**
	 * @see #getC()
	 */
	test.subtypes.nojson.data.C1 setC(int value);

	@Override
	test.subtypes.nojson.data.C1 setB(String value);

	@Override
	test.subtypes.nojson.data.C1 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.C1 readC1(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nojson.data.C1 result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.nojson.data.C1.C_1__TYPE_ID: result = test.subtypes.nojson.data.impl.C1_Impl.readC1_Content(in); break;
				case test.subtypes.nojson.data.D.D__TYPE_ID: result = test.subtypes.nojson.data.impl.D_Impl.readD_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.nojson.data.impl.C1_Impl.readC1_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.C1_Impl.readC1_XmlContent(in);
	}

}
