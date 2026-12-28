package test.subtypes.noreflection.data;

public interface C2 extends test.subtypes.noreflection.data.R {

	/**
	 * Creates a {@link test.subtypes.noreflection.data.C2} instance.
	 */
	static test.subtypes.noreflection.data.C2 create() {
		return new test.subtypes.noreflection.data.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.noreflection.data.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.subtypes.noreflection.data.C2} type in binary format. */
	static final int C_2__TYPE_ID = 4;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 2;

	java.util.List<test.subtypes.noreflection.data.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.noreflection.data.C2 setChildren(java.util.List<? extends test.subtypes.noreflection.data.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.noreflection.data.C2 addChildren(test.subtypes.noreflection.data.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.noreflection.data.R value);

	@Override
	test.subtypes.noreflection.data.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.impl.C2_Impl result = new test.subtypes.noreflection.data.impl.C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.C2 readC2(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noreflection.data.C2 result = test.subtypes.noreflection.data.impl.C2_Impl.readC2_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.noreflection.data.impl.C2_Impl.readC2_XmlContent(in);
	}

}
