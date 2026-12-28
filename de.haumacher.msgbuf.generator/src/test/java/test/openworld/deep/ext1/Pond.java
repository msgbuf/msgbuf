package test.openworld.deep.ext1;

/**
 * Holder of values of the intermediate of this file.
 */
public interface Pond extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.openworld.deep.ext1.Pond} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.openworld.deep.ext1.Pond}. */
		POND,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Pond>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Pond> factory) {
		REGISTRY.put(typeId, factory);
	}

	/**
	 * Creates a {@link test.openworld.deep.ext1.Pond} instance.
	 */
	static test.openworld.deep.ext1.Pond create() {
		return new test.openworld.deep.ext1.impl.Pond_Impl();
	}

	/** Identifier for the {@link test.openworld.deep.ext1.Pond} type in JSON format. */
	String POND__TYPE = "Pond";

	/** @see #getKing() */
	String KING__PROP = "king";

	/** @see #getSchool() */
	String SCHOOL__PROP = "school";

	/** The type code of this instance. */
	TypeKind kind();

	test.openworld.deep.ext1.Fish getKing();

	/**
	 * @see #getKing()
	 */
	test.openworld.deep.ext1.Pond setKing(test.openworld.deep.ext1.Fish value);

	/**
	 * Checks, whether {@link #getKing()} has a value.
	 */
	boolean hasKing();

	java.util.List<test.openworld.deep.ext1.Fish> getSchool();

	/**
	 * @see #getSchool()
	 */
	test.openworld.deep.ext1.Pond setSchool(java.util.List<? extends test.openworld.deep.ext1.Fish> value);

	/**
	 * Adds a value to the {@link #getSchool()} list.
	 */
	test.openworld.deep.ext1.Pond addSchool(test.openworld.deep.ext1.Fish value);

	/**
	 * Removes a value from the {@link #getSchool()} list.
	 */
	void removeSchool(test.openworld.deep.ext1.Fish value);

	@Override
	public test.openworld.deep.ext1.Pond registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.openworld.deep.ext1.Pond unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.openworld.deep.ext1.Pond readPond(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.deep.ext1.Pond result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Pond.POND__TYPE: result = test.openworld.deep.ext1.Pond.readPond(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Pond> factory = test.openworld.deep.ext1.Pond.REGISTRY.get(type);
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

		test.openworld.deep.ext1.impl.Pond_Impl result = new test.openworld.deep.ext1.impl.Pond_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Pond>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.openworld.deep.ext1.Pond> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link Pond} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Pond readPond(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.deep.ext1.impl.Pond_Impl.readPond_XmlContent(in);
	}

}
