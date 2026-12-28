package test.subtypes.nojson.data;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.nojson.data.C1 {

	/** Visitor interface for the {@link test.subtypes.nojson.data.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nojson.data.D}.*/
		R visit(test.subtypes.nojson.data.D self, A arg) throws E;

	}

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/** Identifier for the property {@link #getInner()} in binary format. */
	static final int INNER__ID = 4;

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.nojson.data.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.nojson.data.B setInner(test.subtypes.nojson.data.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.nojson.data.B setC(int value);

	@Override
	test.subtypes.nojson.data.B setB(String value);

	@Override
	test.subtypes.nojson.data.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nojson.data.B result;
		switch (type) {
			case test.subtypes.nojson.data.D.D__TYPE_ID: result = test.subtypes.nojson.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.B_Impl.readB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
