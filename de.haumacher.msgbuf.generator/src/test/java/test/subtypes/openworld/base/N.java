package test.subtypes.openworld.base;

public interface N extends test.subtypes.openworld.base.M {

	/**
	 * Creates a {@link test.subtypes.openworld.base.N} instance.
	 */
	static test.subtypes.openworld.base.N create() {
		return new test.subtypes.openworld.base.impl.N_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.N} type in JSON format. */
	String N__TYPE = "N";

	/** @see #getN() */
	String N__PROP = "n";

	int getN();

	/**
	 * @see #getN()
	 */
	test.subtypes.openworld.base.N setN(int value);

	@Override
	test.subtypes.openworld.base.N setK(String value);

	@Override
	test.subtypes.openworld.base.N setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.N result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case N.N__TYPE: result = test.subtypes.openworld.base.N.readN(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.REGISTRY.get(type);
					test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.N) {
						result = (test.subtypes.openworld.base.N) instance;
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

		test.subtypes.openworld.base.impl.N_Impl result = new test.subtypes.openworld.base.impl.N_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.N_Impl.readN_XmlContent(in);
	}

}
