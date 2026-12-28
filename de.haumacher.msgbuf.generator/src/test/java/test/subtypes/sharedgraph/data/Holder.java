package test.subtypes.sharedgraph.data;

/**
 * Fields of all types of both hierarchies.
 */
public interface Holder extends de.haumacher.msgbuf.graph.SharedGraphNode, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.sharedgraph.data.Holder} instance.
	 */
	static test.subtypes.sharedgraph.data.Holder create() {
		return new test.subtypes.sharedgraph.data.impl.Holder_Impl();
	}

	/** Identifier for the {@link test.subtypes.sharedgraph.data.Holder} type in JSON format. */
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

	test.subtypes.sharedgraph.data.R getR();

	/**
	 * @see #getR()
	 */
	test.subtypes.sharedgraph.data.Holder setR(test.subtypes.sharedgraph.data.R value);

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	boolean hasR();

	test.subtypes.sharedgraph.data.A getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.sharedgraph.data.Holder setA(test.subtypes.sharedgraph.data.A value);

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	boolean hasA();

	test.subtypes.sharedgraph.data.C1 getC1();

	/**
	 * @see #getC1()
	 */
	test.subtypes.sharedgraph.data.Holder setC1(test.subtypes.sharedgraph.data.C1 value);

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	boolean hasC1();

	test.subtypes.sharedgraph.data.B getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.sharedgraph.data.Holder setB(test.subtypes.sharedgraph.data.B value);

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	boolean hasB();

	test.subtypes.sharedgraph.data.D getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.sharedgraph.data.Holder setD(test.subtypes.sharedgraph.data.D value);

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	boolean hasD();

	test.subtypes.sharedgraph.data.S getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.sharedgraph.data.Holder setS(test.subtypes.sharedgraph.data.S value);

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	boolean hasS();

	test.subtypes.sharedgraph.data.K getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.sharedgraph.data.Holder setK(test.subtypes.sharedgraph.data.K value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	test.subtypes.sharedgraph.data.L getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.sharedgraph.data.Holder setL(test.subtypes.sharedgraph.data.L value);

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	boolean hasL();

	test.subtypes.sharedgraph.data.M getM();

	/**
	 * @see #getM()
	 */
	test.subtypes.sharedgraph.data.Holder setM(test.subtypes.sharedgraph.data.M value);

	/**
	 * Checks, whether {@link #getM()} has a value.
	 */
	boolean hasM();

	/**
	 * A field with the XML name of a subtype of its type.
	 */
	test.subtypes.sharedgraph.data.R getRenamed();

	/**
	 * @see #getRenamed()
	 */
	test.subtypes.sharedgraph.data.Holder setRenamed(test.subtypes.sharedgraph.data.R value);

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	boolean hasRenamed();

	java.util.List<test.subtypes.sharedgraph.data.R> getRList();

	/**
	 * @see #getRList()
	 */
	test.subtypes.sharedgraph.data.Holder setRList(java.util.List<? extends test.subtypes.sharedgraph.data.R> value);

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addRList(test.subtypes.sharedgraph.data.R value);

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	void removeRList(test.subtypes.sharedgraph.data.R value);

	java.util.List<test.subtypes.sharedgraph.data.A> getAList();

	/**
	 * @see #getAList()
	 */
	test.subtypes.sharedgraph.data.Holder setAList(java.util.List<? extends test.subtypes.sharedgraph.data.A> value);

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addAList(test.subtypes.sharedgraph.data.A value);

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	void removeAList(test.subtypes.sharedgraph.data.A value);

	java.util.List<test.subtypes.sharedgraph.data.C1> getC1List();

	/**
	 * @see #getC1List()
	 */
	test.subtypes.sharedgraph.data.Holder setC1List(java.util.List<? extends test.subtypes.sharedgraph.data.C1> value);

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addC1List(test.subtypes.sharedgraph.data.C1 value);

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	void removeC1List(test.subtypes.sharedgraph.data.C1 value);

	java.util.List<test.subtypes.sharedgraph.data.B> getBList();

	/**
	 * @see #getBList()
	 */
	test.subtypes.sharedgraph.data.Holder setBList(java.util.List<? extends test.subtypes.sharedgraph.data.B> value);

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addBList(test.subtypes.sharedgraph.data.B value);

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	void removeBList(test.subtypes.sharedgraph.data.B value);

	java.util.List<test.subtypes.sharedgraph.data.S> getSList();

	/**
	 * @see #getSList()
	 */
	test.subtypes.sharedgraph.data.Holder setSList(java.util.List<? extends test.subtypes.sharedgraph.data.S> value);

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addSList(test.subtypes.sharedgraph.data.S value);

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	void removeSList(test.subtypes.sharedgraph.data.S value);

	java.util.List<test.subtypes.sharedgraph.data.K> getKList();

	/**
	 * @see #getKList()
	 */
	test.subtypes.sharedgraph.data.Holder setKList(java.util.List<? extends test.subtypes.sharedgraph.data.K> value);

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addKList(test.subtypes.sharedgraph.data.K value);

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	void removeKList(test.subtypes.sharedgraph.data.K value);

	java.util.List<test.subtypes.sharedgraph.data.M> getMList();

	/**
	 * @see #getMList()
	 */
	test.subtypes.sharedgraph.data.Holder setMList(java.util.List<? extends test.subtypes.sharedgraph.data.M> value);

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	test.subtypes.sharedgraph.data.Holder addMList(test.subtypes.sharedgraph.data.M value);

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	void removeMList(test.subtypes.sharedgraph.data.M value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.sharedgraph.data.Holder readHolder(de.haumacher.msgbuf.graph.Scope scope, de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.NUMBER) {
			return (test.subtypes.sharedgraph.data.Holder) scope.resolveOrFail(in.nextInt());
		}
		in.beginArray();
		String type = in.nextString();
		assert HOLDER__TYPE.equals(type);
		int id = in.nextInt();
		test.subtypes.sharedgraph.data.impl.Holder_Impl result = new test.subtypes.sharedgraph.data.impl.Holder_Impl();
		scope.readData(result, id, in);
		in.endArray();
		return result;
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.sharedgraph.data.impl.Holder_Impl.readHolder_XmlContent(in);
	}

}
