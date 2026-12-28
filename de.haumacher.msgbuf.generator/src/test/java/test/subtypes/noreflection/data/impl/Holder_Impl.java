package test.subtypes.noreflection.data.impl;

/**
 * Implementation of {@link test.subtypes.noreflection.data.Holder}.
 */
public class Holder_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.noreflection.data.Holder {

	private test.subtypes.noreflection.data.R _r = null;

	private test.subtypes.noreflection.data.A _a = null;

	private test.subtypes.noreflection.data.C1 _c1 = null;

	private test.subtypes.noreflection.data.B _b = null;

	private test.subtypes.noreflection.data.D _d = null;

	private test.subtypes.noreflection.data.S _s = null;

	private test.subtypes.noreflection.data.K _k = null;

	private test.subtypes.noreflection.data.L _l = null;

	private test.subtypes.noreflection.data.M _m = null;

	private test.subtypes.noreflection.data.R _renamed = null;

	private final java.util.List<test.subtypes.noreflection.data.R> _rList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.A> _aList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.C1> _c1List = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.B> _bList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.S> _sList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.K> _kList = new java.util.ArrayList<>();

	private final java.util.List<test.subtypes.noreflection.data.M> _mList = new java.util.ArrayList<>();

	/**
	 * Creates a {@link Holder_Impl} instance.
	 *
	 * @see test.subtypes.noreflection.data.Holder#create()
	 */
	public Holder_Impl() {
		super();
	}

