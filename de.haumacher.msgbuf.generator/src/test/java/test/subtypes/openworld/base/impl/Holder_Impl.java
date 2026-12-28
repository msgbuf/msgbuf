package test.subtypes.openworld.base.impl;

/**
 * Implementation of {@link test.subtypes.openworld.base.Holder}.
 */
public class Holder_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.openworld.base.Holder {

	static {
		de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
	}

	private test.subtypes.openworld.base.R _r = null;

	private test.subtypes.openworld.base.A _a = null;

	private test.subtypes.openworld.base.C1 _c1 = null;

	private test.subtypes.openworld.base.B _b = null;

	private test.subtypes.openworld.base.D _d = null;

	private test.subtypes.openworld.base.S _s = null;

	private test.subtypes.openworld.base.K _k = null;

	private test.subtypes.openworld.base.L _l = null;

	private test.subtypes.openworld.base.M _m = null;

	private test.subtypes.openworld.base.R _renamed = null;

	private test.subtypes.openworld.base.Lone _lone = null;

	private final java.util.List<test.subtypes.openworld.base.Lone> _loneList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.Lone>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.Lone element) {
			_listener.beforeAdd(Holder_Impl.this, LONE_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.Lone element) {
			_listener.afterRemove(Holder_Impl.this, LONE_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, LONE_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.R> _rList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.R element) {
			_listener.beforeAdd(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.R element) {
			_listener.afterRemove(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, R_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.A> _aList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.A>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.A element) {
			_listener.beforeAdd(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.A element) {
			_listener.afterRemove(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, A_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.C1> _c1List = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.C1>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.C1 element) {
			_listener.beforeAdd(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.C1 element) {
			_listener.afterRemove(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, C_1_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.B> _bList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.B>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.B element) {
			_listener.beforeAdd(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.B element) {
			_listener.afterRemove(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, B_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.S> _sList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.S>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.S element) {
			_listener.beforeAdd(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.S element) {
			_listener.afterRemove(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, S_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.K> _kList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.K>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.K element) {
			_listener.beforeAdd(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.K element) {
			_listener.afterRemove(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, K_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.openworld.base.M> _mList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.base.M>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.base.M element) {
			_listener.beforeAdd(Holder_Impl.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.base.M element) {
			_listener.afterRemove(Holder_Impl.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, M_LIST__PROP);
		}
	};

	/**
	 * Creates a {@link Holder_Impl} instance.
	 *
	 * @see test.subtypes.openworld.base.Holder#create()
	 */
	public Holder_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.HOLDER;
	}

	@Override
	public final test.subtypes.openworld.base.R getR() {
		return _r;
	}

	@Override
	public test.subtypes.openworld.base.Holder setR(test.subtypes.openworld.base.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.openworld.base.R value) {
		_listener.beforeSet(this, R__PROP, value);
		_r = value;
		_listener.afterChanged(this, R__PROP);
	}

	@Override
	public final boolean hasR() {
		return _r != null;
	}

	@Override
	public final test.subtypes.openworld.base.A getA() {
		return _a;
	}

	@Override
	public test.subtypes.openworld.base.Holder setA(test.subtypes.openworld.base.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.openworld.base.A value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	@Override
	public final boolean hasA() {
		return _a != null;
	}

	@Override
	public final test.subtypes.openworld.base.C1 getC1() {
		return _c1;
	}

	@Override
	public test.subtypes.openworld.base.Holder setC1(test.subtypes.openworld.base.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.openworld.base.C1 value) {
		_listener.beforeSet(this, C_1__PROP, value);
		_c1 = value;
		_listener.afterChanged(this, C_1__PROP);
	}

	@Override
	public final boolean hasC1() {
		return _c1 != null;
	}

	@Override
	public final test.subtypes.openworld.base.B getB() {
		return _b;
	}

	@Override
	public test.subtypes.openworld.base.Holder setB(test.subtypes.openworld.base.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.openworld.base.B value) {
		_listener.beforeSet(this, B__PROP, value);
		_b = value;
		_listener.afterChanged(this, B__PROP);
	}

	@Override
	public final boolean hasB() {
		return _b != null;
	}

	@Override
	public final test.subtypes.openworld.base.D getD() {
		return _d;
	}

	@Override
	public test.subtypes.openworld.base.Holder setD(test.subtypes.openworld.base.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.openworld.base.D value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public final boolean hasD() {
		return _d != null;
	}

	@Override
	public final test.subtypes.openworld.base.S getS() {
		return _s;
	}

	@Override
	public test.subtypes.openworld.base.Holder setS(test.subtypes.openworld.base.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.openworld.base.S value) {
		_listener.beforeSet(this, S__PROP, value);
		_s = value;
		_listener.afterChanged(this, S__PROP);
	}

	@Override
	public final boolean hasS() {
		return _s != null;
	}

	@Override
	public final test.subtypes.openworld.base.K getK() {
		return _k;
	}

	@Override
	public test.subtypes.openworld.base.Holder setK(test.subtypes.openworld.base.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.openworld.base.K value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	@Override
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public final test.subtypes.openworld.base.L getL() {
		return _l;
	}

	@Override
	public test.subtypes.openworld.base.Holder setL(test.subtypes.openworld.base.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.openworld.base.L value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	@Override
	public final boolean hasL() {
		return _l != null;
	}

	@Override
	public final test.subtypes.openworld.base.M getM() {
		return _m;
	}

	@Override
	public test.subtypes.openworld.base.Holder setM(test.subtypes.openworld.base.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.openworld.base.M value) {
		_listener.beforeSet(this, M__PROP, value);
		_m = value;
		_listener.afterChanged(this, M__PROP);
	}

	@Override
	public final boolean hasM() {
		return _m != null;
	}

	@Override
	public final test.subtypes.openworld.base.R getRenamed() {
		return _renamed;
	}

	@Override
	public test.subtypes.openworld.base.Holder setRenamed(test.subtypes.openworld.base.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.openworld.base.R value) {
		_listener.beforeSet(this, RENAMED__PROP, value);
		_renamed = value;
		_listener.afterChanged(this, RENAMED__PROP);
	}

	@Override
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	@Override
	public final test.subtypes.openworld.base.Lone getLone() {
		return _lone;
	}

	@Override
	public test.subtypes.openworld.base.Holder setLone(test.subtypes.openworld.base.Lone value) {
		internalSetLone(value);
		return this;
	}

	/** Internal setter for {@link #getLone()} without chain call utility. */
	protected final void internalSetLone(test.subtypes.openworld.base.Lone value) {
		_listener.beforeSet(this, LONE__PROP, value);
		_lone = value;
		_listener.afterChanged(this, LONE__PROP);
	}

	@Override
	public final boolean hasLone() {
		return _lone != null;
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.Lone> getLoneList() {
		return _loneList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setLoneList(java.util.List<? extends test.subtypes.openworld.base.Lone> value) {
		internalSetLoneList(value);
		return this;
	}

	/** Internal setter for {@link #getLoneList()} without chain call utility. */
	protected final void internalSetLoneList(java.util.List<? extends test.subtypes.openworld.base.Lone> value) {
		if (value == null) throw new IllegalArgumentException("Property 'loneList' cannot be null.");
		_loneList.clear();
		_loneList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addLoneList(test.subtypes.openworld.base.Lone value) {
		internalAddLoneList(value);
		return this;
	}

	/** Implementation of {@link #addLoneList(test.subtypes.openworld.base.Lone)} without chain call utility. */
	protected final void internalAddLoneList(test.subtypes.openworld.base.Lone value) {
		_loneList.add(value);
	}

	@Override
	public final void removeLoneList(test.subtypes.openworld.base.Lone value) {
		_loneList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.R> getRList() {
		return _rList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setRList(java.util.List<? extends test.subtypes.openworld.base.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.openworld.base.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addRList(test.subtypes.openworld.base.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.openworld.base.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.openworld.base.R value) {
		_rList.add(value);
	}

	@Override
	public final void removeRList(test.subtypes.openworld.base.R value) {
		_rList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.A> getAList() {
		return _aList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setAList(java.util.List<? extends test.subtypes.openworld.base.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.openworld.base.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addAList(test.subtypes.openworld.base.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.openworld.base.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.openworld.base.A value) {
		_aList.add(value);
	}

	@Override
	public final void removeAList(test.subtypes.openworld.base.A value) {
		_aList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.C1> getC1List() {
		return _c1List;
	}

	@Override
	public test.subtypes.openworld.base.Holder setC1List(java.util.List<? extends test.subtypes.openworld.base.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.openworld.base.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addC1List(test.subtypes.openworld.base.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.openworld.base.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.openworld.base.C1 value) {
		_c1List.add(value);
	}

	@Override
	public final void removeC1List(test.subtypes.openworld.base.C1 value) {
		_c1List.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.B> getBList() {
		return _bList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setBList(java.util.List<? extends test.subtypes.openworld.base.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.openworld.base.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addBList(test.subtypes.openworld.base.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.openworld.base.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.openworld.base.B value) {
		_bList.add(value);
	}

	@Override
	public final void removeBList(test.subtypes.openworld.base.B value) {
		_bList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.S> getSList() {
		return _sList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setSList(java.util.List<? extends test.subtypes.openworld.base.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.openworld.base.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addSList(test.subtypes.openworld.base.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.openworld.base.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.openworld.base.S value) {
		_sList.add(value);
	}

	@Override
	public final void removeSList(test.subtypes.openworld.base.S value) {
		_sList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.K> getKList() {
		return _kList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setKList(java.util.List<? extends test.subtypes.openworld.base.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.openworld.base.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addKList(test.subtypes.openworld.base.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.openworld.base.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.openworld.base.K value) {
		_kList.add(value);
	}

	@Override
	public final void removeKList(test.subtypes.openworld.base.K value) {
		_kList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.openworld.base.M> getMList() {
		return _mList;
	}

	@Override
	public test.subtypes.openworld.base.Holder setMList(java.util.List<? extends test.subtypes.openworld.base.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.openworld.base.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.base.Holder addMList(test.subtypes.openworld.base.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.openworld.base.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.openworld.base.M value) {
		_mList.add(value);
	}

	@Override
	public final void removeMList(test.subtypes.openworld.base.M value) {
		_mList.remove(value);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.openworld.base.Holder registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.openworld.base.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return HOLDER__TYPE;
	}

	protected static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			R__PROP, 
			A__PROP, 
			C_1__PROP, 
			B__PROP, 
			D__PROP, 
			S__PROP, 
			K__PROP, 
			L__PROP, 
			M__PROP, 
			RENAMED__PROP, 
			LONE__PROP, 
			LONE_LIST__PROP, 
			R_LIST__PROP, 
			A_LIST__PROP, 
			C_1_LIST__PROP, 
			B_LIST__PROP, 
			S_LIST__PROP, 
			K_LIST__PROP, 
			M_LIST__PROP);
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
			case R__PROP: return getR();
			case A__PROP: return getA();
			case C_1__PROP: return getC1();
			case B__PROP: return getB();
			case D__PROP: return getD();
			case S__PROP: return getS();
			case K__PROP: return getK();
			case L__PROP: return getL();
			case M__PROP: return getM();
			case RENAMED__PROP: return getRenamed();
			case LONE__PROP: return getLone();
			case LONE_LIST__PROP: return getLoneList();
			case R_LIST__PROP: return getRList();
			case A_LIST__PROP: return getAList();
			case C_1_LIST__PROP: return getC1List();
			case B_LIST__PROP: return getBList();
			case S_LIST__PROP: return getSList();
			case K_LIST__PROP: return getKList();
			case M_LIST__PROP: return getMList();
			default: return test.subtypes.openworld.base.Holder.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R__PROP: internalSetR((test.subtypes.openworld.base.R) value); break;
			case A__PROP: internalSetA((test.subtypes.openworld.base.A) value); break;
			case C_1__PROP: internalSetC1((test.subtypes.openworld.base.C1) value); break;
			case B__PROP: internalSetB((test.subtypes.openworld.base.B) value); break;
			case D__PROP: internalSetD((test.subtypes.openworld.base.D) value); break;
			case S__PROP: internalSetS((test.subtypes.openworld.base.S) value); break;
			case K__PROP: internalSetK((test.subtypes.openworld.base.K) value); break;
			case L__PROP: internalSetL((test.subtypes.openworld.base.L) value); break;
			case M__PROP: internalSetM((test.subtypes.openworld.base.M) value); break;
			case RENAMED__PROP: internalSetRenamed((test.subtypes.openworld.base.R) value); break;
			case LONE__PROP: internalSetLone((test.subtypes.openworld.base.Lone) value); break;
			case LONE_LIST__PROP: internalSetLoneList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.Lone.class, value)); break;
			case R_LIST__PROP: internalSetRList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.R.class, value)); break;
			case A_LIST__PROP: internalSetAList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.A.class, value)); break;
			case C_1_LIST__PROP: internalSetC1List(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.C1.class, value)); break;
			case B_LIST__PROP: internalSetBList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.B.class, value)); break;
			case S_LIST__PROP: internalSetSList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.S.class, value)); break;
			case K_LIST__PROP: internalSetKList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.K.class, value)); break;
			case M_LIST__PROP: internalSetMList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.base.M.class, value)); break;
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasR()) {
			out.name(R__PROP);
			if (test.subtypes.openworld.base.R.R__TYPE.equals(getR().jsonType())) {
				getR().writeTo(out);
			} else {
				out.beginArray();
				out.value(getR().jsonType());
				getR().writeContent(out);
				out.endArray();
			}
		}
		if (hasA()) {
			out.name(A__PROP);
			out.beginArray();
			out.value(getA().jsonType());
			getA().writeContent(out);
			out.endArray();
		}
		if (hasC1()) {
			out.name(C_1__PROP);
			if (test.subtypes.openworld.base.C1.C_1__TYPE.equals(getC1().jsonType())) {
				getC1().writeContent(out);
			} else {
				out.beginArray();
				out.value(getC1().jsonType());
				getC1().writeContent(out);
				out.endArray();
			}
		}
		if (hasB()) {
			out.name(B__PROP);
			out.beginArray();
			out.value(getB().jsonType());
			getB().writeContent(out);
			out.endArray();
		}
		if (hasD()) {
			out.name(D__PROP);
			if (test.subtypes.openworld.base.D.D__TYPE.equals(getD().jsonType())) {
				getD().writeContent(out);
			} else {
				out.beginArray();
				out.value(getD().jsonType());
				getD().writeContent(out);
				out.endArray();
			}
		}
		if (hasS()) {
			out.name(S__PROP);
			getS().writeTo(out);
		}
		if (hasK()) {
			out.name(K__PROP);
			if (test.subtypes.openworld.base.K.K__TYPE.equals(getK().jsonType())) {
				getK().writeContent(out);
			} else {
				getK().writeTo(out);
			}
		}
		if (hasL()) {
			out.name(L__PROP);
			if (test.subtypes.openworld.base.L.L__TYPE.equals(getL().jsonType())) {
				getL().writeContent(out);
			} else {
				getL().writeTo(out);
			}
		}
		if (hasM()) {
			out.name(M__PROP);
			getM().writeTo(out);
		}
		if (hasRenamed()) {
			out.name(RENAMED__PROP);
			if (test.subtypes.openworld.base.R.R__TYPE.equals(getRenamed().jsonType())) {
				getRenamed().writeTo(out);
			} else {
				out.beginArray();
				out.value(getRenamed().jsonType());
				getRenamed().writeContent(out);
				out.endArray();
			}
		}
		if (hasLone()) {
			out.name(LONE__PROP);
			if (test.subtypes.openworld.base.Lone.LONE__TYPE.equals(getLone().jsonType())) {
				getLone().writeTo(out);
			} else {
				out.beginArray();
				out.value(getLone().jsonType());
				getLone().writeContent(out);
				out.endArray();
			}
		}
		out.name(LONE_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.Lone x : getLoneList()) {
			if (test.subtypes.openworld.base.Lone.LONE__TYPE.equals(x.jsonType())) {
				x.writeTo(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
		out.name(R_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.R x : getRList()) {
			if (test.subtypes.openworld.base.R.R__TYPE.equals(x.jsonType())) {
				x.writeTo(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
		out.name(A_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.A x : getAList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.C1 x : getC1List()) {
			if (test.subtypes.openworld.base.C1.C_1__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
		out.name(B_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.B x : getBList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.S x : getSList()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.K x : getKList()) {
			if (test.subtypes.openworld.base.K.K__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				x.writeTo(out);
			}
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.base.M x : getMList()) {
			x.writeTo(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.openworld.base.R.readR(in)); break;
			case A__PROP: setA(test.subtypes.openworld.base.A.readA(in)); break;
			case C_1__PROP: setC1(test.subtypes.openworld.base.C1.readC1(in)); break;
			case B__PROP: setB(test.subtypes.openworld.base.B.readB(in)); break;
			case D__PROP: setD(test.subtypes.openworld.base.D.readD(in)); break;
			case S__PROP: setS(test.subtypes.openworld.base.S.readS(in)); break;
			case K__PROP: setK(test.subtypes.openworld.base.K.readK(in)); break;
			case L__PROP: setL(test.subtypes.openworld.base.L.readL(in)); break;
			case M__PROP: setM(test.subtypes.openworld.base.M.readM(in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.openworld.base.R.readR(in)); break;
			case LONE__PROP: setLone(test.subtypes.openworld.base.Lone.readLone(in)); break;
			case LONE_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.Lone> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.Lone.readLone(in));
				}
				in.endArray();
				setLoneList(newValue);
			}
			break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.R.readR(in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.A.readA(in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.C1.readC1(in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.B.readB(in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.S.readS(in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.K.readK(in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.openworld.base.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.base.M.readM(in));
				}
				in.endArray();
				setMList(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.base.Holder} type. */
	public static final String HOLDER__XML_ELEMENT = "holder";

	/** XML attribute or element name of a {@link #getR} property. */
	private static final String R__XML_ATTR = "r";

	/** XML attribute or element name of a {@link #getA} property. */
	private static final String A__XML_ATTR = "a";

	/** XML attribute or element name of a {@link #getC1} property. */
	private static final String C_1__XML_ATTR = "first";

	/** XML attribute or element name of a {@link #getB} property. */
	private static final String B__XML_ATTR = "b";

	/** XML attribute or element name of a {@link #getD} property. */
	private static final String D__XML_ATTR = "d";

	/** XML attribute or element name of a {@link #getS} property. */
	private static final String S__XML_ATTR = "s";

	/** XML attribute or element name of a {@link #getK} property. */
	private static final String K__XML_ATTR = "k";

	/** XML attribute or element name of a {@link #getL} property. */
	private static final String L__XML_ATTR = "l";

	/** XML attribute or element name of a {@link #getM} property. */
	private static final String M__XML_ATTR = "m";

	/** XML attribute or element name of a {@link #getRenamed} property. */
	private static final String RENAMED__XML_ATTR = "c-1";

	/** XML attribute or element name of a {@link #getLone} property. */
	private static final String LONE__XML_ATTR = "lone";

	/** XML attribute or element name of a {@link #getLoneList} property. */
	private static final String LONE_LIST__XML_ATTR = "lone-list";

	/** XML attribute or element name of a {@link #getRList} property. */
	private static final String R_LIST__XML_ATTR = "r-list";

	/** XML attribute or element name of a {@link #getAList} property. */
	private static final String A_LIST__XML_ATTR = "a-list";

	/** XML attribute or element name of a {@link #getC1List} property. */
	private static final String C_1_LIST__XML_ATTR = "c-1-list";

	/** XML attribute or element name of a {@link #getBList} property. */
	private static final String B_LIST__XML_ATTR = "b-list";

	/** XML attribute or element name of a {@link #getSList} property. */
	private static final String S_LIST__XML_ATTR = "s-list";

	/** XML attribute or element name of a {@link #getKList} property. */
	private static final String K_LIST__XML_ATTR = "k-list";

	/** XML attribute or element name of a {@link #getMList} property. */
	private static final String M_LIST__XML_ATTR = "m-list";

	@Override
	public String getXmlTagName() {
		return HOLDER__XML_ELEMENT;
	}

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (hasR()) {
			out.writeStartElement(R__XML_ATTR);
			if (test.subtypes.openworld.base.impl.R_Impl.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
				getR().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getR().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasA()) {
			out.writeStartElement(A__XML_ATTR);
			getA().writeTo(out);
			out.writeEndElement();
		}
		if (hasC1()) {
			out.writeStartElement(C_1__XML_ATTR);
			if (test.subtypes.openworld.base.impl.C1_Impl.C_1__XML_ELEMENT.equals(getC1().getXmlTagName())) {
				getC1().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getC1().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasB()) {
			out.writeStartElement(B__XML_ATTR);
			getB().writeTo(out);
			out.writeEndElement();
		}
		if (hasD()) {
			out.writeStartElement(D__XML_ATTR);
			if (test.subtypes.openworld.base.impl.D_Impl.D__XML_ELEMENT.equals(getD().getXmlTagName())) {
				getD().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getD().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasS()) {
			out.writeStartElement(S__XML_ATTR);
			getS().writeTo(out);
			out.writeEndElement();
		}
		if (hasK()) {
			out.writeStartElement(K__XML_ATTR);
			if (test.subtypes.openworld.base.impl.K_Impl.K__XML_ELEMENT.equals(getK().getXmlTagName())) {
				getK().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getK().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasL()) {
			out.writeStartElement(L__XML_ATTR);
			if (test.subtypes.openworld.base.impl.L_Impl.L__XML_ELEMENT.equals(getL().getXmlTagName())) {
				getL().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getL().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasM()) {
			out.writeStartElement(M__XML_ATTR);
			getM().writeTo(out);
			out.writeEndElement();
		}
		if (hasRenamed()) {
			out.writeStartElement(RENAMED__XML_ATTR);
			if (test.subtypes.openworld.base.impl.R_Impl.R__XML_ELEMENT.equals(getRenamed().getXmlTagName())) {
				getRenamed().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getRenamed().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasLone()) {
			out.writeStartElement(LONE__XML_ATTR);
			if (test.subtypes.openworld.base.impl.Lone_Impl.LONE__XML_ELEMENT.equals(getLone().getXmlTagName())) {
				getLone().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getLone().writeTo(out);
			}
			out.writeEndElement();
		}
		out.writeStartElement(LONE_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.Lone element : getLoneList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(R_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.R element : getRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(A_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.A element : getAList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(C_1_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.C1 element : getC1List()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(B_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.B element : getBList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(S_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.S element : getSList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(K_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.K element : getKList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(M_LIST__XML_ATTR);
		for (test.subtypes.openworld.base.M element : getMList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.openworld.base.Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder_Impl readHolder_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Holder_Impl result = new Holder_Impl();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.subtypes.openworld.base.Holder} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static Holder_Impl readHolder_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case Holder_Impl.HOLDER__XML_ELEMENT: {
				return test.subtypes.openworld.base.impl.Holder_Impl.readHolder_XmlContent(in);
			}

			default: {
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder> factory = test.subtypes.openworld.base.Holder.XML_REGISTRY.get(in.getLocalName());
				test.subtypes.openworld.base.Holder instance = factory == null ? null : factory.create();
				if (instance instanceof Holder_Impl) {
					Holder_Impl result = (Holder_Impl) instance;
					result.readContentXml(in);
					return result;
				}
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.subtypes.openworld.base.Holder} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static Holder_Impl readHolder_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Holder_Impl result = new Holder_Impl();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case "r":
				case "a":
				case "first":
				case "b":
				case "d":
				case "s":
				case "k":
				case "l":
				case "m":
				case "c-1":
				case "lone":
				case "lone-list":
				case "r-list":
				case "a-list":
				case "c-1-list":
				case "b-list":
				case "s-list":
				case "k-list":
				case "m-list":
				// A property of a value of exactly this type.
				break;

				default: {
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder> factory = test.subtypes.openworld.base.Holder.XML_REGISTRY.get(in.getLocalName());
					test.subtypes.openworld.base.Holder instance = factory == null ? null : factory.create();
					if (instance instanceof Holder_Impl) {
						Holder_Impl value = (Holder_Impl) instance;
						value.readContentXml(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}
					internalSkipUntilMatchingEndElement(in);
					if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
						// The only element, a value of an unknown type.
						return null;
					}
					// An unknown property of a value of exactly this type.
					break;
				}
			}
		}

		do {
			result.readFieldXmlElement(in, in.getLocalName());
		} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
		return result;
	}

	/** Reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	protected final void readContentXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		for (int n = 0, cnt = in.getAttributeCount(); n < cnt; n++) {
			String name = in.getAttributeLocalName(n);
			String value = in.getAttributeValue(n);

			readFieldXmlAttribute(name, value);
		}
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}
			assert event == javax.xml.stream.XMLStreamConstants.START_ELEMENT;

			String localName = in.getLocalName();
			readFieldXmlElement(in, localName);
		}
	}

	/** Parses the given attribute value and assigns it to the field with the given name. */
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			default: {
				// Skip unknown attribute.
			}
		}
	}

	/** Reads the element under the cursor and assigns its contents to the field with the given name. */
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case R__XML_ATTR: {
				setR(test.subtypes.openworld.base.impl.R_Impl.readR_XmlField(in));
				break;
			}
			case A__XML_ATTR: {
				in.nextTag();
				setA(test.subtypes.openworld.base.impl.A_Impl.readA_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case C_1__XML_ATTR: {
				setC1(test.subtypes.openworld.base.impl.C1_Impl.readC1_XmlField(in));
				break;
			}
			case B__XML_ATTR: {
				in.nextTag();
				setB(test.subtypes.openworld.base.impl.B_Impl.readB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case D__XML_ATTR: {
				setD(test.subtypes.openworld.base.impl.D_Impl.readD_XmlField(in));
				break;
			}
			case S__XML_ATTR: {
				in.nextTag();
				setS(test.subtypes.openworld.base.impl.S_Impl.readS_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case K__XML_ATTR: {
				setK(test.subtypes.openworld.base.impl.K_Impl.readK_XmlField(in));
				break;
			}
			case L__XML_ATTR: {
				setL(test.subtypes.openworld.base.impl.L_Impl.readL_XmlField(in));
				break;
			}
			case M__XML_ATTR: {
				in.nextTag();
				setM(test.subtypes.openworld.base.impl.M_Impl.readM_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(test.subtypes.openworld.base.impl.R_Impl.readR_XmlField(in));
				break;
			}
			case LONE__XML_ATTR: {
				setLone(test.subtypes.openworld.base.impl.Lone_Impl.readLone_XmlField(in));
				break;
			}
			case LONE_LIST__XML_ATTR: {
				internalReadLoneListListXml(in);
				break;
			}
			case R_LIST__XML_ATTR: {
				internalReadRListListXml(in);
				break;
			}
			case A_LIST__XML_ATTR: {
				internalReadAListListXml(in);
				break;
			}
			case C_1_LIST__XML_ATTR: {
				internalReadC1ListListXml(in);
				break;
			}
			case B_LIST__XML_ATTR: {
				internalReadBListListXml(in);
				break;
			}
			case S_LIST__XML_ATTR: {
				internalReadSListListXml(in);
				break;
			}
			case K_LIST__XML_ATTR: {
				internalReadKListListXml(in);
				break;
			}
			case M_LIST__XML_ATTR: {
				internalReadMListListXml(in);
				break;
			}
			default: {
				internalSkipUntilMatchingEndElement(in);
			}
		}
	}

	protected static final void internalSkipUntilMatchingEndElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		int level = 0;
		while (true) {
			switch (in.next()) {
				case javax.xml.stream.XMLStreamConstants.START_ELEMENT: level++; break;
				case javax.xml.stream.XMLStreamConstants.END_ELEMENT: if (level == 0) { return; } else { level--; break; }
			}
		}
	}

	private void internalReadLoneListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addLoneList(test.subtypes.openworld.base.impl.Lone_Impl.readLone_XmlElement(in));
		}
	}

	private void internalReadRListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addRList(test.subtypes.openworld.base.impl.R_Impl.readR_XmlElement(in));
		}
	}

	private void internalReadAListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addAList(test.subtypes.openworld.base.impl.A_Impl.readA_XmlContent(in));
		}
	}

	private void internalReadC1ListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addC1List(test.subtypes.openworld.base.impl.C1_Impl.readC1_XmlElement(in));
		}
	}

	private void internalReadBListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addBList(test.subtypes.openworld.base.impl.B_Impl.readB_XmlContent(in));
		}
	}

	private void internalReadSListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addSList(test.subtypes.openworld.base.impl.S_Impl.readS_XmlContent(in));
		}
	}

	private void internalReadKListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addKList(test.subtypes.openworld.base.impl.K_Impl.readK_XmlElement(in));
		}
	}

	private void internalReadMListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addMList(test.subtypes.openworld.base.impl.M_Impl.readM_XmlContent(in));
		}
	}

}
