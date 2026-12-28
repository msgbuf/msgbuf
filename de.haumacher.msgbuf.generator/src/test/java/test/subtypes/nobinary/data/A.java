package test.subtypes.nobinary.data;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.nobinary.data.R {

	/** Visitor interface for the {@link test.subtypes.nobinary.data.A} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nobinary.data.C1}.*/
		R visit(test.subtypes.nobinary.data.C1 self, A arg) throws E;

	}

	/** @see #getB() */
	String B__PROP = "b";

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.nobinary.data.A setB(String value);

	@Override
	test.subtypes.nobinary.data.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.A readA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.A result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case C1.C_1__TYPE: result = test.subtypes.nobinary.data.C1.readC1(in); break;
			case D.D__TYPE: result = test.subtypes.nobinary.data.D.readD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.A_Impl.readA_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
