package test.subtypes.nobinary.data;

public interface C2 extends test.subtypes.nobinary.data.R {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.C2} instance.
	 */
	static test.subtypes.nobinary.data.C2 create() {
		return new test.subtypes.nobinary.data.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	java.util.List<test.subtypes.nobinary.data.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.nobinary.data.C2 setChildren(java.util.List<? extends test.subtypes.nobinary.data.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.nobinary.data.C2 addChildren(test.subtypes.nobinary.data.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.nobinary.data.R value);

	@Override
	test.subtypes.nobinary.data.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.C2_Impl result = new test.subtypes.nobinary.data.impl.C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.C2_Impl.readC2_XmlContent(in);
	}

}
