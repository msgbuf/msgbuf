package test.subtypes.noreflection.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.noreflection.data.S} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.noreflection.data.K}. */
		K,

		/** Type literal for {@link test.subtypes.noreflection.data.L}. */
		L,

		/** Type literal for {@link test.subtypes.noreflection.data.N}. */
		N,
		;

	}

	/** Visitor interface for the {@link test.subtypes.noreflection.data.S} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.noreflection.data.K}.*/
		R visit(test.subtypes.noreflection.data.K self, A arg) throws E;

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
	test.subtypes.noreflection.data.S setS(String value);

	/** The type identifier for this concrete subtype. */
	String jsonType();

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.S result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case K.K__TYPE: result = test.subtypes.noreflection.data.K.readK(in); break;
			case L.L__TYPE: result = test.subtypes.noreflection.data.L.readL(in); break;
			case N.N__TYPE: result = test.subtypes.noreflection.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.noreflection.data.S} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.noreflection.data.S result;
		switch (type) {
			case test.subtypes.noreflection.data.K.K__TYPE_ID: result = test.subtypes.noreflection.data.impl.K_Impl.readK_Content(in); break;
			case test.subtypes.noreflection.data.L.L__TYPE_ID: result = test.subtypes.noreflection.data.impl.L_Impl.readL_Content(in); break;
			case test.subtypes.noreflection.data.N.N__TYPE_ID: result = test.subtypes.noreflection.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.noreflection.data.impl.S_Impl.readS_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
