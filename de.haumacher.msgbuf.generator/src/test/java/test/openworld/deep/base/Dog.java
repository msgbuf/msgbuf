package test.openworld.deep.base;

/**
 * Local leaf of a sibling subtree.
 */
public interface Dog extends test.openworld.deep.base.Animal {

	/**
	 * Creates a {@link test.openworld.deep.base.Dog} instance.
	 */
	static test.openworld.deep.base.Dog create() {
		return new test.openworld.deep.base.impl.Dog_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.base.Dog} type in JSON format. */
	String DOG__TYPE = "Dog";

	/** @see #isGood() */
	String GOOD__PROP = "good";

	boolean isGood();

	/**
	 * @see #isGood()
	 */
	test.openworld.deep.base.Dog setGood(boolean value);

	@Override
	test.openworld.deep.base.Dog setName(String value);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.base.Dog readDog(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.base.Dog result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Dog.DOG__TYPE: result = test.openworld.deep.base.Dog.readDog(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Animal> factory = test.openworld.deep.base.Animal.REGISTRY.get(type);
					test.openworld.deep.base.Animal instance = factory == null ? null : factory.create();
					if (instance instanceof test.openworld.deep.base.Dog) {
						result = (test.openworld.deep.base.Dog) instance;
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

		test.openworld.deep.base.impl.Dog_Impl result = new test.openworld.deep.base.impl.Dog_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link Dog} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Dog readDog(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.base.impl.Dog_Impl.readDog_XmlContent(in);
	}

}
