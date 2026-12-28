package test.subtypes.sharedgraph.data;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.graph.SharedGraphNode, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.sharedgraph.data.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.sharedgraph.data.R}. */
		R,

		/** Type literal for {@link test.subtypes.sharedgraph.data.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.sharedgraph.data.D}. */
		D,

		/** Type literal for {@link test.subtypes.sharedgraph.data.C2}. */
		C_2,
		;

	}

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.R} instance.
	 */
	static test.subtypes.sharedgraph.data.R create() {
		return new test.subtypes.sharedgraph.data.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.sharedgraph.data.R setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.R readR(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.R) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.R result;
		in.beginArray();
		String type = in.nextString();
		int id = in.nextInt();
		switch (type) {
			case R.R__TYPE: result = test.subtypes.sharedgraph.data.R.create(); break;
			case C1.C_1__TYPE: result = test.subtypes.sharedgraph.data.C1.create(); break;
			case D.D__TYPE: result = test.subtypes.sharedgraph.data.D.create(); break;
			case C2.C_2__TYPE: result = test.subtypes.sharedgraph.data.C2.create(); break;
			default: in.skipValue(); result = null; break;
		}
		if (result != null) {
			scope.readData(result, id, in);
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.R_Impl.readR_XmlContent(in);
	}

}
