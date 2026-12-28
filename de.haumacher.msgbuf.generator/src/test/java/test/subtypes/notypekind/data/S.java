package test.subtypes.notypekind.data;

/**
 * Abstract root of a hierarchy.
 */
public interface S extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** @see #getS() */
	String S__PROP = "s";

	/** Identifier for the property {@link #getS()} in binary format. */
	static final int S__ID = 1;

	String getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.notypekind.data.S setS(String value);

	@Override
	public test.subtypes.notypekind.data.S registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.notypekind.data.S unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.S result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case K.K__TYPE: result = test.subtypes.notypekind.data.K.readK(in); break;
			case L.L__TYPE: result = test.subtypes.notypekind.data.L.readL(in); break;
			case N.N__TYPE: result = test.subtypes.notypekind.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.notypekind.data.S} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.notypekind.data.S result;
		switch (type) {
			case test.subtypes.notypekind.data.K.K__TYPE_ID: result = test.subtypes.notypekind.data.impl.K_Impl.readK_Content(in); break;
			case test.subtypes.notypekind.data.L.L__TYPE_ID: result = test.subtypes.notypekind.data.impl.L_Impl.readL_Content(in); break;
			case test.subtypes.notypekind.data.N.N__TYPE_ID: result = test.subtypes.notypekind.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.notypekind.data.impl.S_Impl.readS_XmlContent(in);
	}

}
