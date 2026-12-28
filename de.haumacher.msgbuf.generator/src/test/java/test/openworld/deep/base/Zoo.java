package test.openworld.deep.base;

/**
 * Holder of values of the hierarchy in single, repeated and nested fields.
 */
public interface Zoo extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.openworld.deep.base.Zoo} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.openworld.deep.base.Zoo}. */
		ZOO,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo> factory) {
		REGISTRY.put(typeId, factory);
	}
	/**
	 * A nested message with fields of the hierarchy.
	 */
	public interface Aviary extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

		/** Type codes for the {@link test.openworld.deep.base.Zoo.Aviary} hierarchy. */
		public enum TypeKind {

			/** Type literal for {@link test.openworld.deep.base.Zoo.Aviary}. */
			AVIARY,
			;

		}

		/** Registry for dynamically registered subtypes. */
		static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo.Aviary>> REGISTRY = new java.util.HashMap<>();

		/**
		 * Registers a subtype factory for polymorphic deserialization.
		 */
		static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo.Aviary> factory) {
			REGISTRY.put(typeId, factory);
		}

		/**
		 * Creates a {@link test.openworld.deep.base.Zoo.Aviary} instance.
		 */
		static test.openworld.deep.base.Zoo.Aviary create() {
			return new test.openworld.deep.base.impl.Zoo_Impl.Aviary_Impl();
		}

		/** Identifier for the {@link test.openworld.deep.base.Zoo.Aviary} type in JSON format. */
		String AVIARY__TYPE = "Aviary";

		/** @see #getBoss() */
		String BOSS__PROP = "boss";

		/** @see #getResidents() */
		String RESIDENTS__PROP = "residents";

		/** The type code of this instance. */
		TypeKind kind();

		test.openworld.deep.base.Bird getBoss();

		/**
		 * @see #getBoss()
		 */
		test.openworld.deep.base.Zoo.Aviary setBoss(test.openworld.deep.base.Bird value);

		/**
		 * Checks, whether {@link #getBoss()} has a value.
		 */
		boolean hasBoss();

		java.util.List<test.openworld.deep.base.Bird> getResidents();

		/**
		 * @see #getResidents()
		 */
		test.openworld.deep.base.Zoo.Aviary setResidents(java.util.List<? extends test.openworld.deep.base.Bird> value);

		/**
		 * Adds a value to the {@link #getResidents()} list.
		 */
		test.openworld.deep.base.Zoo.Aviary addResident(test.openworld.deep.base.Bird value);

		/**
		 * Removes a value from the {@link #getResidents()} list.
		 */
		void removeResident(test.openworld.deep.base.Bird value);

		@Override
		public test.openworld.deep.base.Zoo.Aviary registerListener(de.haumacher.msgbuf.observer.Listener l);

		@Override
		public test.openworld.deep.base.Zoo.Aviary unregisterListener(de.haumacher.msgbuf.observer.Listener l);

		/** Reads a new instance from the given reader. */
		static test.openworld.deep.base.Zoo.Aviary readAviary(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
			if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
				// A value of a subtype with its type.
				test.openworld.deep.base.Zoo.Aviary result;
				in.beginArray();
				String type = in.nextString();
				switch (type) {
					case test.openworld.deep.base.Zoo.Aviary.AVIARY__TYPE: result = test.openworld.deep.base.Zoo.Aviary.readAviary(in); break;
					default: {
						de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
						de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo.Aviary> factory = test.openworld.deep.base.Zoo.Aviary.REGISTRY.get(type);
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

			test.openworld.deep.base.impl.Zoo_Impl.Aviary_Impl result = new test.openworld.deep.base.impl.Zoo_Impl.Aviary_Impl();
			result.readContent(in);
			return result;
		}

		/** Registry for dynamically registered subtypes by their XML element names. */
		static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo.Aviary>> XML_REGISTRY = new java.util.HashMap<>();

		/**
		 * Registers a subtype factory for reading elements with the given name in XML format.
		 */
		static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo.Aviary> factory) {
			XML_REGISTRY.put(elementName, factory);
		}

		/** Creates a new {@link Aviary} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static Aviary readAviary(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			in.nextTag();
			return test.openworld.deep.base.impl.Zoo_Impl.Aviary_Impl.readAviary_XmlContent(in);
		}

	}

	/**
	 * Creates a {@link test.openworld.deep.base.Zoo} instance.
	 */
	static test.openworld.deep.base.Zoo create() {
		return new test.openworld.deep.base.impl.Zoo_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.base.Zoo} type in JSON format. */
	String ZOO__TYPE = "Zoo";

	/** @see #getStar() */
	String STAR__PROP = "star";

	/** @see #getAnimals() */
	String ANIMALS__PROP = "animals";

	/** @see #getFavorite() */
	String FAVORITE__PROP = "favorite";

	/** @see #getBirds() */
	String BIRDS__PROP = "birds";

	/** @see #getAviary() */
	String AVIARY__PROP = "aviary";

	/** The type code of this instance. */
	TypeKind kind();

	test.openworld.deep.base.Animal getStar();

	/**
	 * @see #getStar()
	 */
	test.openworld.deep.base.Zoo setStar(test.openworld.deep.base.Animal value);

	/**
	 * Checks, whether {@link #getStar()} has a value.
	 */
	boolean hasStar();

	java.util.List<test.openworld.deep.base.Animal> getAnimals();

	/**
	 * @see #getAnimals()
	 */
	test.openworld.deep.base.Zoo setAnimals(java.util.List<? extends test.openworld.deep.base.Animal> value);

	/**
	 * Adds a value to the {@link #getAnimals()} list.
	 */
	test.openworld.deep.base.Zoo addAnimal(test.openworld.deep.base.Animal value);

	/**
	 * Removes a value from the {@link #getAnimals()} list.
	 */
	void removeAnimal(test.openworld.deep.base.Animal value);

	test.openworld.deep.base.Bird getFavorite();

	/**
	 * @see #getFavorite()
	 */
	test.openworld.deep.base.Zoo setFavorite(test.openworld.deep.base.Bird value);

	/**
	 * Checks, whether {@link #getFavorite()} has a value.
	 */
	boolean hasFavorite();

	java.util.List<test.openworld.deep.base.Bird> getBirds();

	/**
	 * @see #getBirds()
	 */
	test.openworld.deep.base.Zoo setBirds(java.util.List<? extends test.openworld.deep.base.Bird> value);

	/**
	 * Adds a value to the {@link #getBirds()} list.
	 */
	test.openworld.deep.base.Zoo addBird(test.openworld.deep.base.Bird value);

	/**
	 * Removes a value from the {@link #getBirds()} list.
	 */
	void removeBird(test.openworld.deep.base.Bird value);

	test.openworld.deep.base.Zoo.Aviary getAviary();

	/**
	 * @see #getAviary()
	 */
	test.openworld.deep.base.Zoo setAviary(test.openworld.deep.base.Zoo.Aviary value);

	/**
	 * Checks, whether {@link #getAviary()} has a value.
	 */
	boolean hasAviary();

	@Override
	public test.openworld.deep.base.Zoo registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.openworld.deep.base.Zoo unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.base.Zoo readZoo(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.base.Zoo result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Zoo.ZOO__TYPE: result = test.openworld.deep.base.Zoo.readZoo(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo> factory = test.openworld.deep.base.Zoo.REGISTRY.get(type);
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

		test.openworld.deep.base.impl.Zoo_Impl result = new test.openworld.deep.base.impl.Zoo_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.base.Zoo> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link Zoo} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Zoo readZoo(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.base.impl.Zoo_Impl.readZoo_XmlContent(in);
	}

}
