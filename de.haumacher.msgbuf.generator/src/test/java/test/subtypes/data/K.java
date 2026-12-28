package test.subtypes.data;

/**
 * Concrete message with subtypes below an abstract root.
 */
public interface K extends test.subtypes.data.S {

	/**
	 * Creates a {@link test.subtypes.data.K} instance.
	 */
	static test.subtypes.data.K create() {
		return new test.subtypes.data.impl.K_Impl();
	}

	/** Identifier for the {@link test.subtypes.data.K} type in JSON format. */
	String K__TYPE = "K";

	/** @see #getK() */
	String K__PROP = "k";

	/** Identifier for the {@link test.subtypes.data.K} type in binary format. */
	static final int K__TYPE_ID = 1;

	/** Identifier for the property {@link #getK()} in binary format. */
	static final int K__ID = 2;

	String getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.data.K setK(String value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	@Override
	test.subtypes.data.K setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.data.K readK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.data.K result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case K.K__TYPE: result = test.subtypes.data.K.readK(in); break;
				case L.L__TYPE: result = test.subtypes.data.L.readL(in); break;
				case N.N__TYPE: result = test.subtypes.data.N.readN(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.data.impl.K_Impl result = new test.subtypes.data.impl.K_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.data.K readK(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.data.K result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.data.K.K__TYPE_ID: result = test.subtypes.data.impl.K_Impl.readK_Content(in); break;
				case test.subtypes.data.L.L__TYPE_ID: result = test.subtypes.data.impl.L_Impl.readL_Content(in); break;
				case test.subtypes.data.N.N__TYPE_ID: result = test.subtypes.data.impl.N_Impl.readN_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.data.impl.K_Impl.readK_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.data.impl.K_Impl.readK_XmlContent(in);
	}

}
