package test.subtypes.openworld.base;

/**
 * A concrete message without a subtype in its own file.
 */
public interface Lone extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.openworld.base.Lone} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.openworld.base.Lone}. */
		LONE,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Lone>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Lone> factory) {
		REGISTRY.put(typeId, factory);
	}

	/**
	 * Creates a {@link test.subtypes.openworld.base.Lone} instance.
	 */
	static test.subtypes.openworld.base.Lone create() {
		return new test.subtypes.openworld.base.impl.Lone_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.Lone} type in JSON format. */
	String LONE__TYPE = "Lone";

	/** @see #getX() */
	String X__PROP = "x";

	/** The type code of this instance. */
	TypeKind kind();

	int getX();

	/**
	 * @see #getX()
	 */
	test.subtypes.openworld.base.Lone setX(int value);

	@Override
	public test.subtypes.openworld.base.Lone registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.openworld.base.Lone unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.Lone readLone(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.Lone result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Lone.LONE__TYPE: result = test.subtypes.openworld.base.Lone.readLone(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Lone> factory = test.subtypes.openworld.base.Lone.REGISTRY.get(type);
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

		test.subtypes.openworld.base.impl.Lone_Impl result = new test.subtypes.openworld.base.impl.Lone_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Lone>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Lone> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link Lone} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Lone readLone(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.Lone_Impl.readLone_XmlContent(in);
	}

}
