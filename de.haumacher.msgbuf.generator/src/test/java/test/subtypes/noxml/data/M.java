package test.subtypes.noxml.data;

public interface M extends test.subtypes.noxml.data.K {

	/** Visitor interface for the {@link test.subtypes.noxml.data.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.noxml.data.N}.*/
		R visit(test.subtypes.noxml.data.N self, A arg) throws E;

	}

	@Override
	test.subtypes.noxml.data.M setK(String value);

	@Override
	test.subtypes.noxml.data.M setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noxml.data.M result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.noxml.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.M readM(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.noxml.data.M result;
		switch (type) {
			case test.subtypes.noxml.data.N.N__TYPE_ID: result = test.subtypes.noxml.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
