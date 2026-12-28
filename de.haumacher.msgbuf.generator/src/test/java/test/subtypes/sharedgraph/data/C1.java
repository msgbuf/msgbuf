package test.subtypes.sharedgraph.data;

public interface C1 extends test.subtypes.sharedgraph.data.A {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.C1} instance.
	 */
	static test.subtypes.sharedgraph.data.C1 create() {
		return new test.subtypes.sharedgraph.data.impl.C1_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.C1} type in JSON format. */
	String C_1__TYPE = "C1";

	/** @see #getC() */
	String C__PROP = "c";

	int getC();

	/**
	 * @see #getC()
	 */
	test.subtypes.sharedgraph.data.C1 setC(int value);

	@Override
	test.subtypes.sharedgraph.data.C1 setB(String value);

	@Override
	test.subtypes.sharedgraph.data.C1 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.C1 readC1(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.C1) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.C1 result;
		in.beginArray();
		String type = in.nextString();
		int id = in.nextInt();
		switch (type) {
			case C1.C_1__TYPE: result = test.subtypes.sharedgraph.data.C1.create(); break;
			case D.D__TYPE: result = test.subtypes.sharedgraph.data.D.create(); break;
			default: in.skipValue(); result = null; break;
		}
		if (result != null) {
			scope.readData(result, id, in);
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.C1_Impl.readC1_XmlContent(in);
	}

}
