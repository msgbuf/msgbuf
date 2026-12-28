package test.subtypes.noxml.data;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.noxml.data.C1 {

	/** Visitor interface for the {@link test.subtypes.noxml.data.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.noxml.data.D}.*/
		R visit(test.subtypes.noxml.data.D self, A arg) throws E;

	}

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/** Identifier for the property {@link #getInner()} in binary format. */
	static final int INNER__ID = 4;

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.noxml.data.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.noxml.data.B setInner(test.subtypes.noxml.data.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.noxml.data.B setC(int value);

	@Override
	test.subtypes.noxml.data.B setB(String value);

	@Override
	test.subtypes.noxml.data.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.B result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.noxml.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.noxml.data.B result;
		switch (type) {
			case test.subtypes.noxml.data.D.D__TYPE_ID: result = test.subtypes.noxml.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
