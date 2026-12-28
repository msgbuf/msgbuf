package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.Holder}.
 */
public class Holder_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.noxml.data.Holder {

	private test.subtypes.noxml.data.R _r = null;

	private test.subtypes.noxml.data.A _a = null;

	private test.subtypes.noxml.data.C1 _c1 = null;

	private test.subtypes.noxml.data.B _b = null;

	private test.subtypes.noxml.data.D _d = null;

	private test.subtypes.noxml.data.S _s = null;

	private test.subtypes.noxml.data.K _k = null;

	private test.subtypes.noxml.data.L _l = null;

	private test.subtypes.noxml.data.M _m = null;

	private test.subtypes.noxml.data.R _renamed = null;

	private final java.util.List<test.subtypes.noxml.data.R> _rList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.R element) {
			_listener.beforeAdd(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.R element) {
			_listener.afterRemove(Holder_Impl.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, R_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.A> _aList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.A>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.A element) {
			_listener.beforeAdd(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.A element) {
			_listener.afterRemove(Holder_Impl.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, A_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.C1> _c1List = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.C1>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.C1 element) {
			_listener.beforeAdd(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.C1 element) {
			_listener.afterRemove(Holder_Impl.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, C_1_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.B> _bList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.B>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.B element) {
			_listener.beforeAdd(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.B element) {
			_listener.afterRemove(Holder_Impl.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, B_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.S> _sList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.S>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.S element) {
			_listener.beforeAdd(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.S element) {
			_listener.afterRemove(Holder_Impl.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, S_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.K> _kList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.K>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.K element) {
			_listener.beforeAdd(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.K element) {
			_listener.afterRemove(Holder_Impl.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder_Impl.this, K_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.noxml.data.M> _mList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.M>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.M element) {
			_listener.beforeAdd(Holder_Impl.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.M element) {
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
	 * @see test.subtypes.noxml.data.Holder#create()
	 */
	public Holder_Impl() {
		super();
	}

	@Override
	public final test.subtypes.noxml.data.R getR() {
		return _r;
	}

	@Override
	public test.subtypes.noxml.data.Holder setR(test.subtypes.noxml.data.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.noxml.data.R value) {
		_listener.beforeSet(this, R__PROP, value);
		_r = value;
		_listener.afterChanged(this, R__PROP);
	}

	@Override
	public final boolean hasR() {
		return _r != null;
	}

	@Override
	public final test.subtypes.noxml.data.A getA() {
		return _a;
	}

	@Override
	public test.subtypes.noxml.data.Holder setA(test.subtypes.noxml.data.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.noxml.data.A value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	@Override
	public final boolean hasA() {
		return _a != null;
	}

	@Override
	public final test.subtypes.noxml.data.C1 getC1() {
		return _c1;
	}

	@Override
	public test.subtypes.noxml.data.Holder setC1(test.subtypes.noxml.data.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.noxml.data.C1 value) {
		_listener.beforeSet(this, C_1__PROP, value);
		_c1 = value;
		_listener.afterChanged(this, C_1__PROP);
	}

	@Override
	public final boolean hasC1() {
		return _c1 != null;
	}

	@Override
	public final test.subtypes.noxml.data.B getB() {
		return _b;
	}

	@Override
	public test.subtypes.noxml.data.Holder setB(test.subtypes.noxml.data.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.noxml.data.B value) {
		_listener.beforeSet(this, B__PROP, value);
		_b = value;
		_listener.afterChanged(this, B__PROP);
	}

	@Override
	public final boolean hasB() {
		return _b != null;
	}

	@Override
	public final test.subtypes.noxml.data.D getD() {
		return _d;
	}

	@Override
	public test.subtypes.noxml.data.Holder setD(test.subtypes.noxml.data.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.noxml.data.D value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public final boolean hasD() {
		return _d != null;
	}

	@Override
	public final test.subtypes.noxml.data.S getS() {
		return _s;
	}

	@Override
	public test.subtypes.noxml.data.Holder setS(test.subtypes.noxml.data.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.noxml.data.S value) {
		_listener.beforeSet(this, S__PROP, value);
		_s = value;
		_listener.afterChanged(this, S__PROP);
	}

	@Override
	public final boolean hasS() {
		return _s != null;
	}

	@Override
	public final test.subtypes.noxml.data.K getK() {
		return _k;
	}

	@Override
	public test.subtypes.noxml.data.Holder setK(test.subtypes.noxml.data.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.noxml.data.K value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	@Override
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public final test.subtypes.noxml.data.L getL() {
		return _l;
	}

	@Override
	public test.subtypes.noxml.data.Holder setL(test.subtypes.noxml.data.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.noxml.data.L value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	@Override
	public final boolean hasL() {
		return _l != null;
	}

	@Override
	public final test.subtypes.noxml.data.M getM() {
		return _m;
	}

	@Override
	public test.subtypes.noxml.data.Holder setM(test.subtypes.noxml.data.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.noxml.data.M value) {
		_listener.beforeSet(this, M__PROP, value);
		_m = value;
		_listener.afterChanged(this, M__PROP);
	}

	@Override
	public final boolean hasM() {
		return _m != null;
	}

	@Override
	public final test.subtypes.noxml.data.R getRenamed() {
		return _renamed;
	}

	@Override
	public test.subtypes.noxml.data.Holder setRenamed(test.subtypes.noxml.data.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.noxml.data.R value) {
		_listener.beforeSet(this, RENAMED__PROP, value);
		_renamed = value;
		_listener.afterChanged(this, RENAMED__PROP);
	}

	@Override
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.R> getRList() {
		return _rList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setRList(java.util.List<? extends test.subtypes.noxml.data.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.noxml.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addRList(test.subtypes.noxml.data.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.noxml.data.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.noxml.data.R value) {
		_rList.add(value);
	}

	@Override
	public final void removeRList(test.subtypes.noxml.data.R value) {
		_rList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.A> getAList() {
		return _aList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setAList(java.util.List<? extends test.subtypes.noxml.data.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.noxml.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addAList(test.subtypes.noxml.data.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.noxml.data.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.noxml.data.A value) {
		_aList.add(value);
	}

	@Override
	public final void removeAList(test.subtypes.noxml.data.A value) {
		_aList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.C1> getC1List() {
		return _c1List;
	}

	@Override
	public test.subtypes.noxml.data.Holder setC1List(java.util.List<? extends test.subtypes.noxml.data.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.noxml.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addC1List(test.subtypes.noxml.data.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.noxml.data.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.noxml.data.C1 value) {
		_c1List.add(value);
	}

	@Override
	public final void removeC1List(test.subtypes.noxml.data.C1 value) {
		_c1List.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.B> getBList() {
		return _bList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setBList(java.util.List<? extends test.subtypes.noxml.data.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.noxml.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addBList(test.subtypes.noxml.data.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.noxml.data.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.noxml.data.B value) {
		_bList.add(value);
	}

	@Override
	public final void removeBList(test.subtypes.noxml.data.B value) {
		_bList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.S> getSList() {
		return _sList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setSList(java.util.List<? extends test.subtypes.noxml.data.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.noxml.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addSList(test.subtypes.noxml.data.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.noxml.data.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.noxml.data.S value) {
		_sList.add(value);
	}

	@Override
	public final void removeSList(test.subtypes.noxml.data.S value) {
		_sList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.K> getKList() {
		return _kList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setKList(java.util.List<? extends test.subtypes.noxml.data.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.noxml.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addKList(test.subtypes.noxml.data.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.noxml.data.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.noxml.data.K value) {
		_kList.add(value);
	}

	@Override
	public final void removeKList(test.subtypes.noxml.data.K value) {
		_kList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.M> getMList() {
		return _mList;
	}

	@Override
	public test.subtypes.noxml.data.Holder setMList(java.util.List<? extends test.subtypes.noxml.data.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.noxml.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.Holder addMList(test.subtypes.noxml.data.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.noxml.data.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.noxml.data.M value) {
		_mList.add(value);
	}

	@Override
	public final void removeMList(test.subtypes.noxml.data.M value) {
		_mList.remove(value);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.noxml.data.Holder registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.noxml.data.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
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
			default: return test.subtypes.noxml.data.Holder.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R__PROP: internalSetR((test.subtypes.noxml.data.R) value); break;
			case A__PROP: internalSetA((test.subtypes.noxml.data.A) value); break;
			case C_1__PROP: internalSetC1((test.subtypes.noxml.data.C1) value); break;
			case B__PROP: internalSetB((test.subtypes.noxml.data.B) value); break;
			case D__PROP: internalSetD((test.subtypes.noxml.data.D) value); break;
			case S__PROP: internalSetS((test.subtypes.noxml.data.S) value); break;
			case K__PROP: internalSetK((test.subtypes.noxml.data.K) value); break;
			case L__PROP: internalSetL((test.subtypes.noxml.data.L) value); break;
			case M__PROP: internalSetM((test.subtypes.noxml.data.M) value); break;
			case RENAMED__PROP: internalSetRenamed((test.subtypes.noxml.data.R) value); break;
			case R_LIST__PROP: internalSetRList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.R.class, value)); break;
			case A_LIST__PROP: internalSetAList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.A.class, value)); break;
			case C_1_LIST__PROP: internalSetC1List(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.C1.class, value)); break;
			case B_LIST__PROP: internalSetBList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.B.class, value)); break;
			case S_LIST__PROP: internalSetSList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.S.class, value)); break;
			case K_LIST__PROP: internalSetKList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.K.class, value)); break;
			case M_LIST__PROP: internalSetMList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.M.class, value)); break;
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
			if (test.subtypes.noxml.data.R.R__TYPE.equals(getR().jsonType())) {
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
			if (test.subtypes.noxml.data.C1.C_1__TYPE.equals(getC1().jsonType())) {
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
			getD().writeContent(out);
		}
		if (hasS()) {
			out.name(S__PROP);
			getS().writeTo(out);
		}
		if (hasK()) {
			out.name(K__PROP);
			if (test.subtypes.noxml.data.K.K__TYPE.equals(getK().jsonType())) {
				getK().writeContent(out);
			} else {
				getK().writeTo(out);
			}
		}
		if (hasL()) {
			out.name(L__PROP);
			getL().writeContent(out);
		}
		if (hasM()) {
			out.name(M__PROP);
			getM().writeTo(out);
		}
		if (hasRenamed()) {
			out.name(RENAMED__PROP);
			if (test.subtypes.noxml.data.R.R__TYPE.equals(getRenamed().jsonType())) {
				getRenamed().writeTo(out);
			} else {
				out.beginArray();
				out.value(getRenamed().jsonType());
				getRenamed().writeContent(out);
				out.endArray();
			}
		}
		out.name(R_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.R x : getRList()) {
			if (test.subtypes.noxml.data.R.R__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.noxml.data.A x : getAList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.C1 x : getC1List()) {
			if (test.subtypes.noxml.data.C1.C_1__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.noxml.data.B x : getBList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.S x : getSList()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.K x : getKList()) {
			if (test.subtypes.noxml.data.K.K__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				x.writeTo(out);
			}
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.M x : getMList()) {
			x.writeTo(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.noxml.data.R.readR(in)); break;
			case A__PROP: setA(test.subtypes.noxml.data.A.readA(in)); break;
			case C_1__PROP: setC1(test.subtypes.noxml.data.C1.readC1(in)); break;
			case B__PROP: setB(test.subtypes.noxml.data.B.readB(in)); break;
			case D__PROP: setD(test.subtypes.noxml.data.D.readD(in)); break;
			case S__PROP: setS(test.subtypes.noxml.data.S.readS(in)); break;
			case K__PROP: setK(test.subtypes.noxml.data.K.readK(in)); break;
			case L__PROP: setL(test.subtypes.noxml.data.L.readL(in)); break;
			case M__PROP: setM(test.subtypes.noxml.data.M.readM(in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.noxml.data.R.readR(in)); break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.R.readR(in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.A.readA(in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.C1.readC1(in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.B.readB(in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.S.readS(in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.K.readK(in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.noxml.data.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.M.readM(in));
				}
				in.endArray();
				setMList(newValue);
			}
			break;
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
		if (hasR()) {
			out.name(R__ID);
			getR().writeTo(out);
		}
		if (hasA()) {
			out.name(A__ID);
			getA().writeTo(out);
		}
		if (hasC1()) {
			out.name(C_1__ID);
			test.subtypes.noxml.data.impl.C1_Impl.writeC1_Content(out, getC1());
		}
		if (hasB()) {
			out.name(B__ID);
			getB().writeTo(out);
		}
		if (hasD()) {
			out.name(D__ID);
			test.subtypes.noxml.data.impl.D_Impl.writeD_Content(out, getD());
		}
		if (hasS()) {
			out.name(S__ID);
			getS().writeTo(out);
		}
		if (hasK()) {
			out.name(K__ID);
			getK().writeTo(out);
		}
		if (hasL()) {
			out.name(L__ID);
			getL().writeTo(out);
		}
		if (hasM()) {
			out.name(M__ID);
			getM().writeTo(out);
		}
		if (hasRenamed()) {
			out.name(RENAMED__ID);
			getRenamed().writeTo(out);
		}
		out.name(R_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.R> values = getRList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(A_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.A> values = getAList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.A x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(C_1_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.C1> values = getC1List();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.C1 x : values) {
				test.subtypes.noxml.data.impl.C1_Impl.writeC1_Content(out, x);
			}
			out.endArray();
		}
		out.name(B_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.B> values = getBList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.B x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(S_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.S> values = getSList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.S x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(K_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.K> values = getKList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.K x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(M_LIST__ID);
		{
			java.util.List<test.subtypes.noxml.data.M> values = getMList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.M x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.Holder} from a polymorphic composition. */
	public static test.subtypes.noxml.data.Holder readHolder_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.Holder_Impl result = new Holder_Impl();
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
			case R__ID: setR(test.subtypes.noxml.data.R.readR(in)); break;
			case A__ID: setA(test.subtypes.noxml.data.A.readA(in)); break;
			case C_1__ID: setC1(test.subtypes.noxml.data.C1.readC1(in)); break;
			case B__ID: setB(test.subtypes.noxml.data.B.readB(in)); break;
			case D__ID: setD(test.subtypes.noxml.data.D.readD(in)); break;
			case S__ID: setS(test.subtypes.noxml.data.S.readS(in)); break;
			case K__ID: setK(test.subtypes.noxml.data.K.readK(in)); break;
			case L__ID: setL(test.subtypes.noxml.data.L.readL(in)); break;
			case M__ID: setM(test.subtypes.noxml.data.M.readM(in)); break;
			case RENAMED__ID: setRenamed(test.subtypes.noxml.data.R.readR(in)); break;
			case R_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addRList(test.subtypes.noxml.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			case A_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addAList(test.subtypes.noxml.data.A.readA(in));
				}
				in.endArray();
			}
			break;
			case C_1_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addC1List(test.subtypes.noxml.data.C1.readC1(in));
				}
				in.endArray();
			}
			break;
			case B_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addBList(test.subtypes.noxml.data.B.readB(in));
				}
				in.endArray();
			}
			break;
			case S_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addSList(test.subtypes.noxml.data.S.readS(in));
				}
				in.endArray();
			}
			break;
			case K_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addKList(test.subtypes.noxml.data.K.readK(in));
				}
				in.endArray();
			}
			break;
			case M_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addMList(test.subtypes.noxml.data.M.readM(in));
				}
				in.endArray();
			}
			break;
			default: in.skipValue(); 
		}
	}

}
