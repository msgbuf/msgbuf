package test.transientprops.data;

public interface B extends test.transientprops.data.A {

	/**
	 * Creates a {@link test.transientprops.data.B} instance.
	 */
	static test.transientprops.data.B create() {
		return new test.transientprops.data.impl.B_Impl();
	}

	/** Identifier for the {@link test.transientprops.data.B} type in JSON format. */
	String B__TYPE = "B";

	/** @see #getY1() */
	String Y_1__PROP = "y1";

	/** @see #getY2() */
	String Y_2__PROP = "y2";

	/** Identifier for the {@link test.transientprops.data.B} type in binary format. */
	static final int B__TYPE_ID = 2;

	/** Identifier for the property {@link #getY1()} in binary format. */
	static final int Y_1__ID = 3;

	String getY1();

	/**
	 * @see #getY1()
	 */
	test.transientprops.data.B setY1(String value);

	String getY2();

	/**
	 * @see #getY2()
	 */
	test.transientprops.data.B setY2(String value);

	@Override
	test.transientprops.data.B setX1(String value);

	@Override
	test.transientprops.data.B setX2(String value);

	/** Reads a new instance from the given reader. */
	static test.transientprops.data.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.transientprops.data.B result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case B.B__TYPE: result = test.transientprops.data.B.readB(in); break;
				case C.C__TYPE: result = test.transientprops.data.C.readC(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.transientprops.data.impl.B_Impl result = new test.transientprops.data.impl.B_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.transientprops.data.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.transientprops.data.B result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.transientprops.data.B.B__TYPE_ID: result = test.transientprops.data.impl.B_Impl.readB_Content(in); break;
				case test.transientprops.data.C.C__TYPE_ID: result = test.transientprops.data.impl.C_Impl.readC_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.transientprops.data.impl.B_Impl.readB_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.transientprops.data.impl.B_Impl.readB_XmlContent(in);
	}

}
