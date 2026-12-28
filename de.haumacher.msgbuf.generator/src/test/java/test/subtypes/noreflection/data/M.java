package test.subtypes.noreflection.data;

public interface M extends test.subtypes.noreflection.data.K {

	/** Visitor interface for the {@link test.subtypes.noreflection.data.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.noreflection.data.N}.*/
		R visit(test.subtypes.noreflection.data.N self, A arg) throws E;

	}

	@Override
	test.subtypes.noreflection.data.M setK(String value);

	@Override
	test.subtypes.noreflection.data.M setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.M result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.noreflection.data.N.readN(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.M readM(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.subtypes.noreflection.data.M result;
		switch (type) {
			case test.subtypes.noreflection.data.N.N__TYPE_ID: result = test.subtypes.noreflection.data.impl.N_Impl.readN_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.noreflection.data.impl.M_Impl.readM_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
