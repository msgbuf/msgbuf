package test.subtypes.nointerfaces.data;

/**
 * Fields of all types of both hierarchies.
 */
public class Holder extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.nointerfaces.data.Holder} instance.
	 */
	public static test.subtypes.nointerfaces.data.Holder create() {
		return new test.subtypes.nointerfaces.data.Holder();
	}

	/** Identifier for the {@link test.subtypes.nointerfaces.data.Holder} type in JSON format. */
	public static final String HOLDER__TYPE = "Holder";

	/** @see #getR() */
	public static final String R__PROP = "r";

	/** @see #getA() */
	public static final String A__PROP = "a";

	/** @see #getC1() */
	public static final String C_1__PROP = "c1";

	/** @see #getB() */
	public static final String B__PROP = "b";

	/** @see #getD() */
	public static final String D__PROP = "d";

	/** @see #getS() */
	public static final String S__PROP = "s";

	/** @see #getK() */
	public static final String K__PROP = "k";

	/** @see #getL() */
	public static final String L__PROP = "l";

	/** @see #getM() */
	public static final String M__PROP = "m";

	/** @see #getRenamed() */
	public static final String RENAMED__PROP = "renamed";

	/** @see #getRList() */
	public static final String R_LIST__PROP = "rList";

	/** @see #getAList() */
	public static final String A_LIST__PROP = "aList";

	/** @see #getC1List() */
	public static final String C_1_LIST__PROP = "c1List";

	/** @see #getBList() */
	public static final String B_LIST__PROP = "bList";

	/** @see #getSList() */
	public static final String S_LIST__PROP = "sList";

	/** @see #getKList() */
	public static final String K_LIST__PROP = "kList";

	/** @see #getMList() */
	public static final String M_LIST__PROP = "mList";

	/** Identifier for the property {@link #getR()} in binary format. */
	static final int R__ID = 1;

	/** Identifier for the property {@link #getA()} in binary format. */
	static final int A__ID = 2;

	/** Identifier for the property {@link #getC1()} in binary format. */
	static final int C_1__ID = 3;

	/** Identifier for the property {@link #getB()} in binary format. */
	static final int B__ID = 4;

	/** Identifier for the property {@link #getD()} in binary format. */
	static final int D__ID = 5;

	/** Identifier for the property {@link #getS()} in binary format. */
	static final int S__ID = 6;

	/** Identifier for the property {@link #getK()} in binary format. */
	static final int K__ID = 7;

	/** Identifier for the property {@link #getL()} in binary format. */
	static final int L__ID = 8;

	/** Identifier for the property {@link #getM()} in binary format. */
	static final int M__ID = 9;

	/** Identifier for the property {@link #getRenamed()} in binary format. */
	static final int RENAMED__ID = 10;

	/** Identifier for the property {@link #getRList()} in binary format. */
	static final int R_LIST__ID = 11;

	/** Identifier for the property {@link #getAList()} in binary format. */
	static final int A_LIST__ID = 12;

	/** Identifier for the property {@link #getC1List()} in binary format. */
	static final int C_1_LIST__ID = 13;

	/** Identifier for the property {@link #getBList()} in binary format. */
	static final int B_LIST__ID = 14;

	/** Identifier for the property {@link #getSList()} in binary format. */
	static final int S_LIST__ID = 15;

	/** Identifier for the property {@link #getKList()} in binary format. */
	static final int K_LIST__ID = 16;

	/** Identifier for the property {@link #getMList()} in binary format. */
	static final int M_LIST__ID = 17;

	private test.subtypes.nointerfaces.data.R _r = null;

	private test.subtypes.nointerfaces.data.A _a = null;

	private test.subtypes.nointerfaces.data.C1 _c1 = null;

	private test.subtypes.nointerfaces.data.B _b = null;

	private test.subtypes.nointerfaces.data.D _d = null;

	private test.subtypes.nointerfaces.data.S _s = null;

	private test.subtypes.nointerfaces.data.K _k = null;

	private test.subtypes.nointerfaces.data.L _l = null;

	private test.subtypes.nointerfaces.data.M _m = null;

	private test.subtypes.nointerfaces.data.R _renamed = null;

	private final java.util.List<test.subtypes.nointerfaces.data.R> _rList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.R element) {
			_listener.beforeAdd(Holder.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.R element) {
			_listener.afterRemove(Holder.this, R_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, R_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.A> _aList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.A>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.A element) {
			_listener.beforeAdd(Holder.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.A element) {
			_listener.afterRemove(Holder.this, A_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, A_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.C1> _c1List = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.C1>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.beforeAdd(Holder.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.C1 element) {
			_listener.afterRemove(Holder.this, C_1_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, C_1_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.B> _bList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.B>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.B element) {
			_listener.beforeAdd(Holder.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.B element) {
			_listener.afterRemove(Holder.this, B_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, B_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.S> _sList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.S>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.S element) {
			_listener.beforeAdd(Holder.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.S element) {
			_listener.afterRemove(Holder.this, S_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, S_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.K> _kList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.K>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.K element) {
			_listener.beforeAdd(Holder.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.K element) {
			_listener.afterRemove(Holder.this, K_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, K_LIST__PROP);
		}
	};

	private final java.util.List<test.subtypes.nointerfaces.data.M> _mList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nointerfaces.data.M>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.nointerfaces.data.M element) {
			_listener.beforeAdd(Holder.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.nointerfaces.data.M element) {
			_listener.afterRemove(Holder.this, M_LIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Holder.this, M_LIST__PROP);
		}
	};

	/**
	 * Creates a {@link Holder} instance.
	 *
	 * @see test.subtypes.nointerfaces.data.Holder#create()
	 */
	protected Holder() {
		super();
	}

	public final test.subtypes.nointerfaces.data.R getR() {
		return _r;
	}

	/**
	 * @see #getR()
	 */
	public test.subtypes.nointerfaces.data.Holder setR(test.subtypes.nointerfaces.data.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.nointerfaces.data.R value) {
		_listener.beforeSet(this, R__PROP, value);
		_r = value;
		_listener.afterChanged(this, R__PROP);
	}

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	public final boolean hasR() {
		return _r != null;
	}

	public final test.subtypes.nointerfaces.data.A getA() {
		return _a;
	}

	/**
	 * @see #getA()
	 */
	public test.subtypes.nointerfaces.data.Holder setA(test.subtypes.nointerfaces.data.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.nointerfaces.data.A value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	public final boolean hasA() {
		return _a != null;
	}

	public final test.subtypes.nointerfaces.data.C1 getC1() {
		return _c1;
	}

	/**
	 * @see #getC1()
	 */
	public test.subtypes.nointerfaces.data.Holder setC1(test.subtypes.nointerfaces.data.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.nointerfaces.data.C1 value) {
		_listener.beforeSet(this, C_1__PROP, value);
		_c1 = value;
		_listener.afterChanged(this, C_1__PROP);
	}

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	public final boolean hasC1() {
		return _c1 != null;
	}

	public final test.subtypes.nointerfaces.data.B getB() {
		return _b;
	}

	/**
	 * @see #getB()
	 */
	public test.subtypes.nointerfaces.data.Holder setB(test.subtypes.nointerfaces.data.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.nointerfaces.data.B value) {
		_listener.beforeSet(this, B__PROP, value);
		_b = value;
		_listener.afterChanged(this, B__PROP);
	}

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	public final boolean hasB() {
		return _b != null;
	}

	public final test.subtypes.nointerfaces.data.D getD() {
		return _d;
	}

	/**
	 * @see #getD()
	 */
	public test.subtypes.nointerfaces.data.Holder setD(test.subtypes.nointerfaces.data.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.nointerfaces.data.D value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	public final boolean hasD() {
		return _d != null;
	}

	public final test.subtypes.nointerfaces.data.S getS() {
		return _s;
	}

	/**
	 * @see #getS()
	 */
	public test.subtypes.nointerfaces.data.Holder setS(test.subtypes.nointerfaces.data.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.nointerfaces.data.S value) {
		_listener.beforeSet(this, S__PROP, value);
		_s = value;
		_listener.afterChanged(this, S__PROP);
	}

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	public final boolean hasS() {
		return _s != null;
	}

	public final test.subtypes.nointerfaces.data.K getK() {
		return _k;
	}

	/**
	 * @see #getK()
	 */
	public test.subtypes.nointerfaces.data.Holder setK(test.subtypes.nointerfaces.data.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.nointerfaces.data.K value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	public final boolean hasK() {
		return _k != null;
	}

	public final test.subtypes.nointerfaces.data.L getL() {
		return _l;
	}

	/**
	 * @see #getL()
	 */
	public test.subtypes.nointerfaces.data.Holder setL(test.subtypes.nointerfaces.data.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.nointerfaces.data.L value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	public final boolean hasL() {
		return _l != null;
	}

	public final test.subtypes.nointerfaces.data.M getM() {
		return _m;
	}

	/**
	 * @see #getM()
	 */
	public test.subtypes.nointerfaces.data.Holder setM(test.subtypes.nointerfaces.data.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.nointerfaces.data.M value) {
		_listener.beforeSet(this, M__PROP, value);
		_m = value;
		_listener.afterChanged(this, M__PROP);
	}

	/**
	 * Checks, whether {@link #getM()} has a value.
	 */
	public final boolean hasM() {
		return _m != null;
	}

	/**
	 * A field with the XML name of a subtype of its type.
	 */
	public final test.subtypes.nointerfaces.data.R getRenamed() {
		return _renamed;
	}

	/**
	 * @see #getRenamed()
	 */
	public test.subtypes.nointerfaces.data.Holder setRenamed(test.subtypes.nointerfaces.data.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.nointerfaces.data.R value) {
		_listener.beforeSet(this, RENAMED__PROP, value);
		_renamed = value;
		_listener.afterChanged(this, RENAMED__PROP);
	}

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	public final java.util.List<test.subtypes.nointerfaces.data.R> getRList() {
		return _rList;
	}

	/**
	 * @see #getRList()
	 */
	public test.subtypes.nointerfaces.data.Holder setRList(java.util.List<? extends test.subtypes.nointerfaces.data.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.nointerfaces.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addRList(test.subtypes.nointerfaces.data.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.nointerfaces.data.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.nointerfaces.data.R value) {
		_rList.add(value);
	}

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	public final void removeRList(test.subtypes.nointerfaces.data.R value) {
		_rList.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.A> getAList() {
		return _aList;
	}

	/**
	 * @see #getAList()
	 */
	public test.subtypes.nointerfaces.data.Holder setAList(java.util.List<? extends test.subtypes.nointerfaces.data.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.nointerfaces.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addAList(test.subtypes.nointerfaces.data.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.nointerfaces.data.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.nointerfaces.data.A value) {
		_aList.add(value);
	}

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	public final void removeAList(test.subtypes.nointerfaces.data.A value) {
		_aList.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.C1> getC1List() {
		return _c1List;
	}

	/**
	 * @see #getC1List()
	 */
	public test.subtypes.nointerfaces.data.Holder setC1List(java.util.List<? extends test.subtypes.nointerfaces.data.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.nointerfaces.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addC1List(test.subtypes.nointerfaces.data.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.nointerfaces.data.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.nointerfaces.data.C1 value) {
		_c1List.add(value);
	}

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	public final void removeC1List(test.subtypes.nointerfaces.data.C1 value) {
		_c1List.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.B> getBList() {
		return _bList;
	}

	/**
	 * @see #getBList()
	 */
	public test.subtypes.nointerfaces.data.Holder setBList(java.util.List<? extends test.subtypes.nointerfaces.data.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.nointerfaces.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addBList(test.subtypes.nointerfaces.data.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.nointerfaces.data.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.nointerfaces.data.B value) {
		_bList.add(value);
	}

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	public final void removeBList(test.subtypes.nointerfaces.data.B value) {
		_bList.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.S> getSList() {
		return _sList;
	}

	/**
	 * @see #getSList()
	 */
	public test.subtypes.nointerfaces.data.Holder setSList(java.util.List<? extends test.subtypes.nointerfaces.data.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.nointerfaces.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addSList(test.subtypes.nointerfaces.data.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.nointerfaces.data.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.nointerfaces.data.S value) {
		_sList.add(value);
	}

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	public final void removeSList(test.subtypes.nointerfaces.data.S value) {
		_sList.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.K> getKList() {
		return _kList;
	}

	/**
	 * @see #getKList()
	 */
	public test.subtypes.nointerfaces.data.Holder setKList(java.util.List<? extends test.subtypes.nointerfaces.data.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.nointerfaces.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addKList(test.subtypes.nointerfaces.data.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.nointerfaces.data.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.nointerfaces.data.K value) {
		_kList.add(value);
	}

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	public final void removeKList(test.subtypes.nointerfaces.data.K value) {
		_kList.remove(value);
	}

	public final java.util.List<test.subtypes.nointerfaces.data.M> getMList() {
		return _mList;
	}

	/**
	 * @see #getMList()
	 */
	public test.subtypes.nointerfaces.data.Holder setMList(java.util.List<? extends test.subtypes.nointerfaces.data.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.nointerfaces.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	public test.subtypes.nointerfaces.data.Holder addMList(test.subtypes.nointerfaces.data.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.nointerfaces.data.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.nointerfaces.data.M value) {
		_mList.add(value);
	}

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	public final void removeMList(test.subtypes.nointerfaces.data.M value) {
		_mList.remove(value);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.nointerfaces.data.Holder registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.nointerfaces.data.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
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
			default: return null;
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R__PROP: internalSetR((test.subtypes.nointerfaces.data.R) value); break;
			case A__PROP: internalSetA((test.subtypes.nointerfaces.data.A) value); break;
			case C_1__PROP: internalSetC1((test.subtypes.nointerfaces.data.C1) value); break;
			case B__PROP: internalSetB((test.subtypes.nointerfaces.data.B) value); break;
			case D__PROP: internalSetD((test.subtypes.nointerfaces.data.D) value); break;
			case S__PROP: internalSetS((test.subtypes.nointerfaces.data.S) value); break;
			case K__PROP: internalSetK((test.subtypes.nointerfaces.data.K) value); break;
			case L__PROP: internalSetL((test.subtypes.nointerfaces.data.L) value); break;
			case M__PROP: internalSetM((test.subtypes.nointerfaces.data.M) value); break;
			case RENAMED__PROP: internalSetRenamed((test.subtypes.nointerfaces.data.R) value); break;
			case R_LIST__PROP: internalSetRList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.R.class, value)); break;
			case A_LIST__PROP: internalSetAList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.A.class, value)); break;
			case C_1_LIST__PROP: internalSetC1List(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.C1.class, value)); break;
			case B_LIST__PROP: internalSetBList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.B.class, value)); break;
			case S_LIST__PROP: internalSetSList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.S.class, value)); break;
			case K_LIST__PROP: internalSetKList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.K.class, value)); break;
			case M_LIST__PROP: internalSetMList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nointerfaces.data.M.class, value)); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.Holder readHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.Holder result = new test.subtypes.nointerfaces.data.Holder();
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
		if (hasR()) {
			out.name(R__PROP);
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(getR().jsonType())) {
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
			if (test.subtypes.nointerfaces.data.C1.C_1__TYPE.equals(getC1().jsonType())) {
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
			if (test.subtypes.nointerfaces.data.K.K__TYPE.equals(getK().jsonType())) {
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
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(getRenamed().jsonType())) {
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
		for (test.subtypes.nointerfaces.data.R x : getRList()) {
			if (test.subtypes.nointerfaces.data.R.R__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.nointerfaces.data.A x : getAList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.nointerfaces.data.C1 x : getC1List()) {
			if (test.subtypes.nointerfaces.data.C1.C_1__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.nointerfaces.data.B x : getBList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.nointerfaces.data.S x : getSList()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.nointerfaces.data.K x : getKList()) {
			if (test.subtypes.nointerfaces.data.K.K__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				x.writeTo(out);
			}
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.nointerfaces.data.M x : getMList()) {
			x.writeTo(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.nointerfaces.data.R.readR(in)); break;
			case A__PROP: setA(test.subtypes.nointerfaces.data.A.readA(in)); break;
			case C_1__PROP: setC1(test.subtypes.nointerfaces.data.C1.readC1(in)); break;
			case B__PROP: setB(test.subtypes.nointerfaces.data.B.readB(in)); break;
			case D__PROP: setD(test.subtypes.nointerfaces.data.D.readD(in)); break;
			case S__PROP: setS(test.subtypes.nointerfaces.data.S.readS(in)); break;
			case K__PROP: setK(test.subtypes.nointerfaces.data.K.readK(in)); break;
			case L__PROP: setL(test.subtypes.nointerfaces.data.L.readL(in)); break;
			case M__PROP: setM(test.subtypes.nointerfaces.data.M.readM(in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.nointerfaces.data.R.readR(in)); break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.R.readR(in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.A.readA(in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.C1.readC1(in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.B.readB(in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.S.readS(in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.K.readK(in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.nointerfaces.data.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.nointerfaces.data.M.readM(in));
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
			test.subtypes.nointerfaces.data.C1.writeC1_Content(out, getC1());
		}
		if (hasB()) {
			out.name(B__ID);
			getB().writeTo(out);
		}
		if (hasD()) {
			out.name(D__ID);
			test.subtypes.nointerfaces.data.D.writeD_Content(out, getD());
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
			java.util.List<test.subtypes.nointerfaces.data.R> values = getRList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(A_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.A> values = getAList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.A x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(C_1_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.C1> values = getC1List();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.C1 x : values) {
				test.subtypes.nointerfaces.data.C1.writeC1_Content(out, x);
			}
			out.endArray();
		}
		out.name(B_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.B> values = getBList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.B x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(S_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.S> values = getSList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.S x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(K_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.K> values = getKList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.K x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(M_LIST__ID);
		{
			java.util.List<test.subtypes.nointerfaces.data.M> values = getMList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.nointerfaces.data.M x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.nointerfaces.data.Holder readHolder(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nointerfaces.data.Holder result = test.subtypes.nointerfaces.data.Holder.readHolder_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.nointerfaces.data.Holder} from a polymorphic composition. */
	public static test.subtypes.nointerfaces.data.Holder readHolder_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nointerfaces.data.Holder result = new Holder();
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
			case R__ID: setR(test.subtypes.nointerfaces.data.R.readR(in)); break;
			case A__ID: setA(test.subtypes.nointerfaces.data.A.readA(in)); break;
			case C_1__ID: setC1(test.subtypes.nointerfaces.data.C1.readC1(in)); break;
			case B__ID: setB(test.subtypes.nointerfaces.data.B.readB(in)); break;
			case D__ID: setD(test.subtypes.nointerfaces.data.D.readD(in)); break;
			case S__ID: setS(test.subtypes.nointerfaces.data.S.readS(in)); break;
			case K__ID: setK(test.subtypes.nointerfaces.data.K.readK(in)); break;
			case L__ID: setL(test.subtypes.nointerfaces.data.L.readL(in)); break;
			case M__ID: setM(test.subtypes.nointerfaces.data.M.readM(in)); break;
			case RENAMED__ID: setRenamed(test.subtypes.nointerfaces.data.R.readR(in)); break;
			case R_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addRList(test.subtypes.nointerfaces.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			case A_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addAList(test.subtypes.nointerfaces.data.A.readA(in));
				}
				in.endArray();
			}
			break;
			case C_1_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addC1List(test.subtypes.nointerfaces.data.C1.readC1(in));
				}
				in.endArray();
			}
			break;
			case B_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addBList(test.subtypes.nointerfaces.data.B.readB(in));
				}
				in.endArray();
			}
			break;
			case S_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addSList(test.subtypes.nointerfaces.data.S.readS(in));
				}
				in.endArray();
			}
			break;
			case K_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addKList(test.subtypes.nointerfaces.data.K.readK(in));
				}
				in.endArray();
			}
			break;
			case M_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addMList(test.subtypes.nointerfaces.data.M.readM(in));
				}
				in.endArray();
			}
			break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.nointerfaces.data.Holder} type. */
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
			if (test.subtypes.nointerfaces.data.R.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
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
			if (test.subtypes.nointerfaces.data.C1.C_1__XML_ELEMENT.equals(getC1().getXmlTagName())) {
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
			if (test.subtypes.nointerfaces.data.K.K__XML_ELEMENT.equals(getK().getXmlTagName())) {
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
			if (test.subtypes.nointerfaces.data.R.R__XML_ELEMENT.equals(getRenamed().getXmlTagName())) {
				getRenamed().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getRenamed().writeTo(out);
			}
			out.writeEndElement();
		}
		out.writeStartElement(R_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.R element : getRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(A_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.A element : getAList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(C_1_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.C1 element : getC1List()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(B_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.B element : getBList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(S_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.S element : getSList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(K_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.K element : getKList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(M_LIST__XML_ATTR);
		for (test.subtypes.nointerfaces.data.M element : getMList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.nointerfaces.data.Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Holder result = new Holder();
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
				setR(test.subtypes.nointerfaces.data.R.readR_XmlField(in));
				break;
			}
			case A__XML_ATTR: {
				in.nextTag();
				setA(test.subtypes.nointerfaces.data.A.readA_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case C_1__XML_ATTR: {
				setC1(test.subtypes.nointerfaces.data.C1.readC1_XmlField(in));
				break;
			}
			case B__XML_ATTR: {
				in.nextTag();
				setB(test.subtypes.nointerfaces.data.B.readB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case D__XML_ATTR: {
				setD(test.subtypes.nointerfaces.data.D.readD_XmlContent(in));
				break;
			}
			case S__XML_ATTR: {
				in.nextTag();
				setS(test.subtypes.nointerfaces.data.S.readS_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case K__XML_ATTR: {
				setK(test.subtypes.nointerfaces.data.K.readK_XmlField(in));
				break;
			}
			case L__XML_ATTR: {
				setL(test.subtypes.nointerfaces.data.L.readL_XmlContent(in));
				break;
			}
			case M__XML_ATTR: {
				in.nextTag();
				setM(test.subtypes.nointerfaces.data.M.readM_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(test.subtypes.nointerfaces.data.R.readR_XmlField(in));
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

			addRList(test.subtypes.nointerfaces.data.R.readR_XmlElement(in));
		}
	}

	private void internalReadAListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addAList(test.subtypes.nointerfaces.data.A.readA_XmlContent(in));
		}
	}

	private void internalReadC1ListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addC1List(test.subtypes.nointerfaces.data.C1.readC1_XmlElement(in));
		}
	}

	private void internalReadBListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addBList(test.subtypes.nointerfaces.data.B.readB_XmlContent(in));
		}
	}

	private void internalReadSListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addSList(test.subtypes.nointerfaces.data.S.readS_XmlContent(in));
		}
	}

	private void internalReadKListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addKList(test.subtypes.nointerfaces.data.K.readK_XmlElement(in));
		}
	}

	private void internalReadMListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addMList(test.subtypes.nointerfaces.data.M.readM_XmlContent(in));
		}
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nointerfaces.data.Holder.readHolder_XmlContent(in);
	}

}
