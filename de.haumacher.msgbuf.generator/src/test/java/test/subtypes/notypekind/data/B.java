package test.subtypes.notypekind.data;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.notypekind.data.C1 {

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/** Identifier for the property {@link #getInner()} in binary format. */
	static final int INNER__ID = 4;

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.notypekind.data.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.notypekind.data.B setInner(test.subtypes.notypekind.data.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.notypekind.data.B setC(int value);

	@Override
	test.subtypes.notypekind.data.B setB(String value);

	@Override
	test.subtypes.notypekind.data.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.B result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.notypekind.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.notypekind.data.B result;
		switch (type) {
			case test.subtypes.notypekind.data.D.D__TYPE_ID: result = test.subtypes.notypekind.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.notypekind.data.impl.B_Impl.readB_XmlContent(in);
	}

}
