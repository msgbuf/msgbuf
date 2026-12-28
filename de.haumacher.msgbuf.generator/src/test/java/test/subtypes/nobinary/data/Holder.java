package test.subtypes.nobinary.data;

/**
 * Fields of all types of both hierarchies.
 */
public interface Holder extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.nobinary.data.Holder} instance.
	 */
	static test.subtypes.nobinary.data.Holder create() {
		return new test.subtypes.nobinary.data.impl.Holder_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.Holder} type in JSON format. */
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

	test.subtypes.nobinary.data.R getR();

	/**
	 * @see #getR()
	 */
	test.subtypes.nobinary.data.Holder setR(test.subtypes.nobinary.data.R value);

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	boolean hasR();

	test.subtypes.nobinary.data.A getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.nobinary.data.Holder setA(test.subtypes.nobinary.data.A value);

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	boolean hasA();

	test.subtypes.nobinary.data.C1 getC1();

	/**
	 * @see #getC1()
	 */
	test.subtypes.nobinary.data.Holder setC1(test.subtypes.nobinary.data.C1 value);

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	boolean hasC1();

	test.subtypes.nobinary.data.B getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.nobinary.data.Holder setB(test.subtypes.nobinary.data.B value);

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	boolean hasB();

	test.subtypes.nobinary.data.D getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.nobinary.data.Holder setD(test.subtypes.nobinary.data.D value);

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	boolean hasD();

	test.subtypes.nobinary.data.S getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.nobinary.data.Holder setS(test.subtypes.nobinary.data.S value);

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	boolean hasS();

	test.subtypes.nobinary.data.K getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.nobinary.data.Holder setK(test.subtypes.nobinary.data.K value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	test.subtypes.nobinary.data.L getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.nobinary.data.Holder setL(test.subtypes.nobinary.data.L value);

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	boolean hasL();

	test.subtypes.nobinary.data.M getM();

	/**
	 * @see #getM()
	 */
	test.subtypes.nobinary.data.Holder setM(test.subtypes.nobinary.data.M value);

	/**
	 * Checks, whether {@link #getM()} has a value.
	 */
	boolean hasM();

	/**
	 * A field with the XML name of a subtype of its type.
	 */
	test.subtypes.nobinary.data.R getRenamed();

	/**
	 * @see #getRenamed()
	 */
	test.subtypes.nobinary.data.Holder setRenamed(test.subtypes.nobinary.data.R value);

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	boolean hasRenamed();

	java.util.List<test.subtypes.nobinary.data.R> getRList();

	/**
	 * @see #getRList()
	 */
	test.subtypes.nobinary.data.Holder setRList(java.util.List<? extends test.subtypes.nobinary.data.R> value);

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	test.subtypes.nobinary.data.Holder addRList(test.subtypes.nobinary.data.R value);

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	void removeRList(test.subtypes.nobinary.data.R value);

	java.util.List<test.subtypes.nobinary.data.A> getAList();

	/**
	 * @see #getAList()
	 */
	test.subtypes.nobinary.data.Holder setAList(java.util.List<? extends test.subtypes.nobinary.data.A> value);

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	test.subtypes.nobinary.data.Holder addAList(test.subtypes.nobinary.data.A value);

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	void removeAList(test.subtypes.nobinary.data.A value);

	java.util.List<test.subtypes.nobinary.data.C1> getC1List();

	/**
	 * @see #getC1List()
	 */
	test.subtypes.nobinary.data.Holder setC1List(java.util.List<? extends test.subtypes.nobinary.data.C1> value);

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	test.subtypes.nobinary.data.Holder addC1List(test.subtypes.nobinary.data.C1 value);

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	void removeC1List(test.subtypes.nobinary.data.C1 value);

	java.util.List<test.subtypes.nobinary.data.B> getBList();

	/**
	 * @see #getBList()
	 */
	test.subtypes.nobinary.data.Holder setBList(java.util.List<? extends test.subtypes.nobinary.data.B> value);

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	test.subtypes.nobinary.data.Holder addBList(test.subtypes.nobinary.data.B value);

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	void removeBList(test.subtypes.nobinary.data.B value);

	java.util.List<test.subtypes.nobinary.data.S> getSList();

	/**
	 * @see #getSList()
	 */
	test.subtypes.nobinary.data.Holder setSList(java.util.List<? extends test.subtypes.nobinary.data.S> value);

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	test.subtypes.nobinary.data.Holder addSList(test.subtypes.nobinary.data.S value);

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	void removeSList(test.subtypes.nobinary.data.S value);

	java.util.List<test.subtypes.nobinary.data.K> getKList();

	/**
	 * @see #getKList()
	 */
	test.subtypes.nobinary.data.Holder setKList(java.util.List<? extends test.subtypes.nobinary.data.K> value);

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	test.subtypes.nobinary.data.Holder addKList(test.subtypes.nobinary.data.K value);

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	void removeKList(test.subtypes.nobinary.data.K value);

	java.util.List<test.subtypes.nobinary.data.M> getMList();

	/**
	 * @see #getMList()
	 */
	test.subtypes.nobinary.data.Holder setMList(java.util.List<? extends test.subtypes.nobinary.data.M> value);

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	test.subtypes.nobinary.data.Holder addMList(test.subtypes.nobinary.data.M value);

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	void removeMList(test.subtypes.nobinary.data.M value);

	@Override
	public test.subtypes.nobinary.data.Holder registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nobinary.data.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.Holder readHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nobinary.data.impl.Holder_Impl result = new test.subtypes.nobinary.data.impl.Holder_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.Holder_Impl.readHolder_XmlContent(in);
	}

}
