package test.openworld.deep.ext1;

/**
 * Nested leaf of a nested hierarchy of another file.
 */
public interface Forest extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.openworld.deep.ext1.Forest} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.openworld.deep.ext1.Forest}. */
		FOREST,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Forest>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Forest> factory) {
		REGISTRY.put(typeId, factory);
	}
	public interface Oak extends test.openworld.deep.base.Habitat.Tree {

		/** Extended visitor that can handle {@link Oak}. */
		public interface Visitor<R,A,E extends Throwable> extends test.openworld.deep.base.Habitat.Tree.Visitor<R,A,E> {

			/** Visit case for {@link Oak}. */
			R visit(test.openworld.deep.ext1.Forest.Oak self, A arg) throws E;

		}

		/**
		 * Creates a {@link test.openworld.deep.ext1.Forest.Oak} instance.
		 */
		static test.openworld.deep.ext1.Forest.Oak create() {
			return new test.openworld.deep.ext1.impl.Forest_Impl.Oak_Impl();
		}

		/** Identifier for the {@link test.openworld.deep.ext1.Forest.Oak} type in JSON format. */
		String OAK__TYPE = "Oak";

		/** @see #getAge() */
		String AGE__PROP = "age";

		int getAge();

		/**
		 * @see #getAge()
		 */
		test.openworld.deep.ext1.Forest.Oak setAge(int value);

		@Override
		test.openworld.deep.ext1.Forest.Oak setHeight(int value);

		@Override
		test.openworld.deep.ext1.Forest.Oak setSpecies(String value);

		/** Reads a new instance from the given reader. */
		static test.openworld.deep.ext1.Forest.Oak readOak(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
			if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
				// A value of a subtype with its type.
				test.openworld.deep.ext1.Forest.Oak result;
				in.beginArray();
				String type = in.nextString();
				switch (type) {
					case test.openworld.deep.ext1.Forest.Oak.OAK__TYPE: result = test.openworld.deep.ext1.Forest.Oak.readOak(in); break;
					default: {
						de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
						de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Habitat.Plant> factory = test.openworld.deep.base.Habitat.Plant.REGISTRY.get(type);
						test.openworld.deep.base.Habitat.Plant instance = factory == null ? null : factory.create();
						if (instance instanceof test.openworld.deep.ext1.Forest.Oak) {
							result = (test.openworld.deep.ext1.Forest.Oak) instance;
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

			test.openworld.deep.ext1.impl.Forest_Impl.Oak_Impl result = new test.openworld.deep.ext1.impl.Forest_Impl.Oak_Impl();
			result.readContent(in);
			return result;
		}

		/** Creates a new {@link Oak} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static Oak readOak(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			in.nextTag();
			return test.openworld.deep.ext1.impl.Forest_Impl.Oak_Impl.readOak_XmlContent(in);
		}

	}

	/**
	 * Creates a {@link test.openworld.deep.ext1.Forest} instance.
	 */
	static test.openworld.deep.ext1.Forest create() {
		return new test.openworld.deep.ext1.impl.Forest_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.ext1.Forest} type in JSON format. */
	String FOREST__TYPE = "Forest";

	/** The type code of this instance. */
	TypeKind kind();

	@Override
	public test.openworld.deep.ext1.Forest registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.openworld.deep.ext1.Forest unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.ext1.Forest readForest(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.ext1.Forest result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Forest.FOREST__TYPE: result = test.openworld.deep.ext1.Forest.readForest(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Forest> factory = test.openworld.deep.ext1.Forest.REGISTRY.get(type);
					if (factory != null) {
						result = factory.create();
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

		test.openworld.deep.ext1.impl.Forest_Impl result = new test.openworld.deep.ext1.impl.Forest_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Forest>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Forest> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link Forest} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Forest readForest(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.ext1.impl.Forest_Impl.readForest_XmlContent(in);
	}

}
