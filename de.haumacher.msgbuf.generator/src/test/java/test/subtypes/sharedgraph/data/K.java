package test.subtypes.sharedgraph.data;

/**
 * Concrete message with subtypes below an abstract root.
 */
public interface K extends test.subtypes.sharedgraph.data.S {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.K} instance.
	 */
	static test.subtypes.sharedgraph.data.K create() {
		return new test.subtypes.sharedgraph.data.impl.K_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.K} type in JSON format. */
	String K__TYPE = "K";

	/** @see #getK() */
	String K__PROP = "k";

	String getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.sharedgraph.data.K setK(String value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	@Override
	test.subtypes.sharedgraph.data.K setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.K readK(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.K) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.K result;
		in.beginArray();
		String type = in.nextString();
		int id = in.nextInt();
		switch (type) {
			case K.K__TYPE: result = test.subtypes.sharedgraph.data.K.create(); break;
			case L.L__TYPE: result = test.subtypes.sharedgraph.data.L.create(); break;
			case N.N__TYPE: result = test.subtypes.sharedgraph.data.N.create(); break;
			default: in.skipValue(); result = null; break;
		}
		if (result != null) {
			scope.readData(result, id, in);
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.K_Impl.readK_XmlContent(in);
	}

}
