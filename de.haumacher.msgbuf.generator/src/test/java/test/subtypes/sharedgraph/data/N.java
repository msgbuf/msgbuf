package test.subtypes.sharedgraph.data;

public interface N extends test.subtypes.sharedgraph.data.M {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.N} instance.
	 */
	static test.subtypes.sharedgraph.data.N create() {
		return new test.subtypes.sharedgraph.data.impl.N_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.N} type in JSON format. */
	String N__TYPE = "N";

	/** @see #getN() */
	String N__PROP = "n";

	int getN();

	/**
	 * @see #getN()
	 */
	test.subtypes.sharedgraph.data.N setN(int value);

	@Override
	test.subtypes.sharedgraph.data.N setK(String value);

	@Override
	test.subtypes.sharedgraph.data.N setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.N readN(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.N) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert N__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.N_Impl result = new test.subtypes.sharedgraph.data.impl.N_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

	/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.N_Impl.readN_XmlContent(in);
	}

}
