package test.subtypes.nobinary.data;

public interface C1 extends test.subtypes.nobinary.data.A {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.C1} instance.
	 */
	static test.subtypes.nobinary.data.C1 create() {
		return new test.subtypes.nobinary.data.impl.C1_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.C1} type in JSON format. */
	String C_1__TYPE = "C1";

	/** @see #getC() */
	String C__PROP = "c";

	int getC();

	/**
	 * @see #getC()
	 */
	test.subtypes.nobinary.data.C1 setC(int value);

	@Override
	test.subtypes.nobinary.data.C1 setB(String value);

	@Override
	test.subtypes.nobinary.data.C1 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.C1 readC1(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.nobinary.data.C1 result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case C1.C_1__TYPE: result = test.subtypes.nobinary.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.nobinary.data.D.readD(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.nobinary.data.impl.C1_Impl result = new test.subtypes.nobinary.data.impl.C1_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.C1_Impl.readC1_XmlContent(in);
	}

}
