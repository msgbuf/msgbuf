package test.subtypes.nobinary.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.nobinary.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.nobinary.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.nobinary.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.nobinary.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.nobinary.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nobinary.data.K}.*/
		R visit(test.subtypes.nobinary.data.K self, A arg) throws E;

	}

	/** @see #getS() */
	String S__PROP = "s";

	/** The type code of this instance. */
	TypeKind kind();

	String getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.nobinary.data.S setS(String value);

	@Override
	public test.subtypes.nobinary.data.S registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nobinary.data.S unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.S result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case K.K__TYPE: result = test.subtypes.nobinary.data.K.readK(in); break;
			case L.L__TYPE: result = test.subtypes.nobinary.data.L.readL(in); break;
			case N.N__TYPE: result = test.subtypes.nobinary.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.S_Impl.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
