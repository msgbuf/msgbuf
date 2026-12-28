package test.subtypes.sharedgraph.data;

public interface M extends test.subtypes.sharedgraph.data.K {

	/** Visitor interface for the {@link test.subtypes.sharedgraph.data.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.sharedgraph.data.N}.*/
		R visit(test.subtypes.sharedgraph.data.N self, A arg) throws E;

	}

	@Override
	test.subtypes.sharedgraph.data.M setK(String value);

	@Override
	test.subtypes.sharedgraph.data.M setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.M readM(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.M) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.M result;
		in.beginArray();
		String type = in.nextString();
		int id = in.nextInt();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.sharedgraph.data.N.create(); break;
			default: in.skipValue(); result = null; break;
		}
		if (result != null) {
			scope.readData(result, id, in);
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.M_Impl.readM_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
