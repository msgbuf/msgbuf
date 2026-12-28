package test.subtypes.openworld.base;

/**
 * Concrete message with subtypes below an abstract root.
 */
public interface K extends test.subtypes.openworld.base.S {

	/**
	 * Creates a {@link test.subtypes.openworld.base.K} instance.
	 */
	static test.subtypes.openworld.base.K create() {
		return new test.subtypes.openworld.base.impl.K_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.K} type in JSON format. */
	String K__TYPE = "K";

	/** @see #getK() */
	String K__PROP = "k";

	String getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.openworld.base.K setK(String value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	@Override
	test.subtypes.openworld.base.K setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.K readK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.K result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case K.K__TYPE: result = test.subtypes.openworld.base.K.readK(in); break;
				case L.L__TYPE: result = test.subtypes.openworld.base.L.readL(in); break;
				case N.N__TYPE: result = test.subtypes.openworld.base.N.readN(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.REGISTRY.get(type);
					test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.K) {
						result = (test.subtypes.openworld.base.K) instance;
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

		test.subtypes.openworld.base.impl.K_Impl result = new test.subtypes.openworld.base.impl.K_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.K_Impl.readK_XmlContent(in);
	}

}
