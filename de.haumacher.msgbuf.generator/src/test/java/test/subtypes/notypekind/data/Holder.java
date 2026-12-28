package test.subtypes.notypekind.data;

/**
 * Fields of all types of both hierarchies.
 */
public interface Holder extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.notypekind.data.Holder} instance.
	 */
	static test.subtypes.notypekind.data.Holder create() {
		return new test.subtypes.notypekind.data.impl.Holder_Impl();
	}

	/** Identifier for the {@link test.subtypes.notypekind.data.Holder} type in JSON format. */
	String HOLDER__TYPE = "Holder";

	/** @see #getR() */
	String R__PROP = "r";

	/** @see #getA() */
	String A__PROP = "a";

	/** @see #getC1() */
	String C_1__PROP = "c1";

	/** @see #getB() */
	String B__PROP = "b";

	/** @see #getD() */
	String D__PROP = "d";

	/** @see #getS() */
	String S__PROP = "s";

	/** @see #getK() */
	String K__PROP = "k";

	/** @see #getL() */
	String L__PROP = "l";

	/** @see #getM() */
	String M__PROP = "m";

	/** @see #getRenamed() */
	String RENAMED__PROP = "renamed";

	/** @see #getRList() */
	String R_LIST__PROP = "rList";

	/** @see #getAList() */
	String A_LIST__PROP = "aList";

	/** @see #getC1List() */
	String C_1_LIST__PROP = "c1List";

	/** @see #getBList() */
	String B_LIST__PROP = "bList";

	/** @see #getSList() */
	String S_LIST__PROP = "sList";

	/** @see #getKList() */
	String K_LIST__PROP = "kList";

	/** @see #getMList() */
	String M_LIST__PROP = "mList";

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

	test.subtypes.notypekind.data.R getR();

	/**
	 * @see #getR()
	 */
	test.subtypes.notypekind.data.Holder setR(test.subtypes.notypekind.data.R value);

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	boolean hasR();

	test.subtypes.notypekind.data.A getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.notypekind.data.Holder setA(test.subtypes.notypekind.data.A value);

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	boolean hasA();

	test.subtypes.notypekind.data.C1 getC1();

	/**
	 * @see #getC1()
	 */
	test.subtypes.notypekind.data.Holder setC1(test.subtypes.notypekind.data.C1 value);

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	boolean hasC1();

	test.subtypes.notypekind.data.B getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.notypekind.data.Holder setB(test.subtypes.notypekind.data.B value);

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	boolean hasB();

	test.subtypes.notypekind.data.D getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.notypekind.data.Holder setD(test.subtypes.notypekind.data.D value);

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	boolean hasD();

	test.subtypes.notypekind.data.S getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.notypekind.data.Holder setS(test.subtypes.notypekind.data.S value);

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	boolean hasS();

	test.subtypes.notypekind.data.K getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.notypekind.data.Holder setK(test.subtypes.notypekind.data.K value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	test.subtypes.notypekind.data.L getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.notypekind.data.Holder setL(test.subtypes.notypekind.data.L value);

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	boolean hasL();

	test.subtypes.notypekind.data.M getM();

	/**
	 * @see #getM()
	 */
	test.subtypes.notypekind.data.Holder setM(test.subtypes.notypekind.data.M value);

	/**
	 * Checks, whether {@link #getM()} has a value.
	 */
	boolean hasM();

	/**
	 * A field with the XML name of a subtype of its type.
	 */
	test.subtypes.notypekind.data.R getRenamed();

	/**
	 * @see #getRenamed()
	 */
	test.subtypes.notypekind.data.Holder setRenamed(test.subtypes.notypekind.data.R value);

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	boolean hasRenamed();

	java.util.List<test.subtypes.notypekind.data.R> getRList();

	/**
	 * @see #getRList()
	 */
	test.subtypes.notypekind.data.Holder setRList(java.util.List<? extends test.subtypes.notypekind.data.R> value);

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	test.subtypes.notypekind.data.Holder addRList(test.subtypes.notypekind.data.R value);

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	void removeRList(test.subtypes.notypekind.data.R value);

	java.util.List<test.subtypes.notypekind.data.A> getAList();

	/**
	 * @see #getAList()
	 */
	test.subtypes.notypekind.data.Holder setAList(java.util.List<? extends test.subtypes.notypekind.data.A> value);

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	test.subtypes.notypekind.data.Holder addAList(test.subtypes.notypekind.data.A value);

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	void removeAList(test.subtypes.notypekind.data.A value);

	java.util.List<test.subtypes.notypekind.data.C1> getC1List();

	/**
	 * @see #getC1List()
	 */
	test.subtypes.notypekind.data.Holder setC1List(java.util.List<? extends test.subtypes.notypekind.data.C1> value);

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	test.subtypes.notypekind.data.Holder addC1List(test.subtypes.notypekind.data.C1 value);

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	void removeC1List(test.subtypes.notypekind.data.C1 value);

	java.util.List<test.subtypes.notypekind.data.B> getBList();

	/**
	 * @see #getBList()
	 */
	test.subtypes.notypekind.data.Holder setBList(java.util.List<? extends test.subtypes.notypekind.data.B> value);

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	test.subtypes.notypekind.data.Holder addBList(test.subtypes.notypekind.data.B value);

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	void removeBList(test.subtypes.notypekind.data.B value);

	java.util.List<test.subtypes.notypekind.data.S> getSList();

	/**
	 * @see #getSList()
	 */
	test.subtypes.notypekind.data.Holder setSList(java.util.List<? extends test.subtypes.notypekind.data.S> value);

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	test.subtypes.notypekind.data.Holder addSList(test.subtypes.notypekind.data.S value);

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	void removeSList(test.subtypes.notypekind.data.S value);

	java.util.List<test.subtypes.notypekind.data.K> getKList();

	/**
	 * @see #getKList()
	 */
	test.subtypes.notypekind.data.Holder setKList(java.util.List<? extends test.subtypes.notypekind.data.K> value);

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	test.subtypes.notypekind.data.Holder addKList(test.subtypes.notypekind.data.K value);

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	void removeKList(test.subtypes.notypekind.data.K value);

	java.util.List<test.subtypes.notypekind.data.M> getMList();

	/**
	 * @see #getMList()
	 */
	test.subtypes.notypekind.data.Holder setMList(java.util.List<? extends test.subtypes.notypekind.data.M> value);

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	test.subtypes.notypekind.data.Holder addMList(test.subtypes.notypekind.data.M value);

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	void removeMList(test.subtypes.notypekind.data.M value);

	@Override
	public test.subtypes.notypekind.data.Holder registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.notypekind.data.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.Holder readHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.notypekind.data.impl.Holder_Impl result = new test.subtypes.notypekind.data.impl.Holder_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.notypekind.data.Holder readHolder(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.notypekind.data.Holder result = test.subtypes.notypekind.data.impl.Holder_Impl.readHolder_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.notypekind.data.impl.Holder_Impl.readHolder_XmlContent(in);
	}

}
