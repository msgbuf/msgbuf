package test.openworld.deep.base;

/**
 * Local leaf below the intermediate.
 */
public interface Sparrow extends test.openworld.deep.base.Bird {

	/**
	 * Creates a {@link test.openworld.deep.base.Sparrow} instance.
	 */
	static test.openworld.deep.base.Sparrow create() {
		return new test.openworld.deep.base.impl.Sparrow_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.base.Sparrow} type in JSON format. */
	String SPARROW__TYPE = "Sparrow";

	/** @see #getFlock() */
	String FLOCK__PROP = "flock";

	int getFlock();

	/**
	 * @see #getFlock()
	 */
	test.openworld.deep.base.Sparrow setFlock(int value);

	@Override
	test.openworld.deep.base.Sparrow setWingspan(double value);

	@Override
	test.openworld.deep.base.Sparrow setName(String value);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.base.Sparrow readSparrow(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.base.Sparrow result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Sparrow.SPARROW__TYPE: result = test.openworld.deep.base.Sparrow.readSparrow(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Animal> factory = test.openworld.deep.base.Animal.REGISTRY.get(type);
					test.openworld.deep.base.Animal instance = factory == null ? null : factory.create();
					if (instance instanceof test.openworld.deep.base.Sparrow) {
						result = (test.openworld.deep.base.Sparrow) instance;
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

		test.openworld.deep.base.impl.Sparrow_Impl result = new test.openworld.deep.base.impl.Sparrow_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link Sparrow} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Sparrow readSparrow(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.base.impl.Sparrow_Impl.readSparrow_XmlContent(in);
	}

}
