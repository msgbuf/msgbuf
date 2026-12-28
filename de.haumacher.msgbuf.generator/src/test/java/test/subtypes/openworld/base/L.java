package test.subtypes.openworld.base;

public interface L extends test.subtypes.openworld.base.K {

	/**
	 * Creates a {@link test.subtypes.openworld.base.L} instance.
	 */
	static test.subtypes.openworld.base.L create() {
		return new test.subtypes.openworld.base.impl.L_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.L} type in JSON format. */
	String L__TYPE = "L";

	/** @see #getL() */
	String L__PROP = "l";

	String getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.openworld.base.L setL(String value);

	@Override
	test.subtypes.openworld.base.L setK(String value);

	@Override
	test.subtypes.openworld.base.L setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.L readL(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.L result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case L.L__TYPE: result = test.subtypes.openworld.base.L.readL(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.REGISTRY.get(type);
					test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.L) {
						result = (test.subtypes.openworld.base.L) instance;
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

		test.subtypes.openworld.base.impl.L_Impl result = new test.subtypes.openworld.base.impl.L_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.L_Impl.readL_XmlContent(in);
	}

}
