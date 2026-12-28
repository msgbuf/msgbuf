package test.openworld.deep.ext1;

/**
 * Leaf of another file below an abstract intermediate of the base file.
 */
public interface Parrot extends test.openworld.deep.base.Bird {

	/** Extended visitor that can handle {@link Parrot}. */
	public interface Visitor<R,A,E extends Throwable> extends test.openworld.deep.base.Bird.Visitor<R,A,E> {

		/** Visit case for {@link Parrot}. */
		R visit(test.openworld.deep.ext1.Parrot self, A arg) throws E;

	}

	/**
	 * Creates a {@link test.openworld.deep.ext1.Parrot} instance.
	 */
	static test.openworld.deep.ext1.Parrot create() {
		return new test.openworld.deep.ext1.impl.Parrot_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.ext1.Parrot} type in JSON format. */
	String PARROT__TYPE = "Parrot";

	/** @see #getWord() */
	String WORD__PROP = "word";

	String getWord();

	/**
	 * @see #getWord()
	 */
	test.openworld.deep.ext1.Parrot setWord(String value);

	@Override
	test.openworld.deep.ext1.Parrot setWingspan(double value);

	@Override
	test.openworld.deep.ext1.Parrot setName(String value);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.ext1.Parrot readParrot(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.ext1.Parrot result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Parrot.PARROT__TYPE: result = test.openworld.deep.ext1.Parrot.readParrot(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Animal> factory = test.openworld.deep.base.Animal.REGISTRY.get(type);
					test.openworld.deep.base.Animal instance = factory == null ? null : factory.create();
					if (instance instanceof test.openworld.deep.ext1.Parrot) {
						result = (test.openworld.deep.ext1.Parrot) instance;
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

		test.openworld.deep.ext1.impl.Parrot_Impl result = new test.openworld.deep.ext1.impl.Parrot_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link Parrot} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Parrot readParrot(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.ext1.impl.Parrot_Impl.readParrot_XmlContent(in);
	}

}
