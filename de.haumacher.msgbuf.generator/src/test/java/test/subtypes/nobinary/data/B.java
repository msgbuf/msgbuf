package test.subtypes.nobinary.data;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.nobinary.data.C1 {

	/** Visitor interface for the {@link test.subtypes.nobinary.data.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nobinary.data.D}.*/
		R visit(test.subtypes.nobinary.data.D self, A arg) throws E;

	}

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.nobinary.data.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.nobinary.data.B setInner(test.subtypes.nobinary.data.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.nobinary.data.B setC(int value);

	@Override
	test.subtypes.nobinary.data.B setB(String value);

	@Override
	test.subtypes.nobinary.data.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.B result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.nobinary.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.B_Impl.readB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
