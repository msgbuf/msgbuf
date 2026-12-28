package test.subtypes.sharedgraph.data;

public interface D extends test.subtypes.sharedgraph.data.B {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.D} instance.
	 */
	static test.subtypes.sharedgraph.data.D create() {
		return new test.subtypes.sharedgraph.data.impl.D_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.D} type in JSON format. */
	String D__TYPE = "D";

	/** @see #getD() */
	String D__PROP = "d";

	int getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.sharedgraph.data.D setD(int value);

	@Override
	test.subtypes.sharedgraph.data.D setInner(test.subtypes.sharedgraph.data.R value);

	@Override
	test.subtypes.sharedgraph.data.D setC(int value);

	@Override
	test.subtypes.sharedgraph.data.D setB(String value);

	@Override
	test.subtypes.sharedgraph.data.D setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.D readD(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.D) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert D__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.D_Impl result = new test.subtypes.sharedgraph.data.impl.D_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

	/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.D_Impl.readD_XmlContent(in);
	}

}
