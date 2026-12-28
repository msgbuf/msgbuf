package test.subtypes.nobinary.data;

/**
 * Maps with values of all types of both hierarchies (there are no maps in XML format).
 */
public interface Maps extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.Maps} instance.
	 */
	static test.subtypes.nobinary.data.Maps create() {
		return new test.subtypes.nobinary.data.impl.Maps_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.Maps} type in JSON format. */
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

	java.util.Map<String, test.subtypes.nobinary.data.R> getRMap();

	/**
	 * @see #getRMap()
	 */
	test.subtypes.nobinary.data.Maps setRMap(java.util.Map<String, test.subtypes.nobinary.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putRMap(String key, test.subtypes.nobinary.data.R value);

	/**
	 * Removes a key from the {@link #getRMap()} map.
	 */
	void removeRMap(String key);

	java.util.Map<String, test.subtypes.nobinary.data.A> getAMap();

	/**
	 * @see #getAMap()
	 */
	test.subtypes.nobinary.data.Maps setAMap(java.util.Map<String, test.subtypes.nobinary.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putAMap(String key, test.subtypes.nobinary.data.A value);

	/**
	 * Removes a key from the {@link #getAMap()} map.
	 */
	void removeAMap(String key);

	java.util.Map<String, test.subtypes.nobinary.data.C1> getC1Map();

	/**
	 * @see #getC1Map()
	 */
	test.subtypes.nobinary.data.Maps setC1Map(java.util.Map<String, test.subtypes.nobinary.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Map()} map.
	 */
	test.subtypes.nobinary.data.Maps putC1Map(String key, test.subtypes.nobinary.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Map()} map.
	 */
	void removeC1Map(String key);

	java.util.Map<String, test.subtypes.nobinary.data.B> getBMap();

	/**
	 * @see #getBMap()
	 */
	test.subtypes.nobinary.data.Maps setBMap(java.util.Map<String, test.subtypes.nobinary.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putBMap(String key, test.subtypes.nobinary.data.B value);

	/**
	 * Removes a key from the {@link #getBMap()} map.
	 */
	void removeBMap(String key);

	java.util.Map<String, test.subtypes.nobinary.data.S> getSMap();

	/**
	 * @see #getSMap()
	 */
	test.subtypes.nobinary.data.Maps setSMap(java.util.Map<String, test.subtypes.nobinary.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putSMap(String key, test.subtypes.nobinary.data.S value);

	/**
	 * Removes a key from the {@link #getSMap()} map.
	 */
	void removeSMap(String key);

	java.util.Map<String, test.subtypes.nobinary.data.K> getKMap();

	/**
	 * @see #getKMap()
	 */
	test.subtypes.nobinary.data.Maps setKMap(java.util.Map<String, test.subtypes.nobinary.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putKMap(String key, test.subtypes.nobinary.data.K value);

	/**
	 * Removes a key from the {@link #getKMap()} map.
	 */
	void removeKMap(String key);

	java.util.Map<String, test.subtypes.nobinary.data.M> getMMap();

	/**
	 * @see #getMMap()
	 */
	test.subtypes.nobinary.data.Maps setMMap(java.util.Map<String, test.subtypes.nobinary.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMMap()} map.
	 */
	test.subtypes.nobinary.data.Maps putMMap(String key, test.subtypes.nobinary.data.M value);

	/**
	 * Removes a key from the {@link #getMMap()} map.
	 */
	void removeMMap(String key);

	java.util.Map<Integer, test.subtypes.nobinary.data.R> getRIndex();

	/**
	 * @see #getRIndex()
	 */
	test.subtypes.nobinary.data.Maps setRIndex(java.util.Map<Integer, test.subtypes.nobinary.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putRIndex(int key, test.subtypes.nobinary.data.R value);

	/**
	 * Removes a key from the {@link #getRIndex()} map.
	 */
	void removeRIndex(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.A> getAIndex();

	/**
	 * @see #getAIndex()
	 */
	test.subtypes.nobinary.data.Maps setAIndex(java.util.Map<Integer, test.subtypes.nobinary.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putAIndex(int key, test.subtypes.nobinary.data.A value);

	/**
	 * Removes a key from the {@link #getAIndex()} map.
	 */
	void removeAIndex(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.C1> getC1Index();

	/**
	 * @see #getC1Index()
	 */
	test.subtypes.nobinary.data.Maps setC1Index(java.util.Map<Integer, test.subtypes.nobinary.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Index()} map.
	 */
	test.subtypes.nobinary.data.Maps putC1Index(int key, test.subtypes.nobinary.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Index()} map.
	 */
	void removeC1Index(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.B> getBIndex();

	/**
	 * @see #getBIndex()
	 */
	test.subtypes.nobinary.data.Maps setBIndex(java.util.Map<Integer, test.subtypes.nobinary.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putBIndex(int key, test.subtypes.nobinary.data.B value);

	/**
	 * Removes a key from the {@link #getBIndex()} map.
	 */
	void removeBIndex(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.S> getSIndex();

	/**
	 * @see #getSIndex()
	 */
	test.subtypes.nobinary.data.Maps setSIndex(java.util.Map<Integer, test.subtypes.nobinary.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putSIndex(int key, test.subtypes.nobinary.data.S value);

	/**
	 * Removes a key from the {@link #getSIndex()} map.
	 */
	void removeSIndex(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.K> getKIndex();

	/**
	 * @see #getKIndex()
	 */
	test.subtypes.nobinary.data.Maps setKIndex(java.util.Map<Integer, test.subtypes.nobinary.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putKIndex(int key, test.subtypes.nobinary.data.K value);

	/**
	 * Removes a key from the {@link #getKIndex()} map.
	 */
	void removeKIndex(int key);

	java.util.Map<Integer, test.subtypes.nobinary.data.M> getMIndex();

	/**
	 * @see #getMIndex()
	 */
	test.subtypes.nobinary.data.Maps setMIndex(java.util.Map<Integer, test.subtypes.nobinary.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMIndex()} map.
	 */
	test.subtypes.nobinary.data.Maps putMIndex(int key, test.subtypes.nobinary.data.M value);

	/**
	 * Removes a key from the {@link #getMIndex()} map.
	 */
	void removeMIndex(int key);

	@Override
	public test.subtypes.nobinary.data.Maps registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nobinary.data.Maps unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.Maps readMaps(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.Maps_Impl result = new test.subtypes.nobinary.data.impl.Maps_Impl();
		result.readContent(in);
		return result;
	}

}
