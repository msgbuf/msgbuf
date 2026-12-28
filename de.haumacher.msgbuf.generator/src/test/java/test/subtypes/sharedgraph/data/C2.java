package test.subtypes.sharedgraph.data;

public interface C2 extends test.subtypes.sharedgraph.data.R {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.C2} instance.
	 */
	static test.subtypes.sharedgraph.data.C2 create() {
		return new test.subtypes.sharedgraph.data.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	java.util.List<test.subtypes.sharedgraph.data.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.sharedgraph.data.C2 setChildren(java.util.List<? extends test.subtypes.sharedgraph.data.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.sharedgraph.data.C2 addChildren(test.subtypes.sharedgraph.data.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.sharedgraph.data.R value);

	@Override
	test.subtypes.sharedgraph.data.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.C2 readC2(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.C2) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert C_2__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.C2_Impl result = new test.subtypes.sharedgraph.data.impl.C2_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.C2_Impl.readC2_XmlContent(in);
	}

}
