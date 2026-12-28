package test.subtypes.notypekind.data;

/**
 * Maps with values of all types of both hierarchies (there are no maps in XML format).
 */
public interface Maps extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable {

	/**
	 * Creates a {@link test.subtypes.notypekind.data.Maps} instance.
	 */
	static test.subtypes.notypekind.data.Maps create() {
		return new test.subtypes.notypekind.data.impl.Maps_Impl();
	}

	/** Identifier for the {@link test.subtypes.notypekind.data.Maps} type in JSON format. */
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

	/** Identifier for the property {@link #getRMap()} in binary format. */
	static final int R_MAP__ID = 1;

	/** Identifier for the property {@link #getAMap()} in binary format. */
	static final int A_MAP__ID = 2;

	/** Identifier for the property {@link #getC1Map()} in binary format. */
	static final int C_1_MAP__ID = 3;

	/** Identifier for the property {@link #getBMap()} in binary format. */
	static final int B_MAP__ID = 4;

	/** Identifier for the property {@link #getSMap()} in binary format. */
	static final int S_MAP__ID = 5;

	/** Identifier for the property {@link #getKMap()} in binary format. */
	static final int K_MAP__ID = 6;

	/** Identifier for the property {@link #getMMap()} in binary format. */
	static final int M_MAP__ID = 7;

	/** Identifier for the property {@link #getRIndex()} in binary format. */
	static final int R_INDEX__ID = 8;

	/** Identifier for the property {@link #getAIndex()} in binary format. */
	static final int A_INDEX__ID = 9;

	/** Identifier for the property {@link #getC1Index()} in binary format. */
	static final int C_1_INDEX__ID = 10;

	/** Identifier for the property {@link #getBIndex()} in binary format. */
	static final int B_INDEX__ID = 11;

	/** Identifier for the property {@link #getSIndex()} in binary format. */
	static final int S_INDEX__ID = 12;

	/** Identifier for the property {@link #getKIndex()} in binary format. */
	static final int K_INDEX__ID = 13;

	/** Identifier for the property {@link #getMIndex()} in binary format. */
	static final int M_INDEX__ID = 14;

	java.util.Map<String, test.subtypes.notypekind.data.R> getRMap();

