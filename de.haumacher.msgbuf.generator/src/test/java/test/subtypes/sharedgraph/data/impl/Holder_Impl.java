package test.subtypes.sharedgraph.data.impl;

/**
 * Implementation of {@link test.subtypes.sharedgraph.data.Holder}.
 */
public class Holder_Impl extends de.haumacher.msgbuf.graph.AbstractSharedGraphNode implements test.subtypes.sharedgraph.data.Holder {

	private test.subtypes.sharedgraph.data.R _r = null;

	private test.subtypes.sharedgraph.data.A _a = null;

	private test.subtypes.sharedgraph.data.C1 _c1 = null;

	private test.subtypes.sharedgraph.data.B _b = null;

	private test.subtypes.sharedgraph.data.D _d = null;

	private test.subtypes.sharedgraph.data.S _s = null;

	private test.subtypes.sharedgraph.data.K _k = null;

	private test.subtypes.sharedgraph.data.L _l = null;

	private test.subtypes.sharedgraph.data.M _m = null;

	private test.subtypes.sharedgraph.data.R _renamed = null;

	private final java.util.List<test.subtypes.sharedgraph.data.R> _rList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.R element) {
			_listener.beforeAdd(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.R element) {
			_listener.afterRemove(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, R_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.A> _aList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.A>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.A element) {
			_listener.beforeAdd(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.A element) {
			_listener.afterRemove(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, A_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.C1> _c1List = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.C1>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.C1 element) {
			_listener.beforeAdd(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.C1 element) {
			_listener.afterRemove(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, C_1_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.B> _bList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.B>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.B element) {
			_listener.beforeAdd(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.B element) {
			_listener.afterRemove(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, B_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.S> _sList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.S>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.S element) {
			_listener.beforeAdd(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.S element) {
			_listener.afterRemove(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, S_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.K> _kList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.K>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.K element) {
			_listener.beforeAdd(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.K element) {
			_listener.afterRemove(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, K_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.sharedgraph.data.M> _mList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.sharedgraph.data.M>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.sharedgraph.data.M element) {
			_listener.beforeAdd(Holder_Impl.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.sharedgraph.data.M element) {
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
	 * @see test.subtypes.sharedgraph.data.Holder#create()
	 */
	public Holder_Impl() {
		super();
	}

	@Override
	public final test.subtypes.sharedgraph.data.R getR() {
		return _r;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setR(test.subtypes.sharedgraph.data.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.sharedgraph.data.R value) {
		_listener.beforeSet(this, R__PROP, value);
		_r = value;
		_listener.afterChanged(this, R__PROP);
	}

	@Override
	public final boolean hasR() {
		return _r != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.A getA() {
		return _a;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setA(test.subtypes.sharedgraph.data.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.sharedgraph.data.A value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	@Override
	public final boolean hasA() {
		return _a != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.C1 getC1() {
		return _c1;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setC1(test.subtypes.sharedgraph.data.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.sharedgraph.data.C1 value) {
		_listener.beforeSet(this, C_1__PROP, value);
		_c1 = value;
		_listener.afterChanged(this, C_1__PROP);
	}

	@Override
	public final boolean hasC1() {
		return _c1 != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.B getB() {
		return _b;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setB(test.subtypes.sharedgraph.data.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.sharedgraph.data.B value) {
		_listener.beforeSet(this, B__PROP, value);
		_b = value;
		_listener.afterChanged(this, B__PROP);
	}

	@Override
	public final boolean hasB() {
		return _b != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.D getD() {
		return _d;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setD(test.subtypes.sharedgraph.data.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.sharedgraph.data.D value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public final boolean hasD() {
		return _d != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.S getS() {
		return _s;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setS(test.subtypes.sharedgraph.data.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.sharedgraph.data.S value) {
		_listener.beforeSet(this, S__PROP, value);
		_s = value;
		_listener.afterChanged(this, S__PROP);
	}

	@Override
	public final boolean hasS() {
		return _s != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.K getK() {
		return _k;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setK(test.subtypes.sharedgraph.data.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.sharedgraph.data.K value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	@Override
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.L getL() {
		return _l;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setL(test.subtypes.sharedgraph.data.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.sharedgraph.data.L value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	@Override
	public final boolean hasL() {
		return _l != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.M getM() {
		return _m;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setM(test.subtypes.sharedgraph.data.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.sharedgraph.data.M value) {
		_listener.beforeSet(this, M__PROP, value);
		_m = value;
		_listener.afterChanged(this, M__PROP);
	}

	@Override
	public final boolean hasM() {
		return _m != null;
	}

	@Override
	public final test.subtypes.sharedgraph.data.R getRenamed() {
		return _renamed;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setRenamed(test.subtypes.sharedgraph.data.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.sharedgraph.data.R value) {
		_listener.beforeSet(this, RENAMED__PROP, value);
		_renamed = value;
		_listener.afterChanged(this, RENAMED__PROP);
	}

	@Override
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.R> getRList() {
		return _rList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setRList(java.util.List<? extends test.subtypes.sharedgraph.data.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.sharedgraph.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addRList(test.subtypes.sharedgraph.data.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.sharedgraph.data.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.sharedgraph.data.R value) {
		_rList.add(value);
	}

	@Override
	public final void removeRList(test.subtypes.sharedgraph.data.R value) {
		_rList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.A> getAList() {
		return _aList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setAList(java.util.List<? extends test.subtypes.sharedgraph.data.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.sharedgraph.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addAList(test.subtypes.sharedgraph.data.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.sharedgraph.data.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.sharedgraph.data.A value) {
		_aList.add(value);
	}

	@Override
	public final void removeAList(test.subtypes.sharedgraph.data.A value) {
		_aList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.C1> getC1List() {
		return _c1List;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setC1List(java.util.List<? extends test.subtypes.sharedgraph.data.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.sharedgraph.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addC1List(test.subtypes.sharedgraph.data.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.sharedgraph.data.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.sharedgraph.data.C1 value) {
		_c1List.add(value);
	}

	@Override
	public final void removeC1List(test.subtypes.sharedgraph.data.C1 value) {
		_c1List.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.B> getBList() {
		return _bList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setBList(java.util.List<? extends test.subtypes.sharedgraph.data.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.sharedgraph.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addBList(test.subtypes.sharedgraph.data.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.sharedgraph.data.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.sharedgraph.data.B value) {
		_bList.add(value);
	}

	@Override
	public final void removeBList(test.subtypes.sharedgraph.data.B value) {
		_bList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.S> getSList() {
		return _sList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setSList(java.util.List<? extends test.subtypes.sharedgraph.data.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.sharedgraph.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addSList(test.subtypes.sharedgraph.data.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.sharedgraph.data.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.sharedgraph.data.S value) {
		_sList.add(value);
	}

	@Override
	public final void removeSList(test.subtypes.sharedgraph.data.S value) {
		_sList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.K> getKList() {
		return _kList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setKList(java.util.List<? extends test.subtypes.sharedgraph.data.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.sharedgraph.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addKList(test.subtypes.sharedgraph.data.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.sharedgraph.data.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.sharedgraph.data.K value) {
		_kList.add(value);
	}

	@Override
	public final void removeKList(test.subtypes.sharedgraph.data.K value) {
		_kList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.sharedgraph.data.M> getMList() {
		return _mList;
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder setMList(java.util.List<? extends test.subtypes.sharedgraph.data.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.sharedgraph.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	@Override
	public test.subtypes.sharedgraph.data.Holder addMList(test.subtypes.sharedgraph.data.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.sharedgraph.data.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.sharedgraph.data.M value) {
		_mList.add(value);
	}

	@Override
	public final void removeMList(test.subtypes.sharedgraph.data.M value) {
		_mList.remove(value);
	}

	@Override
	public String jsonType() {
		return HOLDER__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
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
			R_LIST__PROP, 
			A_LIST__PROP, 
			C_1_LIST__PROP, 
			B_LIST__PROP, 
			S_LIST__PROP, 
			K_LIST__PROP, 
			M_LIST__PROP);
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
			case R_LIST__PROP: return getRList();
			case A_LIST__PROP: return getAList();
			case C_1_LIST__PROP: return getC1List();
			case B_LIST__PROP: return getBList();
			case S_LIST__PROP: return getSList();
			case K_LIST__PROP: return getKList();
			case M_LIST__PROP: return getMList();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R__PROP: internalSetR((test.subtypes.sharedgraph.data.R) value); break;
			case A__PROP: internalSetA((test.subtypes.sharedgraph.data.A) value); break;
			case C_1__PROP: internalSetC1((test.subtypes.sharedgraph.data.C1) value); break;
			case B__PROP: internalSetB((test.subtypes.sharedgraph.data.B) value); break;
			case D__PROP: internalSetD((test.subtypes.sharedgraph.data.D) value); break;
			case S__PROP: internalSetS((test.subtypes.sharedgraph.data.S) value); break;
			case K__PROP: internalSetK((test.subtypes.sharedgraph.data.K) value); break;
			case L__PROP: internalSetL((test.subtypes.sharedgraph.data.L) value); break;
			case M__PROP: internalSetM((test.subtypes.sharedgraph.data.M) value); break;
			case RENAMED__PROP: internalSetRenamed((test.subtypes.sharedgraph.data.R) value); break;
			case R_LIST__PROP: internalSetRList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.R.class, value)); break;
			case A_LIST__PROP: internalSetAList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.A.class, value)); break;
			case C_1_LIST__PROP: internalSetC1List(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.C1.class, value)); break;
			case B_LIST__PROP: internalSetBList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.B.class, value)); break;
			case S_LIST__PROP: internalSetSList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.S.class, value)); break;
			case K_LIST__PROP: internalSetKList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.K.class, value)); break;
			case M_LIST__PROP: internalSetMList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.sharedgraph.data.M.class, value)); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(scope, out);
		if (hasR()) {
			out.name(R__PROP);
			getR().writeTo(scope, out);
		}
		if (hasA()) {
			out.name(A__PROP);
			getA().writeTo(scope, out);
		}
		if (hasC1()) {
			out.name(C_1__PROP);
			getC1().writeTo(scope, out);
		}
		if (hasB()) {
			out.name(B__PROP);
			getB().writeTo(scope, out);
		}
		if (hasD()) {
			out.name(D__PROP);
			getD().writeTo(scope, out);
		}
		if (hasS()) {
			out.name(S__PROP);
			getS().writeTo(scope, out);
		}
		if (hasK()) {
			out.name(K__PROP);
			getK().writeTo(scope, out);
		}
		if (hasL()) {
			out.name(L__PROP);
			getL().writeTo(scope, out);
		}
		if (hasM()) {
			out.name(M__PROP);
			getM().writeTo(scope, out);
		}
		if (hasRenamed()) {
			out.name(RENAMED__PROP);
			getRenamed().writeTo(scope, out);
		}
		out.name(R_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.R x : getRList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(A_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.A x : getAList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.C1 x : getC1List()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(B_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.B x : getBList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.S x : getSList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.K x : getKList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.sharedgraph.data.M x : getMList()) {
			x.writeTo(scope, out);
		}
		out.endArray();
	}

	@Override
	public void writeFieldValue(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonWriter out, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: {
				if (hasR()) {
					getR().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case A__PROP: {
				if (hasA()) {
					getA().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case C_1__PROP: {
				if (hasC1()) {
					getC1().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case B__PROP: {
				if (hasB()) {
					getB().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case D__PROP: {
				if (hasD()) {
					getD().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case S__PROP: {
				if (hasS()) {
					getS().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case K__PROP: {
				if (hasK()) {
					getK().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case L__PROP: {
				if (hasL()) {
					getL().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case M__PROP: {
				if (hasM()) {
					getM().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case RENAMED__PROP: {
				if (hasRenamed()) {
					getRenamed().writeTo(scope, out);
				} else {
					out.nullValue();
				}
				break;
			}
			case R_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.R x : getRList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case A_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.A x : getAList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case C_1_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.C1 x : getC1List()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case B_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.B x : getBList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case S_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.S x : getSList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case K_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.K x : getKList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			case M_LIST__PROP: {
				out.beginArray();
				for (test.subtypes.sharedgraph.data.M x : getMList()) {
					x.writeTo(scope, out);
				}
				out.endArray();
				break;
			}
			default: super.writeFieldValue(scope, out, field);
		}
	}

	@Override
	public void readField(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.sharedgraph.data.R.readR(scope, in)); break;
			case A__PROP: setA(test.subtypes.sharedgraph.data.A.readA(scope, in)); break;
			case C_1__PROP: setC1(test.subtypes.sharedgraph.data.C1.readC1(scope, in)); break;
			case B__PROP: setB(test.subtypes.sharedgraph.data.B.readB(scope, in)); break;
			case D__PROP: setD(test.subtypes.sharedgraph.data.D.readD(scope, in)); break;
			case S__PROP: setS(test.subtypes.sharedgraph.data.S.readS(scope, in)); break;
			case K__PROP: setK(test.subtypes.sharedgraph.data.K.readK(scope, in)); break;
			case L__PROP: setL(test.subtypes.sharedgraph.data.L.readL(scope, in)); break;
			case M__PROP: setM(test.subtypes.sharedgraph.data.M.readM(scope, in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.sharedgraph.data.R.readR(scope, in)); break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.R.readR(scope, in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.A.readA(scope, in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.C1.readC1(scope, in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.B.readB(scope, in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.S.readS(scope, in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.K.readK(scope, in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.sharedgraph.data.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.sharedgraph.data.M.readM(scope, in));
				}
				in.endArray();
				setMList(newValue);
			}
			break;
			default: super.readField(scope, in, field);
		}
	}

	@Override
	public void writeElement(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonWriter out, String field, Object element) throws java.io.IOException {
		switch (field) {
			case R_LIST__PROP: {
				((test.subtypes.sharedgraph.data.R) element).writeTo(scope, out);
				break;
			}
			case A_LIST__PROP: {
				((test.subtypes.sharedgraph.data.A) element).writeTo(scope, out);
				break;
			}
			case C_1_LIST__PROP: {
				((test.subtypes.sharedgraph.data.C1) element).writeTo(scope, out);
				break;
			}
			case B_LIST__PROP: {
				((test.subtypes.sharedgraph.data.B) element).writeTo(scope, out);
				break;
			}
			case S_LIST__PROP: {
				((test.subtypes.sharedgraph.data.S) element).writeTo(scope, out);
				break;
			}
			case K_LIST__PROP: {
				((test.subtypes.sharedgraph.data.K) element).writeTo(scope, out);
				break;
			}
			case M_LIST__PROP: {
				((test.subtypes.sharedgraph.data.M) element).writeTo(scope, out);
				break;
			}
			default: super.writeElement(scope, out, field, element);
		}
	}

	@Override
	public Object readElement(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R_LIST__PROP: {
				return test.subtypes.sharedgraph.data.R.readR(scope, in);
			}
			case A_LIST__PROP: {
				return test.subtypes.sharedgraph.data.A.readA(scope, in);
			}
			case C_1_LIST__PROP: {
				return test.subtypes.sharedgraph.data.C1.readC1(scope, in);
			}
			case B_LIST__PROP: {
				return test.subtypes.sharedgraph.data.B.readB(scope, in);
			}
			case S_LIST__PROP: {
				return test.subtypes.sharedgraph.data.S.readS(scope, in);
			}
			case K_LIST__PROP: {
				return test.subtypes.sharedgraph.data.K.readK(scope, in);
			}
			case M_LIST__PROP: {
				return test.subtypes.sharedgraph.data.M.readM(scope, in);
			}
			default: return super.readElement(scope, in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.sharedgraph.data.Holder} type. */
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
			if (test.subtypes.sharedgraph.data.impl.R_Impl.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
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
			if (test.subtypes.sharedgraph.data.impl.C1_Impl.C_1__XML_ELEMENT.equals(getC1().getXmlTagName())) {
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
			getD().writeContent(out);
			out.writeEndElement();
		}
		if (hasS()) {
			out.writeStartElement(S__XML_ATTR);
			getS().writeTo(out);
			out.writeEndElement();
		}
		if (hasK()) {
			out.writeStartElement(K__XML_ATTR);
			if (test.subtypes.sharedgraph.data.impl.K_Impl.K__XML_ELEMENT.equals(getK().getXmlTagName())) {
				getK().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getK().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasL()) {
			out.writeStartElement(L__XML_ATTR);
			getL().writeContent(out);
			out.writeEndElement();
		}
		if (hasM()) {
			out.writeStartElement(M__XML_ATTR);
			getM().writeTo(out);
			out.writeEndElement();
		}
		if (hasRenamed()) {
			out.writeStartElement(RENAMED__XML_ATTR);
			if (test.subtypes.sharedgraph.data.impl.R_Impl.R__XML_ELEMENT.equals(getRenamed().getXmlTagName())) {
				getRenamed().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getRenamed().writeTo(out);
			}
			out.writeEndElement();
		}
		out.writeStartElement(R_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.R element : getRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(A_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.A element : getAList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(C_1_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.C1 element : getC1List()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(B_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.B element : getBList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(S_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.S element : getSList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(K_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.K element : getKList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(M_LIST__XML_ATTR);
		for (test.subtypes.sharedgraph.data.M element : getMList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.sharedgraph.data.Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder_Impl readHolder_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Holder_Impl result = new Holder_Impl();
		result.readContentXml(in);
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
				setR(test.subtypes.sharedgraph.data.impl.R_Impl.readR_XmlField(in));
				break;
			}
			case A__XML_ATTR: {
				in.nextTag();
				setA(test.subtypes.sharedgraph.data.impl.A_Impl.readA_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case C_1__XML_ATTR: {
				setC1(test.subtypes.sharedgraph.data.impl.C1_Impl.readC1_XmlField(in));
				break;
			}
			case B__XML_ATTR: {
				in.nextTag();
				setB(test.subtypes.sharedgraph.data.impl.B_Impl.readB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case D__XML_ATTR: {
				setD(test.subtypes.sharedgraph.data.impl.D_Impl.readD_XmlContent(in));
				break;
			}
			case S__XML_ATTR: {
				in.nextTag();
				setS(test.subtypes.sharedgraph.data.impl.S_Impl.readS_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case K__XML_ATTR: {
				setK(test.subtypes.sharedgraph.data.impl.K_Impl.readK_XmlField(in));
				break;
			}
			case L__XML_ATTR: {
				setL(test.subtypes.sharedgraph.data.impl.L_Impl.readL_XmlContent(in));
				break;
			}
			case M__XML_ATTR: {
				in.nextTag();
				setM(test.subtypes.sharedgraph.data.impl.M_Impl.readM_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(test.subtypes.sharedgraph.data.impl.R_Impl.readR_XmlField(in));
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

	private void internalReadRListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addRList(test.subtypes.sharedgraph.data.impl.R_Impl.readR_XmlElement(in));
		}
	}

	private void internalReadAListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addAList(test.subtypes.sharedgraph.data.impl.A_Impl.readA_XmlContent(in));
		}
	}

	private void internalReadC1ListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addC1List(test.subtypes.sharedgraph.data.impl.C1_Impl.readC1_XmlElement(in));
		}
	}

	private void internalReadBListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addBList(test.subtypes.sharedgraph.data.impl.B_Impl.readB_XmlContent(in));
		}
	}

	private void internalReadSListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addSList(test.subtypes.sharedgraph.data.impl.S_Impl.readS_XmlContent(in));
		}
	}

	private void internalReadKListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addKList(test.subtypes.sharedgraph.data.impl.K_Impl.readK_XmlElement(in));
		}
	}

	private void internalReadMListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addMList(test.subtypes.sharedgraph.data.impl.M_Impl.readM_XmlContent(in));
		}
	}

}
