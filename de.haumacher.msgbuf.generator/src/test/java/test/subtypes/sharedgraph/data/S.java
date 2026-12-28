package test.subtypes.sharedgraph.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.graph.SharedGraphNode, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.sharedgraph.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.sharedgraph.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.sharedgraph.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.sharedgraph.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.sharedgraph.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.sharedgraph.data.K}.*/
		R visit(test.subtypes.sharedgraph.data.K self, A arg) throws E;

	}

	/** @see #getS() */
	String S__PROP = "s";

	/** The type code of this instance. */
	TypeKind kind();

	String getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.sharedgraph.data.S setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.S readS(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.S) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.S result;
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

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.S_Impl.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
