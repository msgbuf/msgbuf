package test.subtypes.openworld.base;

/**
 * Fields of all types of both hierarchies.
 */
public interface Holder extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.openworld.base.Holder} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.openworld.base.Holder}. */
		HOLDER,
		;

	}

	/** Registry for dynamically registered subtypes. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder>> REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for polymorphic deserialization.
	 */
	static void register(String typeId, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder> factory) {
		REGISTRY.put(typeId, factory);
	}

	/**
	 * Creates a {@link test.subtypes.openworld.base.Holder} instance.
	 */
	static test.subtypes.openworld.base.Holder create() {
		return new test.subtypes.openworld.base.impl.Holder_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.base.Holder} type in JSON format. */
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

	/** @see #getLone() */
	String LONE__PROP = "lone";

	/** @see #getLoneList() */
	String LONE_LIST__PROP = "loneList";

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

	/** The type code of this instance. */
	TypeKind kind();

	test.subtypes.openworld.base.R getR();

	/**
	 * @see #getR()
	 */
	test.subtypes.openworld.base.Holder setR(test.subtypes.openworld.base.R value);

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	boolean hasR();

	test.subtypes.openworld.base.A getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.openworld.base.Holder setA(test.subtypes.openworld.base.A value);

	/**
	 * Checks, whether {@link #getA()} has a value.
	 */
	boolean hasA();

	test.subtypes.openworld.base.C1 getC1();

	/**
	 * @see #getC1()
	 */
	test.subtypes.openworld.base.Holder setC1(test.subtypes.openworld.base.C1 value);

	/**
	 * Checks, whether {@link #getC1()} has a value.
	 */
	boolean hasC1();

	test.subtypes.openworld.base.B getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.openworld.base.Holder setB(test.subtypes.openworld.base.B value);

	/**
	 * Checks, whether {@link #getB()} has a value.
	 */
	boolean hasB();

	test.subtypes.openworld.base.D getD();

	/**
	 * @see #getD()
	 */
	test.subtypes.openworld.base.Holder setD(test.subtypes.openworld.base.D value);

	/**
	 * Checks, whether {@link #getD()} has a value.
	 */
	boolean hasD();

	test.subtypes.openworld.base.S getS();

	/**
	 * @see #getS()
	 */
	test.subtypes.openworld.base.Holder setS(test.subtypes.openworld.base.S value);

	/**
	 * Checks, whether {@link #getS()} has a value.
	 */
	boolean hasS();

	test.subtypes.openworld.base.K getK();

	/**
	 * @see #getK()
	 */
	test.subtypes.openworld.base.Holder setK(test.subtypes.openworld.base.K value);

	/**
	 * Checks, whether {@link #getK()} has a value.
	 */
	boolean hasK();

	test.subtypes.openworld.base.L getL();

	/**
	 * @see #getL()
	 */
	test.subtypes.openworld.base.Holder setL(test.subtypes.openworld.base.L value);

	/**
	 * Checks, whether {@link #getL()} has a value.
	 */
	boolean hasL();

	test.subtypes.openworld.base.M getM();

	/**
	 * @see #getM()
	 */
	test.subtypes.openworld.base.Holder setM(test.subtypes.openworld.base.M value);

	/**
	 * Checks, whether {@link #getM()} has a value.
	 */
	boolean hasM();

	/**
	 * A field with the XML name of a subtype of its type.
	 */
	test.subtypes.openworld.base.R getRenamed();

	/**
	 * @see #getRenamed()
	 */
	test.subtypes.openworld.base.Holder setRenamed(test.subtypes.openworld.base.R value);

	/**
	 * Checks, whether {@link #getRenamed()} has a value.
	 */
	boolean hasRenamed();

	test.subtypes.openworld.base.Lone getLone();

	/**
	 * @see #getLone()
	 */
	test.subtypes.openworld.base.Holder setLone(test.subtypes.openworld.base.Lone value);

	/**
	 * Checks, whether {@link #getLone()} has a value.
	 */
	boolean hasLone();

	java.util.List<test.subtypes.openworld.base.Lone> getLoneList();

	/**
	 * @see #getLoneList()
	 */
	test.subtypes.openworld.base.Holder setLoneList(java.util.List<? extends test.subtypes.openworld.base.Lone> value);

	/**
	 * Adds a value to the {@link #getLoneList()} list.
	 */
	test.subtypes.openworld.base.Holder addLoneList(test.subtypes.openworld.base.Lone value);

	/**
	 * Removes a value from the {@link #getLoneList()} list.
	 */
	void removeLoneList(test.subtypes.openworld.base.Lone value);

	java.util.List<test.subtypes.openworld.base.R> getRList();

	/**
	 * @see #getRList()
	 */
	test.subtypes.openworld.base.Holder setRList(java.util.List<? extends test.subtypes.openworld.base.R> value);

	/**
	 * Adds a value to the {@link #getRList()} list.
	 */
	test.subtypes.openworld.base.Holder addRList(test.subtypes.openworld.base.R value);

	/**
	 * Removes a value from the {@link #getRList()} list.
	 */
	void removeRList(test.subtypes.openworld.base.R value);

	java.util.List<test.subtypes.openworld.base.A> getAList();

	/**
	 * @see #getAList()
	 */
	test.subtypes.openworld.base.Holder setAList(java.util.List<? extends test.subtypes.openworld.base.A> value);

	/**
	 * Adds a value to the {@link #getAList()} list.
	 */
	test.subtypes.openworld.base.Holder addAList(test.subtypes.openworld.base.A value);

	/**
	 * Removes a value from the {@link #getAList()} list.
	 */
	void removeAList(test.subtypes.openworld.base.A value);

	java.util.List<test.subtypes.openworld.base.C1> getC1List();

	/**
	 * @see #getC1List()
	 */
	test.subtypes.openworld.base.Holder setC1List(java.util.List<? extends test.subtypes.openworld.base.C1> value);

	/**
	 * Adds a value to the {@link #getC1List()} list.
	 */
	test.subtypes.openworld.base.Holder addC1List(test.subtypes.openworld.base.C1 value);

	/**
	 * Removes a value from the {@link #getC1List()} list.
	 */
	void removeC1List(test.subtypes.openworld.base.C1 value);

	java.util.List<test.subtypes.openworld.base.B> getBList();

	/**
	 * @see #getBList()
	 */
	test.subtypes.openworld.base.Holder setBList(java.util.List<? extends test.subtypes.openworld.base.B> value);

	/**
	 * Adds a value to the {@link #getBList()} list.
	 */
	test.subtypes.openworld.base.Holder addBList(test.subtypes.openworld.base.B value);

	/**
	 * Removes a value from the {@link #getBList()} list.
	 */
	void removeBList(test.subtypes.openworld.base.B value);

	java.util.List<test.subtypes.openworld.base.S> getSList();

	/**
	 * @see #getSList()
	 */
	test.subtypes.openworld.base.Holder setSList(java.util.List<? extends test.subtypes.openworld.base.S> value);

	/**
	 * Adds a value to the {@link #getSList()} list.
	 */
	test.subtypes.openworld.base.Holder addSList(test.subtypes.openworld.base.S value);

	/**
	 * Removes a value from the {@link #getSList()} list.
	 */
	void removeSList(test.subtypes.openworld.base.S value);

	java.util.List<test.subtypes.openworld.base.K> getKList();

	/**
	 * @see #getKList()
	 */
	test.subtypes.openworld.base.Holder setKList(java.util.List<? extends test.subtypes.openworld.base.K> value);

	/**
	 * Adds a value to the {@link #getKList()} list.
	 */
	test.subtypes.openworld.base.Holder addKList(test.subtypes.openworld.base.K value);

	/**
	 * Removes a value from the {@link #getKList()} list.
	 */
	void removeKList(test.subtypes.openworld.base.K value);

	java.util.List<test.subtypes.openworld.base.M> getMList();

	/**
	 * @see #getMList()
	 */
	test.subtypes.openworld.base.Holder setMList(java.util.List<? extends test.subtypes.openworld.base.M> value);

	/**
	 * Adds a value to the {@link #getMList()} list.
	 */
	test.subtypes.openworld.base.Holder addMList(test.subtypes.openworld.base.M value);

	/**
	 * Removes a value from the {@link #getMList()} list.
	 */
	void removeMList(test.subtypes.openworld.base.M value);

	@Override
	public test.subtypes.openworld.base.Holder registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.openworld.base.Holder unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.Holder readHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.base.Holder result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Holder.HOLDER__TYPE: result = test.subtypes.openworld.base.Holder.readHolder(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder> factory = test.subtypes.openworld.base.Holder.REGISTRY.get(type);
					if (factory != null) {
						result = factory.create();
						result.readContent(in);
					} else {
						in.skipValue();
						result = null;
					}
				} break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.openworld.base.impl.Holder_Impl result = new test.subtypes.openworld.base.impl.Holder_Impl();
		result.readContent(in);
		return result;
	}

	/** Registry for dynamically registered subtypes by their XML element names. */
	static final java.util.Map<String, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder>> XML_REGISTRY = new java.util.HashMap<>();

	/**
	 * Registers a subtype factory for reading elements with the given name in XML format.
	 */
	static void registerXml(String elementName, de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.Holder> factory) {
		XML_REGISTRY.put(elementName, factory);
	}

	/** Creates a new {@link Holder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Holder readHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.Holder_Impl.readHolder_XmlContent(in);
	}

}
