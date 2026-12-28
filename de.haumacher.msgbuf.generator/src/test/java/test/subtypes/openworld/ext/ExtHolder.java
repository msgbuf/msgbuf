package test.subtypes.openworld.ext;

/**
 * References to messages of both files, in a file without OpenWorld option.
 */
public interface ExtHolder extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtHolder} instance.
	 */
	static test.subtypes.openworld.ext.ExtHolder create() {
		return new test.subtypes.openworld.ext.impl.ExtHolder_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtHolder} type in JSON format. */
	String EXT_HOLDER__TYPE = "ExtHolder";

	/** @see #getR() */
	String R__PROP = "r";

	/** @see #getLone() */
	String LONE__PROP = "lone";

	/** @see #getExtR() */
	String EXT_R__PROP = "extR";

	/** @see #getExtB() */
	String EXT_B__PROP = "extB";

	/** @see #getExtRList() */
	String EXT_RLIST__PROP = "extRList";

	test.subtypes.openworld.base.R getR();

	/**
	 * @see #getR()
	 */
	test.subtypes.openworld.ext.ExtHolder setR(test.subtypes.openworld.base.R value);

	/**
	 * Checks, whether {@link #getR()} has a value.
	 */
	boolean hasR();

	test.subtypes.openworld.base.Lone getLone();

	/**
	 * @see #getLone()
	 */
	test.subtypes.openworld.ext.ExtHolder setLone(test.subtypes.openworld.base.Lone value);

	/**
	 * Checks, whether {@link #getLone()} has a value.
	 */
	boolean hasLone();

	test.subtypes.openworld.ext.ExtR getExtR();

	/**
	 * @see #getExtR()
	 */
	test.subtypes.openworld.ext.ExtHolder setExtR(test.subtypes.openworld.ext.ExtR value);

	/**
	 * Checks, whether {@link #getExtR()} has a value.
	 */
	boolean hasExtR();

	test.subtypes.openworld.ext.ExtB getExtB();

	/**
	 * @see #getExtB()
	 */
	test.subtypes.openworld.ext.ExtHolder setExtB(test.subtypes.openworld.ext.ExtB value);

	/**
	 * Checks, whether {@link #getExtB()} has a value.
	 */
	boolean hasExtB();

	java.util.List<test.subtypes.openworld.ext.ExtR> getExtRList();

	/**
	 * @see #getExtRList()
	 */
	test.subtypes.openworld.ext.ExtHolder setExtRList(java.util.List<? extends test.subtypes.openworld.ext.ExtR> value);

	/**
	 * Adds a value to the {@link #getExtRList()} list.
	 */
	test.subtypes.openworld.ext.ExtHolder addExtRList(test.subtypes.openworld.ext.ExtR value);

	/**
	 * Removes a value from the {@link #getExtRList()} list.
	 */
	void removeExtRList(test.subtypes.openworld.ext.ExtR value);

	@Override
	public test.subtypes.openworld.ext.ExtHolder registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.openworld.ext.ExtHolder unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtHolder readExtHolder(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.impl.ExtHolder_Impl result = new test.subtypes.openworld.ext.impl.ExtHolder_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtHolder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtHolder readExtHolder(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtHolder_Impl.readExtHolder_XmlContent(in);
	}

}
