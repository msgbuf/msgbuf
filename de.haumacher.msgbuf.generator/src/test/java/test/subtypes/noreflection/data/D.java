package test.subtypes.noreflection.data;

public interface D extends test.subtypes.noreflection.data.B {

	/**
	 * Creates a {@link test.subtypes.noreflection.data.D} instance.
	 */
	static test.subtypes.noreflection.data.D create() {
		return new test.subtypes.noreflection.data.impl.D_Impl();
	}

	/** Identifier for the {@link test.subtypes.noreflection.data.D} type in JSON format. */
	String D__TYPE = "D";

	/** @see #getD() */
	String D__PROP = "d";

	/** Identifier for the {@link test.subtypes.noreflection.data.D} type in binary format. */
	static final int D__TYPE_ID = 3;

	/** Identifier for the property {@link #getD()} in binary format. */
	static final int D__ID = 5;

	int getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.noreflection.data.D setD(int value);

	@Override
	test.subtypes.noreflection.data.D setInner(test.subtypes.noreflection.data.R value);

	@Override
	test.subtypes.noreflection.data.D setC(int value);

	@Override
	test.subtypes.noreflection.data.D setB(String value);

	@Override
	test.subtypes.noreflection.data.D setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.impl.D_Impl result = new test.subtypes.noreflection.data.impl.D_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.D readD(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noreflection.data.D result = test.subtypes.noreflection.data.impl.D_Impl.readD_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.noreflection.data.impl.D_Impl.readD_XmlContent(in);
	}

}
