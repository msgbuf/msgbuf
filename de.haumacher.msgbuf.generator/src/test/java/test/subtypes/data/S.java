package test.subtypes.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.data.K}.*/
		R visit(test.subtypes.data.K self, A arg) throws E;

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
	test.subtypes.data.S setS(String value);

	@Override
	public test.subtypes.data.S registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.data.S unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.data.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.data.S result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case K.K__TYPE: result = test.subtypes.data.K.readK(in); break;
			case L.L__TYPE: result = test.subtypes.data.L.readL(in); break;
			case N.N__TYPE: result = test.subtypes.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.data.S} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.data.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.data.S result;
		switch (type) {
			case test.subtypes.data.K.K__TYPE_ID: result = test.subtypes.data.impl.K_Impl.readK_Content(in); break;
			case test.subtypes.data.L.L__TYPE_ID: result = test.subtypes.data.impl.L_Impl.readL_Content(in); break;
			case test.subtypes.data.N.N__TYPE_ID: result = test.subtypes.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.data.impl.S_Impl.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
