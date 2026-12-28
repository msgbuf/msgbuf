package test.subtypes.openworld.base;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.openworld.base.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.openworld.base.R}. */
		R,

		/** Type literal for {@link test.subtypes.openworld.base.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.openworld.base.D}. */
		D,

		/** Type literal for {@link test.subtypes.openworld.base.C2}. */
		C_2,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory) {
		REGISTRY.put(typeId, factory);
	}

	/**
	 * Creates a {@link test.subtypes.openworld.base.R} instance.
	 */
	static test.subtypes.openworld.base.R create() {
		return new test.subtypes.openworld.base.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.openworld.base.R setA(String value);

	@Override
	public test.subtypes.openworld.base.R registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.openworld.base.R unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.R readR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.R result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case R.R__TYPE: result = test.subtypes.openworld.base.R.readR(in); break;
				case C1.C_1__TYPE: result = test.subtypes.openworld.base.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.openworld.base.D.readD(in); break;
				case C2.C_2__TYPE: result = test.subtypes.openworld.base.C2.readC2(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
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

		test.subtypes.openworld.base.impl.R_Impl result = new test.subtypes.openworld.base.impl.R_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.R_Impl.readR_XmlContent(in);
	}

}
