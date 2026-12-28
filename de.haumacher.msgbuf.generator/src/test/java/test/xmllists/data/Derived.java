package test.xmllists.data;

public interface Derived extends test.xmllists.data.Base {

	/**
	 * Creates a {@link test.xmllists.data.Derived} instance.
	 */
	static test.xmllists.data.Derived create() {
		return new test.xmllists.data.impl.Derived_Impl();
	}

	/** Identifier for the {@link test.xmllists.data.Derived} type in JSON format. */
	String DERIVED__TYPE = "Derived";

	/** @see #getId() */
	String ID__PROP = "id";

	/** @see #getTags() */
	String TAGS__PROP = "tags";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	/** Identifier for the {@link test.xmllists.data.Derived} type in binary format. */
	static final int DERIVED__TYPE_ID = 2;

	/** Identifier for the property {@link #getId()} in binary format. */
	static final int ID__ID = 8;

	/** Identifier for the property {@link #getTags()} in binary format. */
	static final int TAGS__ID = 9;

	/** Identifier for the property {@link #getChildren()} in binary format. */
	static final int CHILDREN__ID = 10;

	String getId();

	/**
	 * @see #getId()
	 */
	test.xmllists.data.Derived setId(String value);

	java.util.List<String> getTags();

	/**
	 * @see #getTags()
	 */
	test.xmllists.data.Derived setTags(java.util.List<? extends String> value);

	/**
	 * Adds a value to the {@link #getTags()} list.
	 */
	test.xmllists.data.Derived addTag(String value);

	/**
	 * Removes a value from the {@link #getTags()} list.
	 */
	void removeTag(String value);

	java.util.List<test.xmllists.data.Derived> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.xmllists.data.Derived setChildren(java.util.List<? extends test.xmllists.data.Derived> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.xmllists.data.Derived addChildren(test.xmllists.data.Derived value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.xmllists.data.Derived value);

	@Override
	test.xmllists.data.Derived setNames(java.util.List<? extends String> value);

	@Override
	test.xmllists.data.Derived addName(String value);

	@Override
	test.xmllists.data.Derived setValues(java.util.List<? extends Object> value);

	@Override
	test.xmllists.data.Derived addValue(Object value);

	@Override
	test.xmllists.data.Derived setRenamed(java.util.List<? extends String> value);

	@Override
	test.xmllists.data.Derived addRenamed(String value);

	@Override
	test.xmllists.data.Derived setOptional(java.util.List<? extends String> value);

	@Override
	test.xmllists.data.Derived addOptional(String value);

	@Override
	test.xmllists.data.Derived setModes(java.util.List<? extends test.xmllists.data.Mode> value);

	@Override
	test.xmllists.data.Derived addMode(test.xmllists.data.Mode value);

	@Override
	test.xmllists.data.Derived setNumbers(java.util.List<? extends Integer> value);

	@Override
	test.xmllists.data.Derived addNumber(int value);

	@Override
	test.xmllists.data.Derived setLabel(String value);

	/** Reads a new instance from the given reader. */
	static test.xmllists.data.Derived readDerived(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.xmllists.data.impl.Derived_Impl result = new test.xmllists.data.impl.Derived_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.xmllists.data.Derived readDerived(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.xmllists.data.Derived result = test.xmllists.data.impl.Derived_Impl.readDerived_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link Derived} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Derived readDerived(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.xmllists.data.impl.Derived_Impl.readDerived_XmlContent(in);
	}

}
