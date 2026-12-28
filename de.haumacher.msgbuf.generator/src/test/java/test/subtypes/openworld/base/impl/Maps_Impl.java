package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.Maps}.
 */
public class Maps_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.openworld.base.Maps {

	static {
		de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
	}

	private final java.util.Map<String, test.subtypes.openworld.base.R> _rMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.R>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.R element) {
			_listener.beforeAdd(Maps_Impl.this, R_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.R element) {
			_listener.afterRemove(Maps_Impl.this, R_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, R_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.A> _aMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.A>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.A element) {
			_listener.beforeAdd(Maps_Impl.this, A_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.A element) {
			_listener.afterRemove(Maps_Impl.this, A_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, A_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.C1> _c1Map = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.C1>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.C1 element) {
			_listener.beforeAdd(Maps_Impl.this, C_1_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.C1 element) {
			_listener.afterRemove(Maps_Impl.this, C_1_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, C_1_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.B> _bMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.B>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.B element) {
			_listener.beforeAdd(Maps_Impl.this, B_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.B element) {
			_listener.afterRemove(Maps_Impl.this, B_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, B_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.S> _sMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.S>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.S element) {
			_listener.beforeAdd(Maps_Impl.this, S_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.S element) {
			_listener.afterRemove(Maps_Impl.this, S_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, S_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.K> _kMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.K>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.K element) {
			_listener.beforeAdd(Maps_Impl.this, K_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.K element) {
			_listener.afterRemove(Maps_Impl.this, K_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, K_MAP__PROP);
		}
	};

	private final java.util.Map<String, test.subtypes.openworld.base.M> _mMap = new de.haumacher.msgbuf.util.ReferenceMap<String, test.subtypes.openworld.base.M>() {
		@Override
		protected void beforeAdd(String index, test.subtypes.openworld.base.M element) {
			_listener.beforeAdd(Maps_Impl.this, M_MAP__PROP, index, element);
		}

		@Override
		protected void afterRemove(String index, test.subtypes.openworld.base.M element) {
			_listener.afterRemove(Maps_Impl.this, M_MAP__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, M_MAP__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.R> _rIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.R>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.R element) {
			_listener.beforeAdd(Maps_Impl.this, R_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.R element) {
			_listener.afterRemove(Maps_Impl.this, R_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, R_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.A> _aIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.A>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.A element) {
			_listener.beforeAdd(Maps_Impl.this, A_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.A element) {
			_listener.afterRemove(Maps_Impl.this, A_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, A_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.C1> _c1Index = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.C1>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.C1 element) {
			_listener.beforeAdd(Maps_Impl.this, C_1_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.C1 element) {
			_listener.afterRemove(Maps_Impl.this, C_1_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, C_1_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.B> _bIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.B>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.B element) {
			_listener.beforeAdd(Maps_Impl.this, B_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.B element) {
			_listener.afterRemove(Maps_Impl.this, B_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, B_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.S> _sIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.S>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.S element) {
			_listener.beforeAdd(Maps_Impl.this, S_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.S element) {
			_listener.afterRemove(Maps_Impl.this, S_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, S_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.K> _kIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.K>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.K element) {
			_listener.beforeAdd(Maps_Impl.this, K_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.K element) {
			_listener.afterRemove(Maps_Impl.this, K_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, K_INDEX__PROP);
		}
	};

	private final java.util.Map<Integer, test.subtypes.openworld.base.M> _mIndex = new de.haumacher.msgbuf.util.ReferenceMap<Integer, test.subtypes.openworld.base.M>() {
		@Override
		protected void beforeAdd(Integer index, test.subtypes.openworld.base.M element) {
			_listener.beforeAdd(Maps_Impl.this, M_INDEX__PROP, index, element);
		}

		@Override
		protected void afterRemove(Integer index, test.subtypes.openworld.base.M element) {
			_listener.afterRemove(Maps_Impl.this, M_INDEX__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Maps_Impl.this, M_INDEX__PROP);
		}
	};

	/**
	 * Creates a {@link Maps_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.Maps#create()
	 */
	public Maps_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.MAPS;
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.R> getRMap() {
		return _rMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setRMap(java.util.Map<String, test.subtypes.openworld.base.R> value) {
		internalSetRMap(value);
		return this;
	}

	/** Internal setter for {@link #getRMap()} without chain call utility. */
	protected final void internalSetRMap(java.util.Map<String, test.subtypes.openworld.base.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rMap' cannot be null.");
		_rMap.clear();
		_rMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putRMap(String key, test.subtypes.openworld.base.R value) {
		internalPutRMap(key, value);
		return this;
	}

	/** Implementation of {@link #putRMap(String, test.subtypes.openworld.base.R)} without chain call utility. */
	protected final void  internalPutRMap(String key, test.subtypes.openworld.base.R value) {
		if (_rMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'rMap' already contains a value for key '" + key + "'.");
		}
		_rMap.put(key, value);
	}

	@Override
	public final void removeRMap(String key) {
		_rMap.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.A> getAMap() {
		return _aMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setAMap(java.util.Map<String, test.subtypes.openworld.base.A> value) {
		internalSetAMap(value);
		return this;
	}

	/** Internal setter for {@link #getAMap()} without chain call utility. */
	protected final void internalSetAMap(java.util.Map<String, test.subtypes.openworld.base.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aMap' cannot be null.");
		_aMap.clear();
		_aMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putAMap(String key, test.subtypes.openworld.base.A value) {
		internalPutAMap(key, value);
		return this;
	}

	/** Implementation of {@link #putAMap(String, test.subtypes.openworld.base.A)} without chain call utility. */
	protected final void  internalPutAMap(String key, test.subtypes.openworld.base.A value) {
		if (_aMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'aMap' already contains a value for key '" + key + "'.");
		}
		_aMap.put(key, value);
	}

	@Override
	public final void removeAMap(String key) {
		_aMap.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.C1> getC1Map() {
		return _c1Map;
	}

	@Override
	public test.subtypes.openworld.base.Maps setC1Map(java.util.Map<String, test.subtypes.openworld.base.C1> value) {
		internalSetC1Map(value);
		return this;
	}

	/** Internal setter for {@link #getC1Map()} without chain call utility. */
	protected final void internalSetC1Map(java.util.Map<String, test.subtypes.openworld.base.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1Map' cannot be null.");
		_c1Map.clear();
		_c1Map.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putC1Map(String key, test.subtypes.openworld.base.C1 value) {
		internalPutC1Map(key, value);
		return this;
	}

	/** Implementation of {@link #putC1Map(String, test.subtypes.openworld.base.C1)} without chain call utility. */
	protected final void  internalPutC1Map(String key, test.subtypes.openworld.base.C1 value) {
		if (_c1Map.containsKey(key)) {
			throw new IllegalArgumentException("Property 'c1Map' already contains a value for key '" + key + "'.");
		}
		_c1Map.put(key, value);
	}

	@Override
	public final void removeC1Map(String key) {
		_c1Map.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.B> getBMap() {
		return _bMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setBMap(java.util.Map<String, test.subtypes.openworld.base.B> value) {
		internalSetBMap(value);
		return this;
	}

	/** Internal setter for {@link #getBMap()} without chain call utility. */
	protected final void internalSetBMap(java.util.Map<String, test.subtypes.openworld.base.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bMap' cannot be null.");
		_bMap.clear();
		_bMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putBMap(String key, test.subtypes.openworld.base.B value) {
		internalPutBMap(key, value);
		return this;
	}

	/** Implementation of {@link #putBMap(String, test.subtypes.openworld.base.B)} without chain call utility. */
	protected final void  internalPutBMap(String key, test.subtypes.openworld.base.B value) {
		if (_bMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'bMap' already contains a value for key '" + key + "'.");
		}
		_bMap.put(key, value);
	}

	@Override
	public final void removeBMap(String key) {
		_bMap.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.S> getSMap() {
		return _sMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setSMap(java.util.Map<String, test.subtypes.openworld.base.S> value) {
		internalSetSMap(value);
		return this;
	}

	/** Internal setter for {@link #getSMap()} without chain call utility. */
	protected final void internalSetSMap(java.util.Map<String, test.subtypes.openworld.base.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sMap' cannot be null.");
		_sMap.clear();
		_sMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putSMap(String key, test.subtypes.openworld.base.S value) {
		internalPutSMap(key, value);
		return this;
	}

	/** Implementation of {@link #putSMap(String, test.subtypes.openworld.base.S)} without chain call utility. */
	protected final void  internalPutSMap(String key, test.subtypes.openworld.base.S value) {
		if (_sMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'sMap' already contains a value for key '" + key + "'.");
		}
		_sMap.put(key, value);
	}

	@Override
	public final void removeSMap(String key) {
		_sMap.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.K> getKMap() {
		return _kMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setKMap(java.util.Map<String, test.subtypes.openworld.base.K> value) {
		internalSetKMap(value);
		return this;
	}

	/** Internal setter for {@link #getKMap()} without chain call utility. */
	protected final void internalSetKMap(java.util.Map<String, test.subtypes.openworld.base.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kMap' cannot be null.");
		_kMap.clear();
		_kMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putKMap(String key, test.subtypes.openworld.base.K value) {
		internalPutKMap(key, value);
		return this;
	}

	/** Implementation of {@link #putKMap(String, test.subtypes.openworld.base.K)} without chain call utility. */
	protected final void  internalPutKMap(String key, test.subtypes.openworld.base.K value) {
		if (_kMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'kMap' already contains a value for key '" + key + "'.");
		}
		_kMap.put(key, value);
	}

	@Override
	public final void removeKMap(String key) {
		_kMap.remove(key);
	}

	@Override
	public final java.util.Map<String, test.subtypes.openworld.base.M> getMMap() {
		return _mMap;
	}

	@Override
	public test.subtypes.openworld.base.Maps setMMap(java.util.Map<String, test.subtypes.openworld.base.M> value) {
		internalSetMMap(value);
		return this;
	}

	/** Internal setter for {@link #getMMap()} without chain call utility. */
	protected final void internalSetMMap(java.util.Map<String, test.subtypes.openworld.base.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mMap' cannot be null.");
		_mMap.clear();
		_mMap.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putMMap(String key, test.subtypes.openworld.base.M value) {
		internalPutMMap(key, value);
		return this;
	}

	/** Implementation of {@link #putMMap(String, test.subtypes.openworld.base.M)} without chain call utility. */
	protected final void  internalPutMMap(String key, test.subtypes.openworld.base.M value) {
		if (_mMap.containsKey(key)) {
			throw new IllegalArgumentException("Property 'mMap' already contains a value for key '" + key + "'.");
		}
		_mMap.put(key, value);
	}

	@Override
	public final void removeMMap(String key) {
		_mMap.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.R> getRIndex() {
		return _rIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setRIndex(java.util.Map<Integer, test.subtypes.openworld.base.R> value) {
		internalSetRIndex(value);
		return this;
	}

	/** Internal setter for {@link #getRIndex()} without chain call utility. */
	protected final void internalSetRIndex(java.util.Map<Integer, test.subtypes.openworld.base.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rIndex' cannot be null.");
		_rIndex.clear();
		_rIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putRIndex(int key, test.subtypes.openworld.base.R value) {
		internalPutRIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putRIndex(int, test.subtypes.openworld.base.R)} without chain call utility. */
	protected final void  internalPutRIndex(int key, test.subtypes.openworld.base.R value) {
		if (_rIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'rIndex' already contains a value for key '" + key + "'.");
		}
		_rIndex.put(key, value);
	}

	@Override
	public final void removeRIndex(int key) {
		_rIndex.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.A> getAIndex() {
		return _aIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setAIndex(java.util.Map<Integer, test.subtypes.openworld.base.A> value) {
		internalSetAIndex(value);
		return this;
	}

	/** Internal setter for {@link #getAIndex()} without chain call utility. */
	protected final void internalSetAIndex(java.util.Map<Integer, test.subtypes.openworld.base.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aIndex' cannot be null.");
		_aIndex.clear();
		_aIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putAIndex(int key, test.subtypes.openworld.base.A value) {
		internalPutAIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putAIndex(int, test.subtypes.openworld.base.A)} without chain call utility. */
	protected final void  internalPutAIndex(int key, test.subtypes.openworld.base.A value) {
		if (_aIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'aIndex' already contains a value for key '" + key + "'.");
		}
		_aIndex.put(key, value);
	}

	@Override
	public final void removeAIndex(int key) {
		_aIndex.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.C1> getC1Index() {
		return _c1Index;
	}

	@Override
	public test.subtypes.openworld.base.Maps setC1Index(java.util.Map<Integer, test.subtypes.openworld.base.C1> value) {
		internalSetC1Index(value);
		return this;
	}

	/** Internal setter for {@link #getC1Index()} without chain call utility. */
	protected final void internalSetC1Index(java.util.Map<Integer, test.subtypes.openworld.base.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1Index' cannot be null.");
		_c1Index.clear();
		_c1Index.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putC1Index(int key, test.subtypes.openworld.base.C1 value) {
		internalPutC1Index(key, value);
		return this;
	}

	/** Implementation of {@link #putC1Index(int, test.subtypes.openworld.base.C1)} without chain call utility. */
	protected final void  internalPutC1Index(int key, test.subtypes.openworld.base.C1 value) {
		if (_c1Index.containsKey(key)) {
			throw new IllegalArgumentException("Property 'c1Index' already contains a value for key '" + key + "'.");
		}
		_c1Index.put(key, value);
	}

	@Override
	public final void removeC1Index(int key) {
		_c1Index.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.B> getBIndex() {
		return _bIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setBIndex(java.util.Map<Integer, test.subtypes.openworld.base.B> value) {
		internalSetBIndex(value);
		return this;
	}

	/** Internal setter for {@link #getBIndex()} without chain call utility. */
	protected final void internalSetBIndex(java.util.Map<Integer, test.subtypes.openworld.base.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bIndex' cannot be null.");
		_bIndex.clear();
		_bIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putBIndex(int key, test.subtypes.openworld.base.B value) {
		internalPutBIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putBIndex(int, test.subtypes.openworld.base.B)} without chain call utility. */
	protected final void  internalPutBIndex(int key, test.subtypes.openworld.base.B value) {
		if (_bIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'bIndex' already contains a value for key '" + key + "'.");
		}
		_bIndex.put(key, value);
	}

	@Override
	public final void removeBIndex(int key) {
		_bIndex.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.S> getSIndex() {
		return _sIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setSIndex(java.util.Map<Integer, test.subtypes.openworld.base.S> value) {
		internalSetSIndex(value);
		return this;
	}

	/** Internal setter for {@link #getSIndex()} without chain call utility. */
	protected final void internalSetSIndex(java.util.Map<Integer, test.subtypes.openworld.base.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sIndex' cannot be null.");
		_sIndex.clear();
		_sIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putSIndex(int key, test.subtypes.openworld.base.S value) {
		internalPutSIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putSIndex(int, test.subtypes.openworld.base.S)} without chain call utility. */
	protected final void  internalPutSIndex(int key, test.subtypes.openworld.base.S value) {
		if (_sIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'sIndex' already contains a value for key '" + key + "'.");
		}
		_sIndex.put(key, value);
	}

	@Override
	public final void removeSIndex(int key) {
		_sIndex.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.K> getKIndex() {
		return _kIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setKIndex(java.util.Map<Integer, test.subtypes.openworld.base.K> value) {
		internalSetKIndex(value);
		return this;
	}

	/** Internal setter for {@link #getKIndex()} without chain call utility. */
	protected final void internalSetKIndex(java.util.Map<Integer, test.subtypes.openworld.base.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kIndex' cannot be null.");
		_kIndex.clear();
		_kIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putKIndex(int key, test.subtypes.openworld.base.K value) {
		internalPutKIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putKIndex(int, test.subtypes.openworld.base.K)} without chain call utility. */
	protected final void  internalPutKIndex(int key, test.subtypes.openworld.base.K value) {
		if (_kIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'kIndex' already contains a value for key '" + key + "'.");
		}
		_kIndex.put(key, value);
	}

	@Override
	public final void removeKIndex(int key) {
		_kIndex.remove(key);
	}

	@Override
	public final java.util.Map<Integer, test.subtypes.openworld.base.M> getMIndex() {
		return _mIndex;
	}

	@Override
	public test.subtypes.openworld.base.Maps setMIndex(java.util.Map<Integer, test.subtypes.openworld.base.M> value) {
		internalSetMIndex(value);
		return this;
	}

	/** Internal setter for {@link #getMIndex()} without chain call utility. */
	protected final void internalSetMIndex(java.util.Map<Integer, test.subtypes.openworld.base.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mIndex' cannot be null.");
		_mIndex.clear();
		_mIndex.putAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Maps putMIndex(int key, test.subtypes.openworld.base.M value) {
		internalPutMIndex(key, value);
		return this;
	}

	/** Implementation of {@link #putMIndex(int, test.subtypes.openworld.base.M)} without chain call utility. */
	protected final void  internalPutMIndex(int key, test.subtypes.openworld.base.M value) {
		if (_mIndex.containsKey(key)) {
			throw new IllegalArgumentException("Property 'mIndex' already contains a value for key '" + key + "'.");
		}
		_mIndex.put(key, value);
	}

	@Override
	public final void removeMIndex(int key) {
		_mIndex.remove(key);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.openworld.base.Maps registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.openworld.base.Maps unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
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

	protected static final java.util.List<String> PROPERTIES;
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

	protected static final java.util.Set<String> TRANSIENT_PROPERTIES;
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
			default: return test.subtypes.openworld.base.Maps.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R_MAP__PROP: internalSetRMap((java.util.Map<String, test.subtypes.openworld.base.R>) value); break;
			case A_MAP__PROP: internalSetAMap((java.util.Map<String, test.subtypes.openworld.base.A>) value); break;
			case C_1_MAP__PROP: internalSetC1Map((java.util.Map<String, test.subtypes.openworld.base.C1>) value); break;
			case B_MAP__PROP: internalSetBMap((java.util.Map<String, test.subtypes.openworld.base.B>) value); break;
			case S_MAP__PROP: internalSetSMap((java.util.Map<String, test.subtypes.openworld.base.S>) value); break;
			case K_MAP__PROP: internalSetKMap((java.util.Map<String, test.subtypes.openworld.base.K>) value); break;
			case M_MAP__PROP: internalSetMMap((java.util.Map<String, test.subtypes.openworld.base.M>) value); break;
			case R_INDEX__PROP: internalSetRIndex((java.util.Map<Integer, test.subtypes.openworld.base.R>) value); break;
			case A_INDEX__PROP: internalSetAIndex((java.util.Map<Integer, test.subtypes.openworld.base.A>) value); break;
			case C_1_INDEX__PROP: internalSetC1Index((java.util.Map<Integer, test.subtypes.openworld.base.C1>) value); break;
			case B_INDEX__PROP: internalSetBIndex((java.util.Map<Integer, test.subtypes.openworld.base.B>) value); break;
			case S_INDEX__PROP: internalSetSIndex((java.util.Map<Integer, test.subtypes.openworld.base.S>) value); break;
			case K_INDEX__PROP: internalSetKIndex((java.util.Map<Integer, test.subtypes.openworld.base.K>) value); break;
			case M_INDEX__PROP: internalSetMIndex((java.util.Map<Integer, test.subtypes.openworld.base.M>) value); break;
		}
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
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.R> entry : getRMap().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.openworld.base.R.R__TYPE.equals(entry.getValue().jsonType())) {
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
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.A> entry : getAMap().entrySet()) {
			out.name(entry.getKey());
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
		}
		out.endObject();
		out.name(C_1_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.C1> entry : getC1Map().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.openworld.base.C1.C_1__TYPE.equals(entry.getValue().jsonType())) {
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
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.B> entry : getBMap().entrySet()) {
			out.name(entry.getKey());
			out.beginArray();
			out.value(entry.getValue().jsonType());
			entry.getValue().writeContent(out);
			out.endArray();
		}
		out.endObject();
		out.name(S_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.S> entry : getSMap().entrySet()) {
			out.name(entry.getKey());
			entry.getValue().writeTo(out);
		}
		out.endObject();
		out.name(K_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.K> entry : getKMap().entrySet()) {
			out.name(entry.getKey());
			if (test.subtypes.openworld.base.K.K__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				entry.getValue().writeTo(out);
			}
		}
		out.endObject();
		out.name(M_MAP__PROP);
		out.beginObject();
		for (java.util.Map.Entry<String,test.subtypes.openworld.base.M> entry : getMMap().entrySet()) {
			out.name(entry.getKey());
			entry.getValue().writeTo(out);
		}
		out.endObject();
		out.name(R_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.R> entry : getRIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.openworld.base.R.R__TYPE.equals(entry.getValue().jsonType())) {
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
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.A> entry : getAIndex().entrySet()) {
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
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.C1> entry : getC1Index().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.openworld.base.C1.C_1__TYPE.equals(entry.getValue().jsonType())) {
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
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.B> entry : getBIndex().entrySet()) {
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
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.S> entry : getSIndex().entrySet()) {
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
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.K> entry : getKIndex().entrySet()) {
			out.beginObject();
			out.name("key");
			out.value(entry.getKey());
			out.name("value");
			if (test.subtypes.openworld.base.K.K__TYPE.equals(entry.getValue().jsonType())) {
				entry.getValue().writeContent(out);
			} else {
				entry.getValue().writeTo(out);
			}
			out.endObject();
		}
		out.endArray();
		out.name(M_INDEX__PROP);
		out.beginArray();
		for (java.util.Map.Entry<Integer,test.subtypes.openworld.base.M> entry : getMIndex().entrySet()) {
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
				java.util.Map<String, test.subtypes.openworld.base.R> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.R.readR(in));
				}
				in.endObject();
				setRMap(newValue);
				break;
			}
			case A_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.A> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.A.readA(in));
				}
				in.endObject();
				setAMap(newValue);
				break;
			}
			case C_1_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.C1> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.C1.readC1(in));
				}
				in.endObject();
				setC1Map(newValue);
				break;
			}
			case B_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.B> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.B.readB(in));
				}
				in.endObject();
				setBMap(newValue);
				break;
			}
			case S_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.S> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.S.readS(in));
				}
				in.endObject();
				setSMap(newValue);
				break;
			}
			case K_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.K> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.K.readK(in));
				}
				in.endObject();
				setKMap(newValue);
				break;
			}
			case M_MAP__PROP: {
				java.util.Map<String, test.subtypes.openworld.base.M> newValue = new java.util.LinkedHashMap<>();
				in.beginObject();
				while (in.hasNext()) {
					newValue.put(in.nextName(), test.subtypes.openworld.base.M.readM(in));
				}
				in.endObject();
				setMMap(newValue);
				break;
			}
			case R_INDEX__PROP: {
				java.util.Map<Integer, test.subtypes.openworld.base.R> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.R value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.R.readR(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.A> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.A value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.A.readA(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.C1> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.C1 value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.C1.readC1(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.B> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.B value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.B.readB(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.S> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.S value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.S.readS(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.K> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.K value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.K.readK(in); break;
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
				java.util.Map<Integer, test.subtypes.openworld.base.M> newValue = new java.util.LinkedHashMap<>();
				in.beginArray();
				while (in.hasNext()) {
					in.beginObject();
					int key = 0;
					test.subtypes.openworld.base.M value = null;
					while (in.hasNext()) {
						switch (in.nextName()) {
							case "key": key = in.nextInt(); break;
							case "value": value = test.subtypes.openworld.base.M.readM(in); break;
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

}
