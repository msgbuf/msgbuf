package test.xmllists.data;

public interface Base extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.xmllists.data.Base} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.xmllists.data.Base}. */
		BASE,

		/** Type literal for {@link test.xmllists.data.Derived}. */
		DERIVED,
		;

	}

	/**
	 * Creates a {@link test.xmllists.data.Base} instance.
	 */
	static test.xmllists.data.Base create() {
		return new test.xmllists.data.impl.Base_Impl();
	}

	/** Identifier for the {@link test.xmllists.data.Base} type in JSON format. */
	String BASE__TYPE = "Base";

	/** @see #getNames() */
	String NAMES__PROP = "names";

	/** @see #getValues() */
	String VALUES__PROP = "values";

	/** @see #getRenamed() */
	String RENAMED__PROP = "renamed";

	/** @see #getOptional() */
	String OPTIONAL__PROP = "optional";

	/** @see #getModes() */
	String MODES__PROP = "modes";

	/** @see #getNumbers() */
	String NUMBERS__PROP = "numbers";

	/** @see #getLabel() */
	String LABEL__PROP = "label";

	/** Identifier for the {@link test.xmllists.data.Base} type in binary format. */
	static final int BASE__TYPE_ID = 1;

	/** Identifier for the property {@link #getNames()} in binary format. */
	static final int NAMES__ID = 1;

	/** Identifier for the property {@link #getValues()} in binary format. */
	static final int VALUES__ID = 2;

	/** Identifier for the property {@link #getRenamed()} in binary format. */
	static final int RENAMED__ID = 3;

	/** Identifier for the property {@link #getOptional()} in binary format. */
	static final int OPTIONAL__ID = 4;

	/** Identifier for the property {@link #getModes()} in binary format. */
	static final int MODES__ID = 5;

	/** Identifier for the property {@link #getNumbers()} in binary format. */
	static final int NUMBERS__ID = 6;

	/** Identifier for the property {@link #getLabel()} in binary format. */
	static final int LABEL__ID = 7;

	/** The type code of this instance. */
	TypeKind kind();

	java.util.List<String> getNames();

	/**
	 * @see #getNames()
	 */
	test.xmllists.data.Base setNames(java.util.List<? extends String> value);

	/**
	 * Adds a value to the {@link #getNames()} list.
	 */
	test.xmllists.data.Base addName(String value);

	/**
	 * Removes a value from the {@link #getNames()} list.
	 */
	void removeName(String value);

	java.util.List<Object> getValues();

	/**
	 * @see #getValues()
	 */
	test.xmllists.data.Base setValues(java.util.List<? extends Object> value);

	/**
	 * Adds a value to the {@link #getValues()} list.
	 */
	test.xmllists.data.Base addValue(Object value);

	/**
	 * Removes a value from the {@link #getValues()} list.
	 */
	void removeValue(Object value);

	java.util.List<String> getRenamed();

	/**
	 * @see #getRenamed()
	 */
	test.xmllists.data.Base setRenamed(java.util.List<? extends String> value);

	/**
	 * Adds a value to the {@link #getRenamed()} list.
	 */
	test.xmllists.data.Base addRenamed(String value);

	/**
	 * Removes a value from the {@link #getRenamed()} list.
	 */
	void removeRenamed(String value);

	java.util.List<String> getOptional();

	/**
	 * @see #getOptional()
	 */
	test.xmllists.data.Base setOptional(java.util.List<? extends String> value);

	/**
	 * Adds a value to the {@link #getOptional()} list.
	 */
	test.xmllists.data.Base addOptional(String value);

	/**
	 * Removes a value from the {@link #getOptional()} list.
	 */
	void removeOptional(String value);

	/**
	 * Checks, whether {@link #getOptional()} has a value.
	 */
	boolean hasOptional();

	java.util.List<test.xmllists.data.Mode> getModes();

	/**
	 * @see #getModes()
	 */
	test.xmllists.data.Base setModes(java.util.List<? extends test.xmllists.data.Mode> value);

	/**
	 * Adds a value to the {@link #getModes()} list.
	 */
	test.xmllists.data.Base addMode(test.xmllists.data.Mode value);

	/**
	 * Removes a value from the {@link #getModes()} list.
	 */
	void removeMode(test.xmllists.data.Mode value);

	java.util.List<Integer> getNumbers();

	/**
	 * @see #getNumbers()
	 */
	test.xmllists.data.Base setNumbers(java.util.List<? extends Integer> value);

	/**
	 * Adds a value to the {@link #getNumbers()} list.
	 */
	test.xmllists.data.Base addNumber(int value);

	/**
	 * Removes a value from the {@link #getNumbers()} list.
	 */
	void removeNumber(int value);

	String getLabel();

	/**
	 * @see #getLabel()
	 */
	test.xmllists.data.Base setLabel(String value);

	@Override
	public test.xmllists.data.Base registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.xmllists.data.Base unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.xmllists.data.Base readBase(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.xmllists.data.Base result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Base.BASE__TYPE: result = test.xmllists.data.Base.readBase(in); break;
				case Derived.DERIVED__TYPE: result = test.xmllists.data.Derived.readDerived(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.xmllists.data.impl.Base_Impl result = new test.xmllists.data.impl.Base_Impl();
		result.readContent(in);
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.xmllists.data.Base} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.xmllists.data.Base readBase(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.xmllists.data.Base result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.xmllists.data.Base.BASE__TYPE_ID: result = test.xmllists.data.impl.Base_Impl.readBase_Content(in); break;
				case test.xmllists.data.Derived.DERIVED__TYPE_ID: result = test.xmllists.data.impl.Derived_Impl.readDerived_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.xmllists.data.impl.Base_Impl.readBase_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link Base} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Base readBase(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.xmllists.data.impl.Base_Impl.readBase_XmlContent(in);
	}

}
