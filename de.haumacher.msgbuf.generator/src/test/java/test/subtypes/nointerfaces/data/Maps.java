package test.subtypes.nointerfaces.data;

/**
 * Maps with values of all types of both hierarchies (there are no maps in XML format).
 */
public class Maps extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.Maps} instance.
	 */
	public static test.subtypes.nointerfaces.data.Maps create() {
		return new test.subtypes.nointerfaces.data.Maps();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.Maps} type in JSON format. */
	public static final String MAPS__TYPE = "Maps";

	/** @see #getRMap() */
	public static final String R_MAP__PROP = "rMap";

	/** @see #getAMap() */
	public static final String A_MAP__PROP = "aMap";

	/** @see #getC1Map() */
	public static final String C_1_MAP__PROP = "c1Map";

	/** @see #getBMap() */
	public static final String B_MAP__PROP = "bMap";

	/** @see #getSMap() */
	public static final String S_MAP__PROP = "sMap";

	/** @see #getKMap() */
	public static final String K_MAP__PROP = "kMap";

	/** @see #getMMap() */
	public static final String M_MAP__PROP = "mMap";

	/** @see #getRIndex() */
	public static final String R_INDEX__PROP = "rIndex";

	/** @see #getAIndex() */
	public static final String A_INDEX__PROP = "aIndex";

	/** @see #getC1Index() */
	public static final String C_1_INDEX__PROP = "c1Index";

	/** @see #getBIndex() */
	public static final String B_INDEX__PROP = "bIndex";

	/** @see #getSIndex() */
	public static final String S_INDEX__PROP = "sIndex";

	/** @see #getKIndex() */
	public static final String K_INDEX__PROP = "kIndex";

	/** @see #getMIndex() */
	public static final String M_INDEX__PROP = "mIndex";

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

	private final java.util.Map<String, test.subtypes.nointerfaces.data.R> _rMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.R>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.R element) {
			_listener.beforeAdd(Maps.this, R_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.R element) {
			_listener.afterRemove(Maps.this, R_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, R_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.A> _aMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.A>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.A element) {
			_listener.beforeAdd(Maps.this, A_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.A element) {
			_listener.afterRemove(Maps.this, A_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, A_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.C1> _c1Map = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.C1>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.beforeAdd(Maps.this, C_1_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.afterRemove(Maps.this, C_1_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, C_1_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.B> _bMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.B>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.B element) {
			_listener.beforeAdd(Maps.this, B_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.B element) {
			_listener.afterRemove(Maps.this, B_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, B_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.S> _sMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.S>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.S element) {
			_listener.beforeAdd(Maps.this, S_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.S element) {
			_listener.afterRemove(Maps.this, S_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, S_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.K> _kMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.K>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.K element) {
			_listener.beforeAdd(Maps.this, K_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.K element) {
			_listener.afterRemove(Maps.this, K_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, K_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.nointerfaces.data.M> _mMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.nointerfaces.data.M>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.nointerfaces.data.M element) {
			_listener.beforeAdd(Maps.this, M_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.nointerfaces.data.M element) {
			_listener.afterRemove(Maps.this, M_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, M_MAP__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.R> _rIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.R>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.R element) {
			_listener.beforeAdd(Maps.this, R_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.R element) {
			_listener.afterRemove(Maps.this, R_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, R_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.A> _aIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.A>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.A element) {
			_listener.beforeAdd(Maps.this, A_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.A element) {
			_listener.afterRemove(Maps.this, A_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, A_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.C1> _c1Index = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.C1>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.beforeAdd(Maps.this, C_1_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.afterRemove(Maps.this, C_1_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, C_1_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.B> _bIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.B>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.B element) {
			_listener.beforeAdd(Maps.this, B_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.B element) {
			_listener.afterRemove(Maps.this, B_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, B_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.S> _sIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.S>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.S element) {
			_listener.beforeAdd(Maps.this, S_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.S element) {
			_listener.afterRemove(Maps.this, S_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, S_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.K> _kIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.K>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.K element) {
			_listener.beforeAdd(Maps.this, K_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.K element) {
			_listener.afterRemove(Maps.this, K_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, K_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.nointerfaces.data.M> _mIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.nointerfaces.data.M>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.nointerfaces.data.M element) {
			_listener.beforeAdd(Maps.this, M_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.nointerfaces.data.M element) {
			_listener.afterRemove(Maps.this, M_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps.this, M_INDEX__PROP);
		}
	};

	/**
	 * Creates a {@link Maps} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.Maps#create()
	 */
	protected Maps() {
		super();
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.R> getRMap() {
		return _rMap;
	}

	/**
	 * @see #getRMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setRMap(java.util.Map<String, test.subtypes.nointerfaces.data.R> value) {
		internalSetRMap(value);
		return this;
	}

	/** Internal setter for {@link #getRMap()} without chain call utility. */
	protected final void internalSetRMap(java.util.Map<String, test.subtypes.nointerfaces.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rMap' cannot be null.");
		_rMap.clear();
		_rMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getRMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putRMap(String key, test.subtypes.nointerfaces.data.R value) {
		internalPutRMap(key, value);
		return this;
	}

	/** Implementation of {@link #putRMap(String, test.subtypes.nointerfaces.data.R)} without chain call utility. */
	protected final void  internalPutRMap(String key, test.subtypes.nointerfaces.data.R value) {
		if (_rMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'rMap' already contains a value for key '" + key + "'.");
		}
		_rMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getRMap()} map.
	 */
	public final void removeRMap(String key) {
		_rMap.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.A> getAMap() {
		return _aMap;
	}

	/**
	 * @see #getAMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setAMap(java.util.Map<String, test.subtypes.nointerfaces.data.A> value) {
		internalSetAMap(value);
		return this;
	}

	/** Internal setter for {@link #getAMap()} without chain call utility. */
	protected final void internalSetAMap(java.util.Map<String, test.subtypes.nointerfaces.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aMap' cannot be null.");
		_aMap.clear();
		_aMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getAMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putAMap(String key, test.subtypes.nointerfaces.data.A value) {
		internalPutAMap(key, value);
		return this;
	}

	/** Implementation of {@link #putAMap(String, test.subtypes.nointerfaces.data.A)} without chain call utility. */
	protected final void  internalPutAMap(String key, test.subtypes.nointerfaces.data.A value) {
		if (_aMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'aMap' already contains a value for key '" + key + "'.");
		}
		_aMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getAMap()} map.
	 */
	public final void removeAMap(String key) {
		_aMap.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.C1> getC1Map() {
		return _c1Map;
	}

	/**
	 * @see #getC1Map()
	 */
	public test.subtypes.nointerfaces.data.Maps setC1Map(java.util.Map<String, test.subtypes.nointerfaces.data.C1> value) {
		internalSetC1Map(value);
		return this;
	}

	/** Internal setter for {@link #getC1Map()} without chain call utility. */
	protected final void internalSetC1Map(java.util.Map<String, test.subtypes.nointerfaces.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1Map' cannot be null.");
		_c1Map.clear();
		_c1Map.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getC1Map()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putC1Map(String key, test.subtypes.nointerfaces.data.C1 value) {
		internalPutC1Map(key, value);
		return this;
	}

	/** Implementation of {@link #putC1Map(String, test.subtypes.nointerfaces.data.C1)} without chain call utility. */
	protected final void  internalPutC1Map(String key, test.subtypes.nointerfaces.data.C1 value) {
		if (_c1Map.containsKey(key)) {
			throw new IllegalArgumentException("Property 'c1Map' already contains a value for key '" + key + "'.");
		}
		_c1Map.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getC1Map()} map.
	 */
	public final void removeC1Map(String key) {
		_c1Map.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.B> getBMap() {
		return _bMap;
	}

	/**
	 * @see #getBMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setBMap(java.util.Map<String, test.subtypes.nointerfaces.data.B> value) {
		internalSetBMap(value);
		return this;
	}

	/** Internal setter for {@link #getBMap()} without chain call utility. */
	protected final void internalSetBMap(java.util.Map<String, test.subtypes.nointerfaces.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bMap' cannot be null.");
		_bMap.clear();
		_bMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getBMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putBMap(String key, test.subtypes.nointerfaces.data.B value) {
		internalPutBMap(key, value);
		return this;
	}

	/** Implementation of {@link #putBMap(String, test.subtypes.nointerfaces.data.B)} without chain call utility. */
	protected final void  internalPutBMap(String key, test.subtypes.nointerfaces.data.B value) {
		if (_bMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'bMap' already contains a value for key '" + key + "'.");
		}
		_bMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getBMap()} map.
	 */
	public final void removeBMap(String key) {
		_bMap.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.S> getSMap() {
		return _sMap;
	}

	/**
	 * @see #getSMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setSMap(java.util.Map<String, test.subtypes.nointerfaces.data.S> value) {
		internalSetSMap(value);
		return this;
	}

	/** Internal setter for {@link #getSMap()} without chain call utility. */
	protected final void internalSetSMap(java.util.Map<String, test.subtypes.nointerfaces.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sMap' cannot be null.");
		_sMap.clear();
		_sMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getSMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putSMap(String key, test.subtypes.nointerfaces.data.S value) {
		internalPutSMap(key, value);
		return this;
	}

	/** Implementation of {@link #putSMap(String, test.subtypes.nointerfaces.data.S)} without chain call utility. */
	protected final void  internalPutSMap(String key, test.subtypes.nointerfaces.data.S value) {
		if (_sMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'sMap' already contains a value for key '" + key + "'.");
		}
		_sMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getSMap()} map.
	 */
	public final void removeSMap(String key) {
		_sMap.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.K> getKMap() {
		return _kMap;
	}

	/**
	 * @see #getKMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setKMap(java.util.Map<String, test.subtypes.nointerfaces.data.K> value) {
		internalSetKMap(value);
		return this;
	}

	/** Internal setter for {@link #getKMap()} without chain call utility. */
	protected final void internalSetKMap(java.util.Map<String, test.subtypes.nointerfaces.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kMap' cannot be null.");
		_kMap.clear();
		_kMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getKMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putKMap(String key, test.subtypes.nointerfaces.data.K value) {
		internalPutKMap(key, value);
		return this;
	}

	/** Implementation of {@link #putKMap(String, test.subtypes.nointerfaces.data.K)} without chain call utility. */
	protected final void  internalPutKMap(String key, test.subtypes.nointerfaces.data.K value) {
		if (_kMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'kMap' already contains a value for key '" + key + "'.");
		}
		_kMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getKMap()} map.
	 */
	public final void removeKMap(String key) {
		_kMap.remove(key);
	}

	public final java.util.Map<String, test.subtypes.nointerfaces.data.M> getMMap() {
		return _mMap;
	}

	/**
	 * @see #getMMap()
	 */
	public test.subtypes.nointerfaces.data.Maps setMMap(java.util.Map<String, test.subtypes.nointerfaces.data.M> value) {
		internalSetMMap(value);
		return this;
	}

	/** Internal setter for {@link #getMMap()} without chain call utility. */
	protected final void internalSetMMap(java.util.Map<String, test.subtypes.nointerfaces.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mMap' cannot be null.");
		_mMap.clear();
		_mMap.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getMMap()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putMMap(String key, test.subtypes.nointerfaces.data.M value) {
		internalPutMMap(key, value);
		return this;
	}

	/** Implementation of {@link #putMMap(String, test.subtypes.nointerfaces.data.M)} without chain call utility. */
	protected final void  internalPutMMap(String key, test.subtypes.nointerfaces.data.M value) {
		if (_mMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'mMap' already contains a value for key '" + key + "'.");
		}
		_mMap.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getMMap()} map.
	 */
	public final void removeMMap(String key) {
		_mMap.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.R> getRIndex() {
		return _rIndex;
	}

	/**
	 * @see #getRIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setRIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.R> value) {
		internalSetRIndex(value);
		return this;
	}

	/** Internal setter for {@link #getRIndex()} without chain call utility. */
	protected final void internalSetRIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rIndex' cannot be null.");
		_rIndex.clear();
		_rIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getRIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putRIndex(int key, test.subtypes.nointerfaces.data.R value) {
		internalPutRIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putRIndex(int, test.subtypes.nointerfaces.data.R)} without chain call utility. */
	protected final void  internalPutRIndex(int key, test.subtypes.nointerfaces.data.R value) {
		if (_rIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'rIndex' already contains a value for key '" + key + "'.");
		}
		_rIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getRIndex()} map.
	 */
	public final void removeRIndex(int key) {
		_rIndex.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.A> getAIndex() {
		return _aIndex;
	}

	/**
	 * @see #getAIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setAIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.A> value) {
		internalSetAIndex(value);
		return this;
	}

	/** Internal setter for {@link #getAIndex()} without chain call utility. */
	protected final void internalSetAIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aIndex' cannot be null.");
		_aIndex.clear();
		_aIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getAIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putAIndex(int key, test.subtypes.nointerfaces.data.A value) {
		internalPutAIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putAIndex(int, test.subtypes.nointerfaces.data.A)} without chain call utility. */
	protected final void  internalPutAIndex(int key, test.subtypes.nointerfaces.data.A value) {
		if (_aIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'aIndex' already contains a value for key '" + key + "'.");
		}
		_aIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getAIndex()} map.
	 */
	public final void removeAIndex(int key) {
		_aIndex.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.C1> getC1Index() {
		return _c1Index;
	}

	/**
	 * @see #getC1Index()
	 */
	public test.subtypes.nointerfaces.data.Maps setC1Index(java.util.Map<Integer, test.subtypes.nointerfaces.data.C1> value) {
		internalSetC1Index(value);
		return this;
	}

	/** Internal setter for {@link #getC1Index()} without chain call utility. */
	protected final void internalSetC1Index(java.util.Map<Integer, test.subtypes.nointerfaces.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1Index' cannot be null.");
		_c1Index.clear();
		_c1Index.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getC1Index()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putC1Index(int key, test.subtypes.nointerfaces.data.C1 value) {
		internalPutC1Index(key, value);
		return this;
	}

	/** Implementation of {@link #putC1Index(int, test.subtypes.nointerfaces.data.C1)} without chain call utility. */
	protected final void  internalPutC1Index(int key, test.subtypes.nointerfaces.data.C1 value) {
		if (_c1Index.containsKey(key)) {
			throw new IllegalArgumentException("Property 'c1Index' already contains a value for key '" + key + "'.");
		}
		_c1Index.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getC1Index()} map.
	 */
	public final void removeC1Index(int key) {
		_c1Index.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.B> getBIndex() {
		return _bIndex;
	}

	/**
	 * @see #getBIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setBIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.B> value) {
		internalSetBIndex(value);
		return this;
	}

	/** Internal setter for {@link #getBIndex()} without chain call utility. */
	protected final void internalSetBIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bIndex' cannot be null.");
		_bIndex.clear();
		_bIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getBIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putBIndex(int key, test.subtypes.nointerfaces.data.B value) {
		internalPutBIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putBIndex(int, test.subtypes.nointerfaces.data.B)} without chain call utility. */
	protected final void  internalPutBIndex(int key, test.subtypes.nointerfaces.data.B value) {
		if (_bIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'bIndex' already contains a value for key '" + key + "'.");
		}
		_bIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getBIndex()} map.
	 */
	public final void removeBIndex(int key) {
		_bIndex.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.S> getSIndex() {
		return _sIndex;
	}

	/**
	 * @see #getSIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setSIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.S> value) {
		internalSetSIndex(value);
		return this;
	}

	/** Internal setter for {@link #getSIndex()} without chain call utility. */
	protected final void internalSetSIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sIndex' cannot be null.");
		_sIndex.clear();
		_sIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getSIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putSIndex(int key, test.subtypes.nointerfaces.data.S value) {
		internalPutSIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putSIndex(int, test.subtypes.nointerfaces.data.S)} without chain call utility. */
	protected final void  internalPutSIndex(int key, test.subtypes.nointerfaces.data.S value) {
		if (_sIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'sIndex' already contains a value for key '" + key + "'.");
		}
		_sIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getSIndex()} map.
	 */
	public final void removeSIndex(int key) {
		_sIndex.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.K> getKIndex() {
		return _kIndex;
	}

	/**
	 * @see #getKIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setKIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.K> value) {
		internalSetKIndex(value);
		return this;
	}

	/** Internal setter for {@link #getKIndex()} without chain call utility. */
	protected final void internalSetKIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kIndex' cannot be null.");
		_kIndex.clear();
		_kIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getKIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putKIndex(int key, test.subtypes.nointerfaces.data.K value) {
		internalPutKIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putKIndex(int, test.subtypes.nointerfaces.data.K)} without chain call utility. */
	protected final void  internalPutKIndex(int key, test.subtypes.nointerfaces.data.K value) {
		if (_kIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'kIndex' already contains a value for key '" + key + "'.");
		}
		_kIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getKIndex()} map.
	 */
	public final void removeKIndex(int key) {
		_kIndex.remove(key);
	}

	public final java.util.Map<Integer, test.subtypes.nointerfaces.data.M> getMIndex() {
		return _mIndex;
	}

	/**
	 * @see #getMIndex()
	 */
	public test.subtypes.nointerfaces.data.Maps setMIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.M> value) {
		internalSetMIndex(value);
		return this;
	}

	/** Internal setter for {@link #getMIndex()} without chain call utility. */
	protected final void internalSetMIndex(java.util.Map<Integer, test.subtypes.nointerfaces.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mIndex' cannot be null.");
		_mIndex.clear();
		_mIndex.putAll(value);
	}

	/**
	 * Adds a key value pair to the {@link #getMIndex()} map.
	 */
	public test.subtypes.nointerfaces.data.Maps putMIndex(int key, test.subtypes.nointerfaces.data.M value) {
		internalPutMIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putMIndex(int, test.subtypes.nointerfaces.data.M)} without chain call utility. */
	protected final void  internalPutMIndex(int key, test.subtypes.nointerfaces.data.M value) {
		if (_mIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'mIndex' already contains a value for key '" + key + "'.");
		}
		_mIndex.put(key, value);
	}

	/**
	 * Removes a key from the {@link #getMIndex()} map.
	 */
	public final void removeMIndex(int key) {
		_mIndex.remove(key);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.nointerfaces.data.Maps registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.nointerfaces.data.Maps unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return MAPS__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			R_MAP__PROP, 
			A_MAP__PROP, 
			C_1_MAP__PROP, 
			B_MAP__PROP, 
			S_MAP__PROP, 
			K_MAP__PROP, 
			M_MAP__PROP, 
			R_INDEX__PROP, 
			A_INDEX__PROP, 
			C_1_INDEX__PROP, 
			B_INDEX__PROP, 
			S_INDEX__PROP, 
			K_INDEX__PROP, 
			M_INDEX__PROP);
		PROPERTIES = java.util.Collections.unmodifiableList(local);
	}

	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(java.util.Arrays.asList(
				));
		TRANSIENT_PROPERTIES = java.util.Collections.unmodifiableSet(tmp);
	}

	@Override
	public java.util.List<String> properties() {
		return PROPERTIES;
	}

	@Override
	public java.util.Set<String> transientProperties() {
		return TRANSIENT_PROPERTIES;
	}

	@Override
	public Object get(String field) {
		switch (field) {
			case R_MAP__PROP: return getRMap();
			case A_MAP__PROP: return getAMap();
			case C_1_MAP__PROP: return getC1Map();
			case B_MAP__PROP: return getBMap();
			case S_MAP__PROP: return getSMap();
			case K_MAP__PROP: return getKMap();
			case M_MAP__PROP: return getMMap();
			case R_INDEX__PROP: return getRIndex();
			case A_INDEX__PROP: return getAIndex();
			case C_1_INDEX__PROP: return getC1Index();
			case B_INDEX__PROP: return getBIndex();
			case S_INDEX__PROP: return getSIndex();
			case K_INDEX__PROP: return getKIndex();
			case M_INDEX__PROP: return getMIndex();
			default: return null;
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R_MAP__PROP: internalSetRMap((java.util.Map<String, test.subtypes.nointerfaces.data.R>) value); break;
			case A_MAP__PROP: internalSetAMap((java.util.Map<String, test.subtypes.nointerfaces.data.A>) value); break;
			case C_1_MAP__PROP: internalSetC1Map((java.util.Map<String, test.subtypes.nointerfaces.data.C1>) value); break;
			case B_MAP__PROP: internalSetBMap((java.util.Map<String, test.subtypes.nointerfaces.data.B>) value); break;
			case S_MAP__PROP: internalSetSMap((java.util.Map<String, test.subtypes.nointerfaces.data.S>) value); break;
			case K_MAP__PROP: internalSetKMap((java.util.Map<String, test.subtypes.nointerfaces.data.K>) value); break;
			case M_MAP__PROP: internalSetMMap((java.util.Map<String, test.subtypes.nointerfaces.data.M>) value); break;
			case R_INDEX__PROP: internalSetRIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.R>) value); break;
			case A_INDEX__PROP: internalSetAIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.A>) value); break;
			case C_1_INDEX__PROP: internalSetC1Index((java.util.Map<Integer, test.subtypes.nointerfaces.data.C1>) value); break;
			case B_INDEX__PROP: internalSetBIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.B>) value); break;
			case S_INDEX__PROP: internalSetSIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.S>) value); break;
			case K_INDEX__PROP: internalSetKIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.K>) value); break;
			case M_INDEX__PROP: internalSetMIndex((java.util.Map<Integer, test.subtypes.nointerfaces.data.M>) value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.Maps readMaps(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.Maps result = new test.subtypes.nointerfaces.data.Maps();
		result.readContent(in);
		return result;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(R_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.R> entry : getRMap().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeTo(out);
			} else {
				out.beginArray();
				out.value(entry.getValue().jsonType());
				entry.getValue().writeContent(out);
				out.endArray();
			}
		}
		out.endObject();
		out.name(A_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.A> entry : getAMap().entrySet()) {
			out.name(entry.getKey());
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
		}
		out.endObject();
		out.name(C_1_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.C1> entry : getC1Map().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.nointerfaces.data.C1.C_1__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				out.beginArray();
				out.value(entry.getValue().jsonType());
				entry.getValue().writeContent(out);
				out.endArray();
			}
		}
		out.endObject();
		out.name(B_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.B> entry : getBMap().entrySet()) {
			out.name(entry.getKey());
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
		}
		out.endObject();
		out.name(S_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.S> entry : getSMap().entrySet()) {
			out.name(entry.getKey());
			entry.getValue().writeTo(out);
		}
		out.endObject();
		out.name(K_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.K> entry : getKMap().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.nointerfaces.data.K.K__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				entry.getValue().writeTo(out);
			}
		}
		out.endObject();
		out.name(M_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.M> entry : getMMap().entrySet()) {
			out.name(entry.getKey());
			entry.getValue().writeTo(out);
		}
		out.endObject();
		out.name(R_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.R> entry : getRIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeTo(out);
			} else {
				out.beginArray();
				out.value(entry.getValue().jsonType());
				entry.getValue().writeContent(out);
				out.endArray();
			}
			out.endObject();
		}
		out.endArray();
		out.name(A_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.A> entry : getAIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
			out.endObject();
		}
		out.endArray();
		out.name(C_1_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.C1> entry : getC1Index().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.nointerfaces.data.C1.C_1__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				out.beginArray();
				out.value(entry.getValue().jsonType());
				entry.getValue().writeContent(out);
				out.endArray();
			}
			out.endObject();
		}
		out.endArray();
		out.name(B_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.B> entry : getBIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
			out.endObject();
		}
		out.endArray();
		out.name(S_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.S> entry : getSIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			entry.getValue().writeTo(out);
			out.endObject();
		}
		out.endArray();
		out.name(K_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.K> entry : getKIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.nointerfaces.data.K.K__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				entry.getValue().writeTo(out);
			}
			out.endObject();
		}
		out.endArray();
		out.name(M_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.M> entry : getMIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			entry.getValue().writeTo(out);
			out.endObject();
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.R> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.R.readR(in));
				}
				in.endObject();
				setRMap(newValue);
				break;
			}
			case A_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.A> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.A.readA(in));
				}
				in.endObject();
				setAMap(newValue);
				break;
			}
			case C_1_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.C1> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.C1.readC1(in));
				}
				in.endObject();
				setC1Map(newValue);
				break;
			}
			case B_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.B> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.B.readB(in));
				}
				in.endObject();
				setBMap(newValue);
				break;
			}
			case S_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.S> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.S.readS(in));
				}
				in.endObject();
				setSMap(newValue);
				break;
			}
			case K_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.K> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.K.readK(in));
				}
				in.endObject();
				setKMap(newValue);
				break;
			}
			case M_MAP__PROP: {
				java.util.Map<String, test.subtypes.nointerfaces.data.M> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.nointerfaces.data.M.readM(in));
				}
				in.endObject();
				setMMap(newValue);
				break;
			}
			case R_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.R> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.R value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.R.readR(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setRIndex(newValue);
				break;
			}
			case A_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.A> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.A value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.A.readA(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setAIndex(newValue);
				break;
			}
			case C_1_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.C1> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.C1 value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.C1.readC1(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setC1Index(newValue);
				break;
			}
			case B_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.B> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.B value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.B.readB(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setBIndex(newValue);
				break;
			}
			case S_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.S> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.S value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.S.readS(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setSIndex(newValue);
				break;
			}
			case K_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.K> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.K value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.K.readK(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setKIndex(newValue);
				break;
			}
			case M_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.nointerfaces.data.M> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.M value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.nointerfaces.data.M.readM(in); break;
							default: in.skipValue(); break;
						}
					}
					newValue.put(key, value);
					in.endObject();
				}
				in.endArray();
				setMIndex(newValue);
				break;
			}
			default: super.readField(in, field);
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		writeFields(out);
		out.endObject();
	}

	/**
	 * Serializes all fields of this instance to the given binary output.
	 *
	 * @param out
	 *        The binary output to write to.
	 * @throws java.io.IOException If writing fails.
	 */
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.name(R_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getRMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.R> entry : getRMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(A_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getAMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.A> entry : getAMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(C_1_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getC1Map().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.C1> entry : getC1Map().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				test.subtypes.nointerfaces.data.C1.writeC1_Content(out, entry.getValue());
				out.endObject();
			}
			out.endArray();
		}
		out.name(B_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getBMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.B> entry : getBMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(S_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getSMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.S> entry : getSMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(K_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getKMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.K> entry : getKMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(M_MAP__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getMMap().size());
			for (java.util.Map.Entry<String,test.subtypes.nointerfaces.data.M> entry : getMMap().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(R_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getRIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.R> entry : getRIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(A_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getAIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.A> entry : getAIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(C_1_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getC1Index().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.C1> entry : getC1Index().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				test.subtypes.nointerfaces.data.C1.writeC1_Content(out, entry.getValue());
				out.endObject();
			}
			out.endArray();
		}
		out.name(B_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getBIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.B> entry : getBIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(S_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getSIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.S> entry : getSIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(K_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getKIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.K> entry : getKIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
		out.name(M_INDEX__ID);
		{
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, getMIndex().size());
			for (java.util.Map.Entry<Integer,test.subtypes.nointerfaces.data.M> entry : getMIndex().entrySet()) {
				out.beginObject();
				out.name(1);
				out.value(entry.getKey());
				out.name(2);
				entry.getValue().writeTo(out);
				out.endObject();
			}
			out.endArray();
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.Maps readMaps(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.Maps result = test.subtypes.nointerfaces.data.Maps.readMaps_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.Maps} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.Maps readMaps_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.Maps result = new Maps();
		result.readContent(in);
		return result;
	}

	/** Helper for reading all fields of this instance. */
	protected final void readContent(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		while (in.hasNext()) {
			int field = in.nextName();
			readField(in, field);
		}
	}

	/** Consumes the value for the field with the given ID and assigns its value. */
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case R_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.R value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.R.readR(in); break;
							default: in.skipValue(); break;
						}
					}
					putRMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case A_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.A value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.A.readA(in); break;
							default: in.skipValue(); break;
						}
					}
					putAMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case C_1_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.C1 value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.C1.readC1(in); break;
							default: in.skipValue(); break;
						}
					}
					putC1Map(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case B_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.B value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.B.readB(in); break;
							default: in.skipValue(); break;
						}
					}
					putBMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case S_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.S value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.S.readS(in); break;
							default: in.skipValue(); break;
						}
					}
					putSMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case K_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.K value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.K.readK(in); break;
							default: in.skipValue(); break;
						}
					}
					putKMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case M_MAP__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					String key = "";
					test.subtypes.nointerfaces.data.M value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextString(); break;
							case 2: value = test.subtypes.nointerfaces.data.M.readM(in); break;
							default: in.skipValue(); break;
						}
					}
					putMMap(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case R_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.R value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.R.readR(in); break;
							default: in.skipValue(); break;
						}
					}
					putRIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case A_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.A value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.A.readA(in); break;
							default: in.skipValue(); break;
						}
					}
					putAIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case C_1_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.C1 value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.C1.readC1(in); break;
							default: in.skipValue(); break;
						}
					}
					putC1Index(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case B_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.B value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.B.readB(in); break;
							default: in.skipValue(); break;
						}
					}
					putBIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case S_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.S value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.S.readS(in); break;
							default: in.skipValue(); break;
						}
					}
					putSIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case K_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.K value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.K.readK(in); break;
							default: in.skipValue(); break;
						}
					}
					putKIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			case M_INDEX__ID: {
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.nointerfaces.data.M value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case 1: key = in.nextInt(); break;
							case 2: value = test.subtypes.nointerfaces.data.M.readM(in); break;
							default: in.skipValue(); break;
						}
					}
					putMIndex(key, value);
					in.endObject();
				}
				in.endArray();
				break;
			}
			default: in.skipValue(); 
		}
	}

}
