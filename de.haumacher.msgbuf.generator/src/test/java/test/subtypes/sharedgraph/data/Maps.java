package test.subtypes.sharedgraph.data;

/**
 * Maps with values of all types of both hierarchies (there are no maps in XML format).
 */
public interface Maps extends de.haumacher.msgbuf.graph.SharedGraphNode {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.Maps} instance.
	 */
	static test.subtypes.sharedgraph.data.Maps create() {
		return new test.subtypes.sharedgraph.data.impl.Maps_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.Maps} type in JSON format. */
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

	java.util.Map<String, test.subtypes.sharedgraph.data.R> getRMap();

	/**
	 * @see #getRMap()
	 */
	test.subtypes.sharedgraph.data.Maps setRMap(java.util.Map<String, test.subtypes.sharedgraph.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putRMap(String key, test.subtypes.sharedgraph.data.R value);

	/**
	 * Removes a key from the {@link #getRMap()} map.
	 */
	void removeRMap(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.A> getAMap();

	/**
	 * @see #getAMap()
	 */
	test.subtypes.sharedgraph.data.Maps setAMap(java.util.Map<String, test.subtypes.sharedgraph.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putAMap(String key, test.subtypes.sharedgraph.data.A value);

	/**
	 * Removes a key from the {@link #getAMap()} map.
	 */
	void removeAMap(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.C1> getC1Map();

	/**
	 * @see #getC1Map()
	 */
	test.subtypes.sharedgraph.data.Maps setC1Map(java.util.Map<String, test.subtypes.sharedgraph.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Map()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putC1Map(String key, test.subtypes.sharedgraph.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Map()} map.
	 */
	void removeC1Map(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.B> getBMap();

	/**
	 * @see #getBMap()
	 */
	test.subtypes.sharedgraph.data.Maps setBMap(java.util.Map<String, test.subtypes.sharedgraph.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putBMap(String key, test.subtypes.sharedgraph.data.B value);

	/**
	 * Removes a key from the {@link #getBMap()} map.
	 */
	void removeBMap(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.S> getSMap();

	/**
	 * @see #getSMap()
	 */
	test.subtypes.sharedgraph.data.Maps setSMap(java.util.Map<String, test.subtypes.sharedgraph.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putSMap(String key, test.subtypes.sharedgraph.data.S value);

	/**
	 * Removes a key from the {@link #getSMap()} map.
	 */
	void removeSMap(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.K> getKMap();

	/**
	 * @see #getKMap()
	 */
	test.subtypes.sharedgraph.data.Maps setKMap(java.util.Map<String, test.subtypes.sharedgraph.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putKMap(String key, test.subtypes.sharedgraph.data.K value);

	/**
	 * Removes a key from the {@link #getKMap()} map.
	 */
	void removeKMap(String key);

	java.util.Map<String, test.subtypes.sharedgraph.data.M> getMMap();

	/**
	 * @see #getMMap()
	 */
	test.subtypes.sharedgraph.data.Maps setMMap(java.util.Map<String, test.subtypes.sharedgraph.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMMap()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putMMap(String key, test.subtypes.sharedgraph.data.M value);

	/**
	 * Removes a key from the {@link #getMMap()} map.
	 */
	void removeMMap(String key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.R> getRIndex();

	/**
	 * @see #getRIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setRIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.R> value);

	/**
	 * Adds a key value pair to the {@link #getRIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putRIndex(int key, test.subtypes.sharedgraph.data.R value);

	/**
	 * Removes a key from the {@link #getRIndex()} map.
	 */
	void removeRIndex(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.A> getAIndex();

	/**
	 * @see #getAIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setAIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.A> value);

	/**
	 * Adds a key value pair to the {@link #getAIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putAIndex(int key, test.subtypes.sharedgraph.data.A value);

	/**
	 * Removes a key from the {@link #getAIndex()} map.
	 */
	void removeAIndex(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.C1> getC1Index();

	/**
	 * @see #getC1Index()
	 */
	test.subtypes.sharedgraph.data.Maps setC1Index(java.util.Map<Integer, test.subtypes.sharedgraph.data.C1> value);

	/**
	 * Adds a key value pair to the {@link #getC1Index()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putC1Index(int key, test.subtypes.sharedgraph.data.C1 value);

	/**
	 * Removes a key from the {@link #getC1Index()} map.
	 */
	void removeC1Index(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.B> getBIndex();

	/**
	 * @see #getBIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setBIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.B> value);

	/**
	 * Adds a key value pair to the {@link #getBIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putBIndex(int key, test.subtypes.sharedgraph.data.B value);

	/**
	 * Removes a key from the {@link #getBIndex()} map.
	 */
	void removeBIndex(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.S> getSIndex();

	/**
	 * @see #getSIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setSIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.S> value);

	/**
	 * Adds a key value pair to the {@link #getSIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putSIndex(int key, test.subtypes.sharedgraph.data.S value);

	/**
	 * Removes a key from the {@link #getSIndex()} map.
	 */
	void removeSIndex(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.K> getKIndex();

	/**
	 * @see #getKIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setKIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.K> value);

	/**
	 * Adds a key value pair to the {@link #getKIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putKIndex(int key, test.subtypes.sharedgraph.data.K value);

	/**
	 * Removes a key from the {@link #getKIndex()} map.
	 */
	void removeKIndex(int key);

	java.util.Map<Integer, test.subtypes.sharedgraph.data.M> getMIndex();

	/**
	 * @see #getMIndex()
	 */
	test.subtypes.sharedgraph.data.Maps setMIndex(java.util.Map<Integer, test.subtypes.sharedgraph.data.M> value);

	/**
	 * Adds a key value pair to the {@link #getMIndex()} map.
	 */
	test.subtypes.sharedgraph.data.Maps putMIndex(int key, test.subtypes.sharedgraph.data.M value);

	/**
	 * Removes a key from the {@link #getMIndex()} map.
	 */
	void removeMIndex(int key);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.Maps readMaps(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.Maps) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert MAPS__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.Maps_Impl result = new test.subtypes.sharedgraph.data.impl.Maps_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

}
