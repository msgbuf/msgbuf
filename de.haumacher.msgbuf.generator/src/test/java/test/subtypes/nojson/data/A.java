package test.subtypes.nojson.data;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.nojson.data.R {

	/** Visitor interface for the {@link test.subtypes.nojson.data.A} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nojson.data.C1}.*/
		R visit(test.subtypes.nojson.data.C1 self, A arg) throws E;

	}

	/** @see #getB() */
	String B__PROP = "b";

	/** Identifier for the property {@link #getB()} in binary format. */
	static final int B__ID = 2;

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.nojson.data.A setB(String value);

	@Override
	test.subtypes.nojson.data.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.A readA(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nojson.data.A result;
		switch (type) {
			case test.subtypes.nojson.data.C1.C_1__TYPE_ID: result = test.subtypes.nojson.data.impl.C1_Impl.readC1_Content(in); break;
			case test.subtypes.nojson.data.D.D__TYPE_ID: result = test.subtypes.nojson.data.impl.D_Impl.readD_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.A_Impl.readA_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
