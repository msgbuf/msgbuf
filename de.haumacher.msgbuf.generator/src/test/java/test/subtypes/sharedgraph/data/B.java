package test.subtypes.sharedgraph.data;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.sharedgraph.data.C1 {

	/** Visitor interface for the {@link test.subtypes.sharedgraph.data.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.sharedgraph.data.D}.*/
		R visit(test.subtypes.sharedgraph.data.D self, A arg) throws E;

	}

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.sharedgraph.data.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.sharedgraph.data.B setInner(test.subtypes.sharedgraph.data.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.sharedgraph.data.B setC(int value);

	@Override
	test.subtypes.sharedgraph.data.B setB(String value);

	@Override
	test.subtypes.sharedgraph.data.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.B readB(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.B) scope.resolveOrFail(in.nextInt());
		}
		test.subtypes.sharedgraph.data.B result;
		in.beginArray();
		String type = in.nextString();
		int id = in.nextInt();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.sharedgraph.data.D.create(); break;
			default: in.skipValue(); result = null; break;
		}
		if (result != null) {
			scope.readData(result, id, in);
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.B_Impl.readB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
