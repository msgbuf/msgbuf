package test.subtypes.sharedgraph.data;

public interface L extends test.subtypes.sharedgraph.data.K {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.L} instance.
	 */
	static test.subtypes.sharedgraph.data.L create() {
		return new test.subtypes.sharedgraph.data.impl.L_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.L} type in JSON format. */
	String L__TYPE = "L";

	/** @see #getL() */
	String L__PROP = "l";

	String getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.sharedgraph.data.L setL(String value);

	@Override
	test.subtypes.sharedgraph.data.L setK(String value);

	@Override
	test.subtypes.sharedgraph.data.L setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.L readL(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.L) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert L__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.L_Impl result = new test.subtypes.sharedgraph.data.impl.L_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

	/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.L_Impl.readL_XmlContent(in);
	}

}
