package test.subtypes.openworld.base;

public interface D extends test.subtypes.openworld.base.B {

	/**
	 * Creates a {@link test.subtypes.openworld.base.D} instance.
	 */
	static test.subtypes.openworld.base.D create() {
		return new test.subtypes.openworld.base.impl.D_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.D} type in JSON format. */
	String D__TYPE = "D";

	/** @see #getD() */
	String D__PROP = "d";

	int getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.openworld.base.D setD(int value);

	@Override
	test.subtypes.openworld.base.D setInner(test.subtypes.openworld.base.R value);

	@Override
	test.subtypes.openworld.base.D setC(int value);

	@Override
	test.subtypes.openworld.base.D setB(String value);

	@Override
	test.subtypes.openworld.base.D setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.D result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case D.D__TYPE: result = test.subtypes.openworld.base.D.readD(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.D) {
						result = (test.subtypes.openworld.base.D) instance;
						result.readContent(in);
					} else {
						in.skipValue();
						result = null;
					}
				} break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.openworld.base.impl.D_Impl result = new test.subtypes.openworld.base.impl.D_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.D_Impl.readD_XmlContent(in);
	}

}
