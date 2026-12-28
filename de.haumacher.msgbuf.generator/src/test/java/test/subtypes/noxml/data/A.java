package test.subtypes.noxml.data;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.noxml.data.R {

	/** Visitor interface for the {@link test.subtypes.noxml.data.A} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.noxml.data.C1}.*/
		R visit(test.subtypes.noxml.data.C1 self, A arg) throws E;

	}

	/** @see #getB() */
	String B__PROP = "b";

	/** Identifier for the property {@link #getB()} in binary format. */
	static final int B__ID = 2;

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.noxml.data.A setB(String value);

	@Override
	test.subtypes.noxml.data.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.A readA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.A result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case C1.C_1__TYPE: result = test.subtypes.noxml.data.C1.readC1(in); break;
			case D.D__TYPE: result = test.subtypes.noxml.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.A readA(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.noxml.data.A result;
		switch (type) {
			case test.subtypes.noxml.data.C1.C_1__TYPE_ID: result = test.subtypes.noxml.data.impl.C1_Impl.readC1_Content(in); break;
			case test.subtypes.noxml.data.D.D__TYPE_ID: result = test.subtypes.noxml.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
