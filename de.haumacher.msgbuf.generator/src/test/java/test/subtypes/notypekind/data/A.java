package test.subtypes.notypekind.data;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.notypekind.data.R {

	/** @see #getB() */
	String B__PROP = "b";

	/** Identifier for the property {@link #getB()} in binary format. */
	static final int B__ID = 2;

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.notypekind.data.A setB(String value);

	@Override
	test.subtypes.notypekind.data.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.A readA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.A result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case C1.C_1__TYPE: result = test.subtypes.notypekind.data.C1.readC1(in); break;
			case D.D__TYPE: result = test.subtypes.notypekind.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.A readA(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.notypekind.data.A result;
		switch (type) {
			case test.subtypes.notypekind.data.C1.C_1__TYPE_ID: result = test.subtypes.notypekind.data.impl.C1_Impl.readC1_Content(in); break;
			case test.subtypes.notypekind.data.D.D__TYPE_ID: result = test.subtypes.notypekind.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.notypekind.data.impl.A_Impl.readA_XmlContent(in);
	}

}