	/**
	 * @see #getRMap()
	 */
	test.subtypes.notypekind.data.Maps setRMap(java.util.Map<String, test.subtypes.notypekind.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putRMap(String key, test.subtypes.notypekind.data.R value);

	/**
	 * Removes a key from the {@link #getRMap()} map.
	 */
	void removeRMap(String key);

	java.util.Map<String, test.subtypes.notypekind.data.A> getAMap();

	/**
	 * @see #getAMap()
	 */
	test.subtypes.notypekind.data.Maps setAMap(java.util.Map<String, test.subtypes.notypekind.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putAMap(String key, test.subtypes.notypekind.data.A value);

	/**
	 * Removes a key from the {@link #getAMap()} map.
	 */
	void removeAMap(String key);

	java.util.Map<String, test.subtypes.notypekind.data.C1> getC1Map();

	/**
	 * @see #getC1Map()
	 */
	test.subtypes.notypekind.data.Maps setC1Map(java.util.Map<String, test.subtypes.notypekind.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Map()} map.
	 */
	test.subtypes.notypekind.data.Maps putC1Map(String key, test.subtypes.notypekind.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Map()} map.
	 */
	void removeC1Map(String key);

	java.util.Map<String, test.subtypes.notypekind.data.B> getBMap();

	/**
	 * @see #getBMap()
	 */
	test.subtypes.notypekind.data.Maps setBMap(java.util.Map<String, test.subtypes.notypekind.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putBMap(String key, test.subtypes.notypekind.data.B value);

	/**
	 * Removes a key from the {@link #getBMap()} map.
	 */
	void removeBMap(String key);

	java.util.Map<String, test.subtypes.notypekind.data.S> getSMap();

	/**
	 * @see #getSMap()
	 */
	test.subtypes.notypekind.data.Maps setSMap(java.util.Map<String, test.subtypes.notypekind.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putSMap(String key, test.subtypes.notypekind.data.S value);

	/**
	 * Removes a key from the {@link #getSMap()} map.
	 */
	void removeSMap(String key);

	java.util.Map<String, test.subtypes.notypekind.data.K> getKMap();

	/**
	 * @see #getKMap()
	 */
	test.subtypes.notypekind.data.Maps setKMap(java.util.Map<String, test.subtypes.notypekind.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putKMap(String key, test.subtypes.notypekind.data.K value);

	/**
	 * Removes a key from the {@link #getKMap()} map.
	 */
	void removeKMap(String key);

	java.util.Map<String, test.subtypes.notypekind.data.M> getMMap();

	/**
	 * @see #getMMap()
	 */
	test.subtypes.notypekind.data.Maps setMMap(java.util.Map<String, test.subtypes.notypekind.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMMap()} map.
	 */
	test.subtypes.notypekind.data.Maps putMMap(String key, test.subtypes.notypekind.data.M value);

	/**
	 * Removes a key from the {@link #getMMap()} map.
	 */
	void removeMMap(String key);

	java.util.Map<Integer, test.subtypes.notypekind.data.R> getRIndex();

	/**
	 * @see #getRIndex()
	 */
	test.subtypes.notypekind.data.Maps setRIndex(java.util.Map<Integer, test.subtypes.notypekind.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putRIndex(int key, test.subtypes.notypekind.data.R value);

	/**
	 * Removes a key from the {@link #getRIndex()} map.
	 */
	void removeRIndex(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.A> getAIndex();

	/**
	 * @see #getAIndex()
	 */
	test.subtypes.notypekind.data.Maps setAIndex(java.util.Map<Integer, test.subtypes.notypekind.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putAIndex(int key, test.subtypes.notypekind.data.A value);

	/**
	 * Removes a key from the {@link #getAIndex()} map.
	 */
	void removeAIndex(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.C1> getC1Index();

	/**
	 * @see #getC1Index()
	 */
	test.subtypes.notypekind.data.Maps setC1Index(java.util.Map<Integer, test.subtypes.notypekind.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Index()} map.
	 */
	test.subtypes.notypekind.data.Maps putC1Index(int key, test.subtypes.notypekind.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Index()} map.
	 */
	void removeC1Index(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.B> getBIndex();

	/**
	 * @see #getBIndex()
	 */
	test.subtypes.notypekind.data.Maps setBIndex(java.util.Map<Integer, test.subtypes.notypekind.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putBIndex(int key, test.subtypes.notypekind.data.B value);

	/**
	 * Removes a key from the {@link #getBIndex()} map.
	 */
	void removeBIndex(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.S> getSIndex();

	/**
	 * @see #getSIndex()
	 */
	test.subtypes.notypekind.data.Maps setSIndex(java.util.Map<Integer, test.subtypes.notypekind.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putSIndex(int key, test.subtypes.notypekind.data.S value);

	/**
	 * Removes a key from the {@link #getSIndex()} map.
	 */
	void removeSIndex(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.K> getKIndex();

	/**
	 * @see #getKIndex()
	 */
	test.subtypes.notypekind.data.Maps setKIndex(java.util.Map<Integer, test.subtypes.notypekind.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putKIndex(int key, test.subtypes.notypekind.data.K value);

	/**
	 * Removes a key from the {@link #getKIndex()} map.
	 */
	void removeKIndex(int key);

	java.util.Map<Integer, test.subtypes.notypekind.data.M> getMIndex();

	/**
	 * @see #getMIndex()
	 */
	test.subtypes.notypekind.data.Maps setMIndex(java.util.Map<Integer, test.subtypes.notypekind.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMIndex()} map.
	 */
	test.subtypes.notypekind.data.Maps putMIndex(int key, test.subtypes.notypekind.data.M value);

	/**
	 * Removes a key from the {@link #getMIndex()} map.
	 */
	void removeMIndex(int key);

	@Override
	public test.subtypes.notypekind.data.Maps registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.notypekind.data.Maps unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.Maps readMaps(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.impl.Maps_Impl result = new test.subtypes.notypekind.data.impl.Maps_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.Maps readMaps(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.notypekind.data.Maps result = test.subtypes.notypekind.data.impl.Maps_Impl.readMaps_Content(in);
		in.endObject();
		return result;
	}

}
