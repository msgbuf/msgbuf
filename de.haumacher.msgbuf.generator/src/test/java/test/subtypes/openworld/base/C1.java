package test.subtypes.openworld.base;

public interface C1 extends test.subtypes.openworld.base.A {

	/**
	 * Creates a {@link test.subtypes.openworld.base.C1} instance.
	 */
	static test.subtypes.openworld.base.C1 create() {
		return new test.subtypes.openworld.base.impl.C1_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.C1} type in JSON format. */
	String C_1__TYPE = "C1";

	/** @see #getC() */
	String C__PROP = "c";

	int getC();

	/**
	 * @see #getC()
	 */
	test.subtypes.openworld.base.C1 setC(int value);

	@Override
	test.subtypes.openworld.base.C1 setB(String value);

	@Override
	test.subtypes.openworld.base.C1 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.C1 readC1(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.C1 result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case C1.C_1__TYPE: result = test.subtypes.openworld.base.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.openworld.base.D.readD(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.C1) {
						result = (test.subtypes.openworld.base.C1) instance;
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

		test.subtypes.openworld.base.impl.C1_Impl result = new test.subtypes.openworld.base.impl.C1_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.C1_Impl.readC1_XmlContent(in);
	}

}
