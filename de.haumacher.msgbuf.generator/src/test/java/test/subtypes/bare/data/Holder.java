package test.subtypes.bare.data;

/**
 * Fields of all types of both hierarchies.
 */
public class Holder extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.bare.data.Holder} instance.
	 */
	public static test.subtypes.bare.data.Holder create() {
		return new test.subtypes.bare.data.Holder();
	}

	/** Identifier for the {@link test.subtypes.bare.data.Holder} type in JSON format. */
	public static final String HOLDER__TYPE = "Holder";

	/** @see #getR() */
	private static final String R__PROP = "r";

	/** @see #getA() */
	private static final String A__PROP = "a";

	/** @see #getC1() */
	private static final String C_1__PROP = "c1";

	/** @see #getB() */
	private static final String B__PROP = "b";

	/** @see #getD() */
	private static final String D__PROP = "d";

	/** @see #getS() */
	private static final String S__PROP = "s";

	/** @see #getK() */
	private static final String K__PROP = "k";

	/** @see #getL() */
	private static final String L__PROP = "l";

	/** @see #getM() */
	private static final String M__PROP = "m";

	/** @see #getRenamed() */
	private static final String RENAMED__PROP = "renamed";

	/** @see #getRList() */
	private static final String R_LIST__PROP = "rList";

	/** @see #getAList() */
	private static final String A_LIST__PROP = "aList";

	/** @see #getC1List() */
	private static final String C_1_LIST__PROP = "c1List";

	/** @see #getBList() */
	private static final String B_LIST__PROP = "bList";

	/** @see #getSList() */
	private static final String S_LIST__PROP = "sList";

	/** @see #getKList() */
	private static final String K_LIST__PROP = "kList";

	/** @see #getMList() */
	private static final String M_LIST__PROP = "mList";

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

	private test.subtypes.bare.data.R _r = null;

	private test.subtypes.bare.data.A _a = null;

	private test.subtypes.bare.data.C1 _c1 = null;

	private test.subtypes.bare.data.B _b = null;

	private test.subtypes.bare.data.D _d = null;

	private test.subtypes.bare.data.S _s = null;

	private test.subtypes.bare.data.K _k = null;

	private test.subtypes.bare.data.L _l = null;

	private test.subtypes.bare.data.M _m = null;

	private test.subtypes.bare.data.R _renamed = null;

	private final java.util.List<test.subtypes.bare.data.R> _rList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.A> _aList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.C1> _c1List = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.B> _bList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.S> _sList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.K> _kList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.bare.data.M> _mList = new java.util.ArrayList<>();

	/**
	 * Creates a {@link Holder} instance.
	 *
	 * @see test.subtypes.bare.data.Holder#create()
	 */
	protected Holder() {
		super();
	}

	public final test.subtypes.bare.data.R getR() {
		return _r;
	}

	/**
	 * @see #getR()
	 */
	public test.subtypes.bare.data.Holder setR(test.subtypes.bare.data.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.bare.data.R value) {
		_r = value;
	}

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	public final boolean hasR() {
		return _r != null;
	}

	public final test.subtypes.bare.data.A getA() {
		return _a;
	}

	/**
	 * @see #getA()
	 */
	public test.subtypes.bare.data.Holder setA(test.subtypes.bare.data.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.bare.data.A value) {
		_a = value;
	}

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	public final boolean hasA() {
		return _a != null;
	}

	public final test.subtypes.bare.data.C1 getC1() {
		return _c1;
	}

	/**
	 * @see #getC1()
	 */
	public test.subtypes.bare.data.Holder setC1(test.subtypes.bare.data.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.bare.data.C1 value) {
		_c1 = value;
	}

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	public final boolean hasC1() {
		return _c1 != null;
	}

	public final test.subtypes.bare.data.B getB() {
		return _b;
	}

	/**
	 * @see #getB()
	 */
	public test.subtypes.bare.data.Holder setB(test.subtypes.bare.data.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.bare.data.B value) {
		_b = value;
	}

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	public final boolean hasB() {
		return _b != null;
	}

	public final test.subtypes.bare.data.D getD() {
		return _d;
	}

	/**
	 * @see #getD()
	 */
	public test.subtypes.bare.data.Holder setD(test.subtypes.bare.data.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.bare.data.D value) {
		_d = value;
	}

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	public final boolean hasD() {
		return _d != null;
	}

	public final test.subtypes.bare.data.S getS() {
		return _s;
	}

	/**
	 * @see #getS()
	 */
	public test.subtypes.bare.data.Holder setS(test.subtypes.bare.data.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.bare.data.S value) {
		_s = value;
	}

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	public final boolean hasS() {
		return _s != null;
	}

	public final test.subtypes.bare.data.K getK() {
		return _k;
	}

	/**
	 * @see #getK()
	 */
	public test.subtypes.bare.data.Holder setK(test.subtypes.bare.data.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.bare.data.K value) {
		_k = value;
	}

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	public final boolean hasK() {
		return _k != null;
	}

	public final test.subtypes.bare.data.L getL() {
		return _l;
	}

	/**
	 * @see #getL()
	 */
	public test.subtypes.bare.data.Holder setL(test.subtypes.bare.data.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.bare.data.L value) {
		_l = value;
	}

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	public final boolean hasL() {
		return _l != null;
	}

	public final test.subtypes.bare.data.M getM() {
		return _m;
	}

	/**
	 * @see #getM()
	 */
	public test.subtypes.bare.data.Holder setM(test.subtypes.bare.data.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.bare.data.M value) {
		_m = value;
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
	public final test.subtypes.bare.data.R getRenamed() {
		return _renamed;
	}

	/**
	 * @see #getRenamed()
	 */
	public test.subtypes.bare.data.Holder setRenamed(test.subtypes.bare.data.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.bare.data.R value) {
		_renamed = value;
	}

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	public final java.util.List<test.subtypes.bare.data.R> getRList() {
		return _rList;
	}

	/**
	 * @see #getRList()
	 */
	public test.subtypes.bare.data.Holder setRList(java.util.List<? extends test.subtypes.bare.data.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.bare.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	public test.subtypes.bare.data.Holder addRList(test.subtypes.bare.data.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.bare.data.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.bare.data.R value) {
		_rList.add(value);
	}

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	public final void removeRList(test.subtypes.bare.data.R value) {
		_rList.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.A> getAList() {
		return _aList;
	}

	/**
	 * @see #getAList()
	 */
	public test.subtypes.bare.data.Holder setAList(java.util.List<? extends test.subtypes.bare.data.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.bare.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	public test.subtypes.bare.data.Holder addAList(test.subtypes.bare.data.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.bare.data.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.bare.data.A value) {
		_aList.add(value);
	}

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	public final void removeAList(test.subtypes.bare.data.A value) {
		_aList.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.C1> getC1List() {
		return _c1List;
	}

	/**
	 * @see #getC1List()
	 */
	public test.subtypes.bare.data.Holder setC1List(java.util.List<? extends test.subtypes.bare.data.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.bare.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	public test.subtypes.bare.data.Holder addC1List(test.subtypes.bare.data.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.bare.data.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.bare.data.C1 value) {
		_c1List.add(value);
	}

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	public final void removeC1List(test.subtypes.bare.data.C1 value) {
		_c1List.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.B> getBList() {
		return _bList;
	}

	/**
	 * @see #getBList()
	 */
	public test.subtypes.bare.data.Holder setBList(java.util.List<? extends test.subtypes.bare.data.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.bare.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	public test.subtypes.bare.data.Holder addBList(test.subtypes.bare.data.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.bare.data.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.bare.data.B value) {
		_bList.add(value);
	}

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	public final void removeBList(test.subtypes.bare.data.B value) {
		_bList.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.S> getSList() {
		return _sList;
	}

	/**
	 * @see #getSList()
	 */
	public test.subtypes.bare.data.Holder setSList(java.util.List<? extends test.subtypes.bare.data.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.bare.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	public test.subtypes.bare.data.Holder addSList(test.subtypes.bare.data.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.bare.data.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.bare.data.S value) {
		_sList.add(value);
	}

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	public final void removeSList(test.subtypes.bare.data.S value) {
		_sList.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.K> getKList() {
		return _kList;
	}

	/**
	 * @see #getKList()
	 */
	public test.subtypes.bare.data.Holder setKList(java.util.List<? extends test.subtypes.bare.data.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.bare.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	public test.subtypes.bare.data.Holder addKList(test.subtypes.bare.data.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.bare.data.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.bare.data.K value) {
		_kList.add(value);
	}

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	public final void removeKList(test.subtypes.bare.data.K value) {
		_kList.remove(value);
	}

	public final java.util.List<test.subtypes.bare.data.M> getMList() {
		return _mList;
	}

	/**
	 * @see #getMList()
	 */
	public test.subtypes.bare.data.Holder setMList(java.util.List<? extends test.subtypes.bare.data.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.bare.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	public test.subtypes.bare.data.Holder addMList(test.subtypes.bare.data.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.bare.data.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.bare.data.M value) {
		_mList.add(value);
	}

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	public final void removeMList(test.subtypes.bare.data.M value) {
		_mList.remove(value);
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.bare.data.Holder readHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.bare.data.Holder result = new test.subtypes.bare.data.Holder();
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
			if (test.subtypes.bare.data.R.R__TYPE.equals(getR().jsonType())) {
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
			if (test.subtypes.bare.data.C1.C_1__TYPE.equals(getC1().jsonType())) {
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
			if (test.subtypes.bare.data.K.K__TYPE.equals(getK().jsonType())) {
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
			if (test.subtypes.bare.data.R.R__TYPE.equals(getRenamed().jsonType())) {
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
		for (test.subtypes.bare.data.R x : getRList()) {
			if (test.subtypes.bare.data.R.R__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.bare.data.A x : getAList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.bare.data.C1 x : getC1List()) {
			if (test.subtypes.bare.data.C1.C_1__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.bare.data.B x : getBList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.bare.data.S x : getSList()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.bare.data.K x : getKList()) {
			if (test.subtypes.bare.data.K.K__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				x.writeTo(out);
			}
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.bare.data.M x : getMList()) {
			x.writeTo(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.bare.data.R.readR(in)); break;
			case A__PROP: setA(test.subtypes.bare.data.A.readA(in)); break;
			case C_1__PROP: setC1(test.subtypes.bare.data.C1.readC1(in)); break;
			case B__PROP: setB(test.subtypes.bare.data.B.readB(in)); break;
			case D__PROP: setD(test.subtypes.bare.data.D.readD(in)); break;
			case S__PROP: setS(test.subtypes.bare.data.S.readS(in)); break;
			case K__PROP: setK(test.subtypes.bare.data.K.readK(in)); break;
			case L__PROP: setL(test.subtypes.bare.data.L.readL(in)); break;
			case M__PROP: setM(test.subtypes.bare.data.M.readM(in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.bare.data.R.readR(in)); break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.R.readR(in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.A.readA(in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.C1.readC1(in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.B.readB(in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.S.readS(in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.K.readK(in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.bare.data.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.bare.data.M.readM(in));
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
			test.subtypes.bare.data.C1.writeC1_Content(out, getC1());
		}
		if (hasB()) {
			out.name(B__ID);
			getB().writeTo(out);
		}
		if (hasD()) {
			out.name(D__ID);
			test.subtypes.bare.data.D.writeD_Content(out, getD());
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
			java.util.List<test.subtypes.bare.data.R> values = getRList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(A_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.A> values = getAList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.A x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(C_1_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.C1> values = getC1List();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.C1 x : values) {
				test.subtypes.bare.data.C1.writeC1_Content(out, x);
			}
			out.endArray();
		}
		out.name(B_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.B> values = getBList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.B x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(S_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.S> values = getSList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.S x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(K_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.K> values = getKList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.K x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(M_LIST__ID);
		{
			java.util.List<test.subtypes.bare.data.M> values = getMList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.bare.data.M x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.subtypes.bare.data.Holder readHolder(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.bare.data.Holder result = test.subtypes.bare.data.Holder.readHolder_Content(in);
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.bare.data.Holder} from a polymorphic composition. */
	public static test.subtypes.bare.data.Holder readHolder_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.bare.data.Holder result = new Holder();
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
			case R__ID: setR(test.subtypes.bare.data.R.readR(in)); break;
			case A__ID: setA(test.subtypes.bare.data.A.readA(in)); break;
			case C_1__ID: setC1(test.subtypes.bare.data.C1.readC1(in)); break;
			case B__ID: setB(test.subtypes.bare.data.B.readB(in)); break;
			case D__ID: setD(test.subtypes.bare.data.D.readD(in)); break;
			case S__ID: setS(test.subtypes.bare.data.S.readS(in)); break;
			case K__ID: setK(test.subtypes.bare.data.K.readK(in)); break;
			case L__ID: setL(test.subtypes.bare.data.L.readL(in)); break;
			case M__ID: setM(test.subtypes.bare.data.M.readM(in)); break;
			case RENAMED__ID: setRenamed(test.subtypes.bare.data.R.readR(in)); break;
			case R_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addRList(test.subtypes.bare.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			case A_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addAList(test.subtypes.bare.data.A.readA(in));
				}
				in.endArray();
			}
			break;
			case C_1_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addC1List(test.subtypes.bare.data.C1.readC1(in));
				}
				in.endArray();
			}
			break;
			case B_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addBList(test.subtypes.bare.data.B.readB(in));
				}
				in.endArray();
			}
			break;
			case S_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addSList(test.subtypes.bare.data.S.readS(in));
				}
				in.endArray();
			}
			break;
			case K_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addKList(test.subtypes.bare.data.K.readK(in));
				}
				in.endArray();
			}
			break;
			case M_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addMList(test.subtypes.bare.data.M.readM(in));
				}
				in.endArray();
			}
			break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.bare.data.Holder} type. */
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
			if (test.subtypes.bare.data.R.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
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
			if (test.subtypes.bare.data.C1.C_1__XML_ELEMENT.equals(getC1().getXmlTagName())) {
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
			if (test.subtypes.bare.data.K.K__XML_ELEMENT.equals(getK().getXmlTagName())) {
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
			if (test.subtypes.bare.data.R.R__XML_ELEMENT.equals(getRenamed().getXmlTagName())) {
				getRenamed().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getRenamed().writeTo(out);
			}
			out.writeEndElement();
		}
		out.writeStartElement(R_LIST__XML_ATTR);
		for (test.subtypes.bare.data.R element : getRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(A_LIST__XML_ATTR);
		for (test.subtypes.bare.data.A element : getAList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(C_1_LIST__XML_ATTR);
		for (test.subtypes.bare.data.C1 element : getC1List()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(B_LIST__XML_ATTR);
		for (test.subtypes.bare.data.B element : getBList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(S_LIST__XML_ATTR);
		for (test.subtypes.bare.data.S element : getSList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(K_LIST__XML_ATTR);
		for (test.subtypes.bare.data.K element : getKList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(M_LIST__XML_ATTR);
		for (test.subtypes.bare.data.M element : getMList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.bare.data.Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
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
				setR(test.subtypes.bare.data.R.readR_XmlField(in));
				break;
			}
			case A__XML_ATTR: {
				in.nextTag();
				setA(test.subtypes.bare.data.A.readA_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case C_1__XML_ATTR: {
				setC1(test.subtypes.bare.data.C1.readC1_XmlField(in));
				break;
			}
			case B__XML_ATTR: {
				in.nextTag();
				setB(test.subtypes.bare.data.B.readB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case D__XML_ATTR: {
				setD(test.subtypes.bare.data.D.readD_XmlContent(in));
				break;
			}
			case S__XML_ATTR: {
				in.nextTag();
				setS(test.subtypes.bare.data.S.readS_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case K__XML_ATTR: {
				setK(test.subtypes.bare.data.K.readK_XmlField(in));
				break;
			}
			case L__XML_ATTR: {
				setL(test.subtypes.bare.data.L.readL_XmlContent(in));
				break;
			}
			case M__XML_ATTR: {
				in.nextTag();
				setM(test.subtypes.bare.data.M.readM_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(test.subtypes.bare.data.R.readR_XmlField(in));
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

			addRList(test.subtypes.bare.data.R.readR_XmlElement(in));
		}
	}

	private void internalReadAListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addAList(test.subtypes.bare.data.A.readA_XmlContent(in));
		}
	}

	private void internalReadC1ListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addC1List(test.subtypes.bare.data.C1.readC1_XmlElement(in));
		}
	}

	private void internalReadBListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addBList(test.subtypes.bare.data.B.readB_XmlContent(in));
		}
	}

	private void internalReadSListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addSList(test.subtypes.bare.data.S.readS_XmlContent(in));
		}
	}

	private void internalReadKListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addKList(test.subtypes.bare.data.K.readK_XmlElement(in));
		}
	}

	private void internalReadMListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addMList(test.subtypes.bare.data.M.readM_XmlContent(in));
		}
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.bare.data.Holder.readHolder_XmlContent(in);
	}

}