	@Override
	public final test.subtypes.noreflection.data.R getR() {
		return _r;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setR(test.subtypes.noreflection.data.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.noreflection.data.R value) {
		_r = value;
	}

	@Override
	public final boolean hasR() {
		return _r != null;
	}

	@Override
	public final test.subtypes.noreflection.data.A getA() {
		return _a;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setA(test.subtypes.noreflection.data.A value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(test.subtypes.noreflection.data.A value) {
		_a = value;
	}

	@Override
	public final boolean hasA() {
		return _a != null;
	}

	@Override
	public final test.subtypes.noreflection.data.C1 getC1() {
		return _c1;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setC1(test.subtypes.noreflection.data.C1 value) {
		internalSetC1(value);
		return this;
	}

	/** Internal setter for {@link #getC1()} without chain call utility. */
	protected final void internalSetC1(test.subtypes.noreflection.data.C1 value) {
		_c1 = value;
	}

	@Override
	public final boolean hasC1() {
		return _c1 != null;
	}

	@Override
	public final test.subtypes.noreflection.data.B getB() {
		return _b;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setB(test.subtypes.noreflection.data.B value) {
		internalSetB(value);
		return this;
	}

	/** Internal setter for {@link #getB()} without chain call utility. */
	protected final void internalSetB(test.subtypes.noreflection.data.B value) {
		_b = value;
	}

	@Override
	public final boolean hasB() {
		return _b != null;
	}

	@Override
	public final test.subtypes.noreflection.data.D getD() {
		return _d;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setD(test.subtypes.noreflection.data.D value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(test.subtypes.noreflection.data.D value) {
		_d = value;
	}

	@Override
	public final boolean hasD() {
		return _d != null;
	}

	@Override
	public final test.subtypes.noreflection.data.S getS() {
		return _s;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setS(test.subtypes.noreflection.data.S value) {
		internalSetS(value);
		return this;
	}

	/** Internal setter for {@link #getS()} without chain call utility. */
	protected final void internalSetS(test.subtypes.noreflection.data.S value) {
		_s = value;
	}

	@Override
	public final boolean hasS() {
		return _s != null;
	}

	@Override
	public final test.subtypes.noreflection.data.K getK() {
		return _k;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setK(test.subtypes.noreflection.data.K value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(test.subtypes.noreflection.data.K value) {
		_k = value;
	}

	@Override
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public final test.subtypes.noreflection.data.L getL() {
		return _l;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setL(test.subtypes.noreflection.data.L value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(test.subtypes.noreflection.data.L value) {
		_l = value;
	}

	@Override
	public final boolean hasL() {
		return _l != null;
	}

	@Override
	public final test.subtypes.noreflection.data.M getM() {
		return _m;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setM(test.subtypes.noreflection.data.M value) {
		internalSetM(value);
		return this;
	}

	/** Internal setter for {@link #getM()} without chain call utility. */
	protected final void internalSetM(test.subtypes.noreflection.data.M value) {
		_m = value;
	}

	@Override
	public final boolean hasM() {
		return _m != null;
	}

	@Override
	public final test.subtypes.noreflection.data.R getRenamed() {
		return _renamed;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setRenamed(test.subtypes.noreflection.data.R value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(test.subtypes.noreflection.data.R value) {
		_renamed = value;
	}

	@Override
	public final boolean hasRenamed() {
		return _renamed != null;
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.R> getRList() {
		return _rList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setRList(java.util.List<? extends test.subtypes.noreflection.data.R> value) {
		internalSetRList(value);
		return this;
	}

	/** Internal setter for {@link #getRList()} without chain call utility. */
	protected final void internalSetRList(java.util.List<? extends test.subtypes.noreflection.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'rList' cannot be null.");
		_rList.clear();
		_rList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addRList(test.subtypes.noreflection.data.R value) {
		internalAddRList(value);
		return this;
	}

	/** Implementation of {@link #addRList(test.subtypes.noreflection.data.R)} without chain call utility. */
	protected final void internalAddRList(test.subtypes.noreflection.data.R value) {
		_rList.add(value);
	}

	@Override
	public final void removeRList(test.subtypes.noreflection.data.R value) {
		_rList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.A> getAList() {
		return _aList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setAList(java.util.List<? extends test.subtypes.noreflection.data.A> value) {
		internalSetAList(value);
		return this;
	}

	/** Internal setter for {@link #getAList()} without chain call utility. */
	protected final void internalSetAList(java.util.List<? extends test.subtypes.noreflection.data.A> value) {
		if (value == null) throw new IllegalArgumentException("Property 'aList' cannot be null.");
		_aList.clear();
		_aList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addAList(test.subtypes.noreflection.data.A value) {
		internalAddAList(value);
		return this;
	}

	/** Implementation of {@link #addAList(test.subtypes.noreflection.data.A)} without chain call utility. */
	protected final void internalAddAList(test.subtypes.noreflection.data.A value) {
		_aList.add(value);
	}

	@Override
	public final void removeAList(test.subtypes.noreflection.data.A value) {
		_aList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.C1> getC1List() {
		return _c1List;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setC1List(java.util.List<? extends test.subtypes.noreflection.data.C1> value) {
		internalSetC1List(value);
		return this;
	}

	/** Internal setter for {@link #getC1List()} without chain call utility. */
	protected final void internalSetC1List(java.util.List<? extends test.subtypes.noreflection.data.C1> value) {
		if (value == null) throw new IllegalArgumentException("Property 'c1List' cannot be null.");
		_c1List.clear();
		_c1List.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addC1List(test.subtypes.noreflection.data.C1 value) {
		internalAddC1List(value);
		return this;
	}

	/** Implementation of {@link #addC1List(test.subtypes.noreflection.data.C1)} without chain call utility. */
	protected final void internalAddC1List(test.subtypes.noreflection.data.C1 value) {
		_c1List.add(value);
	}

	@Override
	public final void removeC1List(test.subtypes.noreflection.data.C1 value) {
		_c1List.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.B> getBList() {
		return _bList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setBList(java.util.List<? extends test.subtypes.noreflection.data.B> value) {
		internalSetBList(value);
		return this;
	}

	/** Internal setter for {@link #getBList()} without chain call utility. */
	protected final void internalSetBList(java.util.List<? extends test.subtypes.noreflection.data.B> value) {
		if (value == null) throw new IllegalArgumentException("Property 'bList' cannot be null.");
		_bList.clear();
		_bList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addBList(test.subtypes.noreflection.data.B value) {
		internalAddBList(value);
		return this;
	}

	/** Implementation of {@link #addBList(test.subtypes.noreflection.data.B)} without chain call utility. */
	protected final void internalAddBList(test.subtypes.noreflection.data.B value) {
		_bList.add(value);
	}

	@Override
	public final void removeBList(test.subtypes.noreflection.data.B value) {
		_bList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.S> getSList() {
		return _sList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setSList(java.util.List<? extends test.subtypes.noreflection.data.S> value) {
		internalSetSList(value);
		return this;
	}

	/** Internal setter for {@link #getSList()} without chain call utility. */
	protected final void internalSetSList(java.util.List<? extends test.subtypes.noreflection.data.S> value) {
		if (value == null) throw new IllegalArgumentException("Property 'sList' cannot be null.");
		_sList.clear();
		_sList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addSList(test.subtypes.noreflection.data.S value) {
		internalAddSList(value);
		return this;
	}

	/** Implementation of {@link #addSList(test.subtypes.noreflection.data.S)} without chain call utility. */
	protected final void internalAddSList(test.subtypes.noreflection.data.S value) {
		_sList.add(value);
	}

	@Override
	public final void removeSList(test.subtypes.noreflection.data.S value) {
		_sList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.K> getKList() {
		return _kList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setKList(java.util.List<? extends test.subtypes.noreflection.data.K> value) {
		internalSetKList(value);
		return this;
	}

	/** Internal setter for {@link #getKList()} without chain call utility. */
	protected final void internalSetKList(java.util.List<? extends test.subtypes.noreflection.data.K> value) {
		if (value == null) throw new IllegalArgumentException("Property 'kList' cannot be null.");
		_kList.clear();
		_kList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addKList(test.subtypes.noreflection.data.K value) {
		internalAddKList(value);
		return this;
	}

	/** Implementation of {@link #addKList(test.subtypes.noreflection.data.K)} without chain call utility. */
	protected final void internalAddKList(test.subtypes.noreflection.data.K value) {
		_kList.add(value);
	}

	@Override
	public final void removeKList(test.subtypes.noreflection.data.K value) {
		_kList.remove(value);
	}

	@Override
	public final java.util.List<test.subtypes.noreflection.data.M> getMList() {
		return _mList;
	}

	@Override
	public test.subtypes.noreflection.data.Holder setMList(java.util.List<? extends test.subtypes.noreflection.data.M> value) {
		internalSetMList(value);
		return this;
	}

	/** Internal setter for {@link #getMList()} without chain call utility. */
	protected final void internalSetMList(java.util.List<? extends test.subtypes.noreflection.data.M> value) {
		if (value == null) throw new IllegalArgumentException("Property 'mList' cannot be null.");
		_mList.clear();
		_mList.addAll(value);
	}

	@Override
	public test.subtypes.noreflection.data.Holder addMList(test.subtypes.noreflection.data.M value) {
		internalAddMList(value);
		return this;
	}

	/** Implementation of {@link #addMList(test.subtypes.noreflection.data.M)} without chain call utility. */
	protected final void internalAddMList(test.subtypes.noreflection.data.M value) {
		_mList.add(value);
	}

	@Override
	public final void removeMList(test.subtypes.noreflection.data.M value) {
		_mList.remove(value);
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
			if (test.subtypes.noreflection.data.R.R__TYPE.equals(getR().jsonType())) {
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
			if (test.subtypes.noreflection.data.C1.C_1__TYPE.equals(getC1().jsonType())) {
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
			if (test.subtypes.noreflection.data.K.K__TYPE.equals(getK().jsonType())) {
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
			if (test.subtypes.noreflection.data.R.R__TYPE.equals(getRenamed().jsonType())) {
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
		for (test.subtypes.noreflection.data.R x : getRList()) {
			if (test.subtypes.noreflection.data.R.R__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.noreflection.data.A x : getAList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(C_1_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noreflection.data.C1 x : getC1List()) {
			if (test.subtypes.noreflection.data.C1.C_1__TYPE.equals(x.jsonType())) {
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
		for (test.subtypes.noreflection.data.B x : getBList()) {
			out.beginArray();
			out.value(x.jsonType());
			x.writeContent(out);
			out.endArray();
		}
		out.endArray();
		out.name(S_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noreflection.data.S x : getSList()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(K_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noreflection.data.K x : getKList()) {
			if (test.subtypes.noreflection.data.K.K__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				x.writeTo(out);
			}
		}
		out.endArray();
		out.name(M_LIST__PROP);
		out.beginArray();
		for (test.subtypes.noreflection.data.M x : getMList()) {
			x.writeTo(out);
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.noreflection.data.R.readR(in)); break;
			case A__PROP: setA(test.subtypes.noreflection.data.A.readA(in)); break;
			case C_1__PROP: setC1(test.subtypes.noreflection.data.C1.readC1(in)); break;
			case B__PROP: setB(test.subtypes.noreflection.data.B.readB(in)); break;
			case D__PROP: setD(test.subtypes.noreflection.data.D.readD(in)); break;
			case S__PROP: setS(test.subtypes.noreflection.data.S.readS(in)); break;
			case K__PROP: setK(test.subtypes.noreflection.data.K.readK(in)); break;
			case L__PROP: setL(test.subtypes.noreflection.data.L.readL(in)); break;
			case M__PROP: setM(test.subtypes.noreflection.data.M.readM(in)); break;
			case RENAMED__PROP: setRenamed(test.subtypes.noreflection.data.R.readR(in)); break;
			case R_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.R.readR(in));
				}
				in.endArray();
				setRList(newValue);
			}
			break;
			case A_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.A> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.A.readA(in));
				}
				in.endArray();
				setAList(newValue);
			}
			break;
			case C_1_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.C1> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.C1.readC1(in));
				}
				in.endArray();
				setC1List(newValue);
			}
			break;
			case B_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.B> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.B.readB(in));
				}
				in.endArray();
				setBList(newValue);
			}
			break;
			case S_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.S> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.S.readS(in));
				}
				in.endArray();
				setSList(newValue);
			}
			break;
			case K_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.K> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.K.readK(in));
				}
				in.endArray();
				setKList(newValue);
			}
			break;
			case M_LIST__PROP: {
				java.util.List<test.subtypes.noreflection.data.M> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noreflection.data.M.readM(in));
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
			test.subtypes.noreflection.data.impl.C1_Impl.writeC1_Content(out, getC1());
		}
		if (hasB()) {
			out.name(B__ID);
			getB().writeTo(out);
		}
		if (hasD()) {
			out.name(D__ID);
			test.subtypes.noreflection.data.impl.D_Impl.writeD_Content(out, getD());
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
			java.util.List<test.subtypes.noreflection.data.R> values = getRList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(A_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.A> values = getAList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.A x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(C_1_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.C1> values = getC1List();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.C1 x : values) {
				test.subtypes.noreflection.data.impl.C1_Impl.writeC1_Content(out, x);
			}
			out.endArray();
		}
		out.name(B_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.B> values = getBList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.B x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(S_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.S> values = getSList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.S x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(K_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.K> values = getKList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.K x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(M_LIST__ID);
		{
			java.util.List<test.subtypes.noreflection.data.M> values = getMList();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noreflection.data.M x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Helper for creating an object of type {@link test.subtypes.noreflection.data.Holder} from a polymorphic composition. */
	public static test.subtypes.noreflection.data.Holder readHolder_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noreflection.data.impl.Holder_Impl result = new Holder_Impl();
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
			case R__ID: setR(test.subtypes.noreflection.data.R.readR(in)); break;
			case A__ID: setA(test.subtypes.noreflection.data.A.readA(in)); break;
			case C_1__ID: setC1(test.subtypes.noreflection.data.C1.readC1(in)); break;
			case B__ID: setB(test.subtypes.noreflection.data.B.readB(in)); break;
			case D__ID: setD(test.subtypes.noreflection.data.D.readD(in)); break;
			case S__ID: setS(test.subtypes.noreflection.data.S.readS(in)); break;
			case K__ID: setK(test.subtypes.noreflection.data.K.readK(in)); break;
			case L__ID: setL(test.subtypes.noreflection.data.L.readL(in)); break;
			case M__ID: setM(test.subtypes.noreflection.data.M.readM(in)); break;
			case RENAMED__ID: setRenamed(test.subtypes.noreflection.data.R.readR(in)); break;
			case R_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addRList(test.subtypes.noreflection.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			case A_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addAList(test.subtypes.noreflection.data.A.readA(in));
				}
				in.endArray();
			}
			break;
			case C_1_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addC1List(test.subtypes.noreflection.data.C1.readC1(in));
				}
				in.endArray();
			}
			break;
			case B_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addBList(test.subtypes.noreflection.data.B.readB(in));
				}
				in.endArray();
			}
			break;
			case S_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addSList(test.subtypes.noreflection.data.S.readS(in));
				}
				in.endArray();
			}
			break;
			case K_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addKList(test.subtypes.noreflection.data.K.readK(in));
				}
				in.endArray();
			}
			break;
			case M_LIST__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addMList(test.subtypes.noreflection.data.M.readM(in));
				}
				in.endArray();
			}
			break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.noreflection.data.Holder} type. */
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
			if (test.subtypes.noreflection.data.impl.R_Impl.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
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
			if (test.subtypes.noreflection.data.impl.C1_Impl.C_1__XML_ELEMENT.equals(getC1().getXmlTagName())) {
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
			if (test.subtypes.noreflection.data.impl.K_Impl.K__XML_ELEMENT.equals(getK().getXmlTagName())) {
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
			if (test.subtypes.noreflection.data.impl.R_Impl.R__XML_ELEMENT.equals(getRenamed().getXmlTagName())) {
				getRenamed().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getRenamed().writeTo(out);
			}
			out.writeEndElement();
		}
		out.writeStartElement(R_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.R element : getRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(A_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.A element : getAList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(C_1_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.C1 element : getC1List()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(B_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.B element : getBList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(S_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.S element : getSList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(K_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.K element : getKList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
		out.writeStartElement(M_LIST__XML_ATTR);
		for (test.subtypes.noreflection.data.M element : getMList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.noreflection.data.Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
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
				setR(test.subtypes.noreflection.data.impl.R_Impl.readR_XmlField(in));
				break;
			}
			case A__XML_ATTR: {
				in.nextTag();
				setA(test.subtypes.noreflection.data.impl.A_Impl.readA_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case C_1__XML_ATTR: {
				setC1(test.subtypes.noreflection.data.impl.C1_Impl.readC1_XmlField(in));
				break;
			}
			case B__XML_ATTR: {
				in.nextTag();
				setB(test.subtypes.noreflection.data.impl.B_Impl.readB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case D__XML_ATTR: {
				setD(test.subtypes.noreflection.data.impl.D_Impl.readD_XmlContent(in));
				break;
			}
			case S__XML_ATTR: {
				in.nextTag();
				setS(test.subtypes.noreflection.data.impl.S_Impl.readS_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case K__XML_ATTR: {
				setK(test.subtypes.noreflection.data.impl.K_Impl.readK_XmlField(in));
				break;
			}
			case L__XML_ATTR: {
				setL(test.subtypes.noreflection.data.impl.L_Impl.readL_XmlContent(in));
				break;
			}
			case M__XML_ATTR: {
				in.nextTag();
				setM(test.subtypes.noreflection.data.impl.M_Impl.readM_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(test.subtypes.noreflection.data.impl.R_Impl.readR_XmlField(in));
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

			addRList(test.subtypes.noreflection.data.impl.R_Impl.readR_XmlElement(in));
		}
	}

	private void internalReadAListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addAList(test.subtypes.noreflection.data.impl.A_Impl.readA_XmlContent(in));
		}
	}

	private void internalReadC1ListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addC1List(test.subtypes.noreflection.data.impl.C1_Impl.readC1_XmlElement(in));
		}
	}

	private void internalReadBListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addBList(test.subtypes.noreflection.data.impl.B_Impl.readB_XmlContent(in));
		}
	}

	private void internalReadSListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addSList(test.subtypes.noreflection.data.impl.S_Impl.readS_XmlContent(in));
		}
	}

	private void internalReadKListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addKList(test.subtypes.noreflection.data.impl.K_Impl.readK_XmlElement(in));
		}
	}

	private void internalReadMListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addMList(test.subtypes.noreflection.data.impl.M_Impl.readM_XmlContent(in));
		}
	}

}
