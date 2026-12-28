package test.subtypes.nojson.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.nojson.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.nojson.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.nojson.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.nojson.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.nojson.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.nojson.data.K}.*/
		R visit(test.subtypes.nojson.data.K self, A arg) throws E;

	}

	/** @see #getS() */
	String S__PROP = "s";

	/** Identifier for the property {@link #getS()} in binary format. */
	static final int S__ID = 1;

	/** The type code of this instance. */
	TypeKind kind();

	String getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.nojson.data.S setS(String value);

	@Override
	public test.subtypes.nojson.data.S registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nojson.data.S unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nojson.data.S} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.nojson.data.S result;
		switch (type) {
			case test.subtypes.nojson.data.K.K__TYPE_ID: result = test.subtypes.nojson.data.impl.K_Impl.readK_Content(in); break;
			case test.subtypes.nojson.data.L.L__TYPE_ID: result = test.subtypes.nojson.data.impl.L_Impl.readL_Content(in); break;
			case test.subtypes.nojson.data.N.N__TYPE_ID: result = test.subtypes.nojson.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.S_Impl.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
