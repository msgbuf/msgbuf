package test.subtypes.openworld.base;

/**
 * Maps with values of all types of both hierarchies (there are no maps in XML format).
 */
public interface Maps extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable {

	/** Type codes for the {@link test.subtypes.openworld.base.Maps} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.openworld.base.Maps}. */
		MAPS,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Maps>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Maps> factory) {
		REGISTRY.put(typeId, factory);
	}

	/**
	 * Creates a {@link test.subtypes.openworld.base.Maps} instance.
	 */
	static test.subtypes.openworld.base.Maps create() {
		return new test.subtypes.openworld.base.impl.Maps_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.Maps} type in JSON format. */
	String MAPS__TYPE = "Maps";

	/** @see #getRMap() */
	String R_MAP__PROP = "rMap";

	/** @see #getAMap() */
	String A_MAP__PROP = "aMap";

	/** @see #getC1Map() */
	String C_1_MAP__PROP = "c1Map";

	/** @see #getBMap() */
	String B_MAP__PROP = "bMap";

	/** @see #getSMap() */
	String S_MAP__PROP = "sMap";

	/** @see #getKMap() */
	String K_MAP__PROP = "kMap";

	/** @see #getMMap() */
	String M_MAP__PROP = "mMap";

	/** @see #getRIndex() */
	String R_INDEX__PROP = "rIndex";

	/** @see #getAIndex() */
	String A_INDEX__PROP = "aIndex";

	/** @see #getC1Index() */
	String C_1_INDEX__PROP = "c1Index";

	/** @see #getBIndex() */
	String B_INDEX__PROP = "bIndex";

	/** @see #getSIndex() */
	String S_INDEX__PROP = "sIndex";

	/** @see #getKIndex() */
	String K_INDEX__PROP = "kIndex";

	/** @see #getMIndex() */
	String M_INDEX__PROP = "mIndex";

	/** The type code of this instance. */
	TypeKind kind();

	java.util.Map<String, test.subtypes.openworld.base.R> getRMap();

	/**
	 * @see #getRMap()
	 */
	test.subtypes.openworld.base.Maps setRMap(java.util.Map<String, test.subtypes.openworld.base.R> value);

	/**
	 * Adds a key value pair to the {@link #getRMap()} map.
	 */
	test.subtypes.openworld.base.Maps putRMap(String key, test.subtypes.openworld.base.R value);

	/**
	 * Removes a key from the {@link #getRMap()} map.
	 */
	void removeRMap(String key);

	java.util.Map<String, test.subtypes.openworld.base.A> getAMap();

	/**
	 * @see #getAMap()
	 */
	test.subtypes.openworld.base.Maps setAMap(java.util.Map<String, test.subtypes.openworld.base.A> value);

	/**
	 * Adds a key value pair to the {@link #getAMap()} map.
	 */
	test.subtypes.openworld.base.Maps putAMap(String key, test.subtypes.openworld.base.A value);

	/**
	 * Removes a key from the {@link #getAMap()} map.
	 */
	void removeAMap(String key);

	java.util.Map<String, test.subtypes.openworld.base.C1> getC1Map();

	/**
	 * @see #getC1Map()
	 */
	test.subtypes.openworld.base.Maps setC1Map(java.util.Map<String, test.subtypes.openworld.base.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Map()} map.
	 */
	test.subtypes.openworld.base.Maps putC1Map(String key, test.subtypes.openworld.base.C1 value);

	/**
	 * Removes a key from the {@link #getC1Map()} map.
	 */
	void removeC1Map(String key);

	java.util.Map<String, test.subtypes.openworld.base.B> getBMap();

	/**
	 * @see #getBMap()
	 */
	test.subtypes.openworld.base.Maps setBMap(java.util.Map<String, test.subtypes.openworld.base.B> value);

	/**
	 * Adds a key value pair to the {@link #getBMap()} map.
	 */
	test.subtypes.openworld.base.Maps putBMap(String key, test.subtypes.openworld.base.B value);

	/**
	 * Removes a key from the {@link #getBMap()} map.
	 */
	void removeBMap(String key);

	java.util.Map<String, test.subtypes.openworld.base.S> getSMap();

	/**
	 * @see #getSMap()
	 */
	test.subtypes.openworld.base.Maps setSMap(java.util.Map<String, test.subtypes.openworld.base.S> value);

	/**
	 * Adds a key value pair to the {@link #getSMap()} map.
	 */
	test.subtypes.openworld.base.Maps putSMap(String key, test.subtypes.openworld.base.S value);

	/**
	 * Removes a key from the {@link #getSMap()} map.
	 */
	void removeSMap(String key);

	java.util.Map<String, test.subtypes.openworld.base.K> getKMap();

	/**
	 * @see #getKMap()
	 */
	test.subtypes.openworld.base.Maps setKMap(java.util.Map<String, test.subtypes.openworld.base.K> value);

	/**
	 * Adds a key value pair to the {@link #getKMap()} map.
	 */
	test.subtypes.openworld.base.Maps putKMap(String key, test.subtypes.openworld.base.K value);

	/**
	 * Removes a key from the {@link #getKMap()} map.
	 */
	void removeKMap(String key);

	java.util.Map<String, test.subtypes.openworld.base.M> getMMap();

	/**
	 * @see #getMMap()
	 */
	test.subtypes.openworld.base.Maps setMMap(java.util.Map<String, test.subtypes.openworld.base.M> value);

	/**
	 * Adds a key value pair to the {@link #getMMap()} map.
	 */
	test.subtypes.openworld.base.Maps putMMap(String key, test.subtypes.openworld.base.M value);

	/**
	 * Removes a key from the {@link #getMMap()} map.
	 */
	void removeMMap(String key);

	java.util.Map<Integer, test.subtypes.openworld.base.R> getRIndex();

	/**
	 * @see #getRIndex()
	 */
	test.subtypes.openworld.base.Maps setRIndex(java.util.Map<Integer, test.subtypes.openworld.base.R> value);

	/**
	 * Adds a key value pair to the {@link #getRIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putRIndex(int key, test.subtypes.openworld.base.R value);

	/**
	 * Removes a key from the {@link #getRIndex()} map.
	 */
	void removeRIndex(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.A> getAIndex();

	/**
	 * @see #getAIndex()
	 */
	test.subtypes.openworld.base.Maps setAIndex(java.util.Map<Integer, test.subtypes.openworld.base.A> value);

	/**
	 * Adds a key value pair to the {@link #getAIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putAIndex(int key, test.subtypes.openworld.base.A value);

	/**
	 * Removes a key from the {@link #getAIndex()} map.
	 */
	void removeAIndex(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.C1> getC1Index();

	/**
	 * @see #getC1Index()
	 */
	test.subtypes.openworld.base.Maps setC1Index(java.util.Map<Integer, test.subtypes.openworld.base.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Index()} map.
	 */
	test.subtypes.openworld.base.Maps putC1Index(int key, test.subtypes.openworld.base.C1 value);

	/**
	 * Removes a key from the {@link #getC1Index()} map.
	 */
	void removeC1Index(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.B> getBIndex();

	/**
	 * @see #getBIndex()
	 */
	test.subtypes.openworld.base.Maps setBIndex(java.util.Map<Integer, test.subtypes.openworld.base.B> value);

	/**
	 * Adds a key value pair to the {@link #getBIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putBIndex(int key, test.subtypes.openworld.base.B value);

	/**
	 * Removes a key from the {@link #getBIndex()} map.
	 */
	void removeBIndex(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.S> getSIndex();

	/**
	 * @see #getSIndex()
	 */
	test.subtypes.openworld.base.Maps setSIndex(java.util.Map<Integer, test.subtypes.openworld.base.S> value);

	/**
	 * Adds a key value pair to the {@link #getSIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putSIndex(int key, test.subtypes.openworld.base.S value);

	/**
	 * Removes a key from the {@link #getSIndex()} map.
	 */
	void removeSIndex(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.K> getKIndex();

	/**
	 * @see #getKIndex()
	 */
	test.subtypes.openworld.base.Maps setKIndex(java.util.Map<Integer, test.subtypes.openworld.base.K> value);

	/**
	 * Adds a key value pair to the {@link #getKIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putKIndex(int key, test.subtypes.openworld.base.K value);

	/**
	 * Removes a key from the {@link #getKIndex()} map.
	 */
	void removeKIndex(int key);

	java.util.Map<Integer, test.subtypes.openworld.base.M> getMIndex();

	/**
	 * @see #getMIndex()
	 */
	test.subtypes.openworld.base.Maps setMIndex(java.util.Map<Integer, test.subtypes.openworld.base.M> value);

	/**
	 * Adds a key value pair to the {@link #getMIndex()} map.
	 */
	test.subtypes.openworld.base.Maps putMIndex(int key, test.subtypes.openworld.base.M value);

	/**
	 * Removes a key from the {@link #getMIndex()} map.
	 */
	void removeMIndex(int key);

	@Override
	public test.subtypes.openworld.base.Maps registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.openworld.base.Maps unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.Maps readMaps(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.Maps result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Maps.MAPS__TYPE: result = test.subtypes.openworld.base.Maps.readMaps(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Maps> factory = test.subtypes.openworld.base.Maps.REGISTRY.get(type);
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

		test.subtypes.openworld.base.impl.Maps_Impl result = new test.subtypes.openworld.base.impl.Maps_Impl();
		result.readContent(in);
		return result;
	}

}
