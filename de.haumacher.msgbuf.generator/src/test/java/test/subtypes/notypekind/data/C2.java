package test.subtypes.notypekind.data;

public interface C2 extends test.subtypes.notypekind.data.R {

	/**
	 * Creates a {@link test.subtypes.notypekind.data.C2} instance.
	 */
	static test.subtypes.notypekind.data.C2 create() {
		return new test.subtypes.notypekind.data.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.notypekind.data.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.subtypes.notypekind.data.C2} type in binary format. */
	static final int C_2__TYPE_ID = 4;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 2;

	java.util.List<test.subtypes.notypekind.data.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.notypekind.data.C2 setChildren(java.util.List<? extends test.subtypes.notypekind.data.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.notypekind.data.C2 addChildren(test.subtypes.notypekind.data.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.notypekind.data.R value);

	@Override
	test.subtypes.notypekind.data.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.impl.C2_Impl result = new test.subtypes.notypekind.data.impl.C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.C2 readC2(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.notypekind.data.C2 result = test.subtypes.notypekind.data.impl.C2_Impl.readC2_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.notypekind.data.impl.C2_Impl.readC2_XmlContent(in);
	}

}
