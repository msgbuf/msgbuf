package test.subtypes.sharedgraph.data;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.sharedgraph.data.R {

	/** Visitor interface for the {@link test.subtypes.sharedgraph.data.A} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.sharedgraph.data.C1}.*/
		R visit(test.subtypes.sharedgraph.data.C1 self, A arg) throws E;

	}

	/** @see #getB() */
	String B__PROP = "b";

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.sharedgraph.data.A setB(String value);

	@Override
	test.subtypes.sharedgraph.data.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.A readA(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.A) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.A result;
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

	/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.A_Impl.readA_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
