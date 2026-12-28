package test.subtypes.nobinary.data;

public interface M extends test.subtypes.nobinary.data.K {

	/** Visitor interface for the {@link test.subtypes.nobinary.data.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nobinary.data.N}.*/
		R visit(test.subtypes.nobinary.data.N self, A arg) throws E;

	}

	@Override
	test.subtypes.nobinary.data.M setK(String value);

	@Override
	test.subtypes.nobinary.data.M setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.M result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.nobinary.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.M_Impl.readM_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
