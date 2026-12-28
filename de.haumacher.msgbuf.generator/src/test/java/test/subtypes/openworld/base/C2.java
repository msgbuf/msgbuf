package test.subtypes.openworld.base;

public interface C2 extends test.subtypes.openworld.base.R {

	/**
	 * Creates a {@link test.subtypes.openworld.base.C2} instance.
	 */
	static test.subtypes.openworld.base.C2 create() {
		return new test.subtypes.openworld.base.impl.C2_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.C2} type in JSON format. */
	String C_2__TYPE = "C2";

	/** @see #getChildren() */
	String CHILDREN__PROP = "children";

	java.util.List<test.subtypes.openworld.base.R> getChildren();

	/**
	 * @see #getChildren()
	 */
	test.subtypes.openworld.base.C2 setChildren(java.util.List<? extends test.subtypes.openworld.base.R> value);

	/**
	 * Adds a value to the {@link #getChildren()} list.
	 */
	test.subtypes.openworld.base.C2 addChildren(test.subtypes.openworld.base.R value);

	/**
	 * Removes a value from the {@link #getChildren()} list.
	 */
	void removeChildren(test.subtypes.openworld.base.R value);

	@Override
	test.subtypes.openworld.base.C2 setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.C2 result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case C2.C_2__TYPE: result = test.subtypes.openworld.base.C2.readC2(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
					test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
					if (instance instanceof test.subtypes.openworld.base.C2) {
						result = (test.subtypes.openworld.base.C2) instance;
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

		test.subtypes.openworld.base.impl.C2_Impl result = new test.subtypes.openworld.base.impl.C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.C2_Impl.readC2_XmlContent(in);
	}

}
