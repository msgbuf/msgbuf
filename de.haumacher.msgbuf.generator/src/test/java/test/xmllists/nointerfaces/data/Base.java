package test.xmllists.nointerfaces.data;

public class Base extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.xmllists.nointerfaces.data.Base} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.xmllists.nointerfaces.data.Base}. */
		BASE,

		/** Type literal for {@link test.xmllists.nointerfaces.data.Derived}. */
		DERIVED,
		;

	}

	/**
	 * Creates a {@link test.xmllists.nointerfaces.data.Base} instance.
	 */
	public static test.xmllists.nointerfaces.data.Base create() {
		return new test.xmllists.nointerfaces.data.Base();
	}

	/** Identifier for the {@link test.xmllists.nointerfaces.data.Base} type in JSON format. */
	public static final String BASE__TYPE = "Base";

	/** @see #getNames() */
	public static final String NAMES__PROP = "names";

	/** @see #getValues() */
	public static final String VALUES__PROP = "values";

	/** @see #getRenamed() */
	public static final String RENAMED__PROP = "renamed";

	/** @see #getOptional() */
	public static final String OPTIONAL__PROP = "optional";

	/** @see #getModes() */
	public static final String MODES__PROP = "modes";

	/** @see #getNumbers() */
	public static final String NUMBERS__PROP = "numbers";

	/** @see #getLabel() */
	public static final String LABEL__PROP = "label";

	/** Identifier for the {@link test.xmllists.nointerfaces.data.Base} type in binary format. */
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

	private final java.util.List<String> _names = new de.haumacher.msgbuf.util.ReferenceList<String>() {
		@Override
		protected void beforeAdd(int index, String element) {
			_listener.beforeAdd(Base.this, NAMES__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, String element) {
			_listener.afterRemove(Base.this, NAMES__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, NAMES__PROP);
		}
	};

	private final java.util.List<Object> _values = new de.haumacher.msgbuf.util.ReferenceList<Object>() {
		@Override
		protected void beforeAdd(int index, Object element) {
			_listener.beforeAdd(Base.this, VALUES__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, Object element) {
			_listener.afterRemove(Base.this, VALUES__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, VALUES__PROP);
		}
	};

	private final java.util.List<String> _renamed = new de.haumacher.msgbuf.util.ReferenceList<String>() {
		@Override
		protected void beforeAdd(int index, String element) {
			_listener.beforeAdd(Base.this, RENAMED__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, String element) {
			_listener.afterRemove(Base.this, RENAMED__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, RENAMED__PROP);
		}
	};

	private java.util.List<String> _optional = new de.haumacher.msgbuf.util.ReferenceList<String>() {
		@Override
		protected void beforeAdd(int index, String element) {
			_listener.beforeAdd(Base.this, OPTIONAL__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, String element) {
			_listener.afterRemove(Base.this, OPTIONAL__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, OPTIONAL__PROP);
		}
	};

	private final java.util.List<test.xmllists.nointerfaces.data.Mode> _modes = new de.haumacher.msgbuf.util.ReferenceList<test.xmllists.nointerfaces.data.Mode>() {
		@Override
		protected void beforeAdd(int index, test.xmllists.nointerfaces.data.Mode element) {
			_listener.beforeAdd(Base.this, MODES__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.xmllists.nointerfaces.data.Mode element) {
			_listener.afterRemove(Base.this, MODES__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, MODES__PROP);
		}
	};

	private final java.util.List<Integer> _numbers = new de.haumacher.msgbuf.util.ReferenceList<Integer>() {
		@Override
		protected void beforeAdd(int index, Integer element) {
			_listener.beforeAdd(Base.this, NUMBERS__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, Integer element) {
			_listener.afterRemove(Base.this, NUMBERS__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(Base.this, NUMBERS__PROP);
		}
	};

	private String _label = "";

	/**
	 * Creates a {@link Base} instance.
	 *
	 * @see test.xmllists.nointerfaces.data.Base#create()
	 */
	protected Base() {
		super();
	}

	/** The type code of this instance. */
	public TypeKind kind() {
		return TypeKind.BASE;
	}

	public final java.util.List<String> getNames() {
		return _names;
	}

	/**
	 * @see #getNames()
	 */
	public test.xmllists.nointerfaces.data.Base setNames(java.util.List<? extends String> value) {
		internalSetNames(value);
		return this;
	}

	/** Internal setter for {@link #getNames()} without chain call utility. */
	protected final void internalSetNames(java.util.List<? extends String> value) {
		_names.clear();
		_names.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getNames()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addName(String value) {
		internalAddName(value);
		return this;
	}

	/** Implementation of {@link #addName(String)} without chain call utility. */
	protected final void internalAddName(String value) {
		_names.add(value);
	}

	/**
	 * Removes a value from the {@link #getNames()} list.
	 */
	public final void removeName(String value) {
		_names.remove(value);
	}

	public final java.util.List<Object> getValues() {
		return _values;
	}

	/**
	 * @see #getValues()
	 */
	public test.xmllists.nointerfaces.data.Base setValues(java.util.List<? extends Object> value) {
		internalSetValues(value);
		return this;
	}

	/** Internal setter for {@link #getValues()} without chain call utility. */
	protected final void internalSetValues(java.util.List<? extends Object> value) {
		_values.clear();
		_values.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getValues()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addValue(Object value) {
		internalAddValue(value);
		return this;
	}

	/** Implementation of {@link #addValue(Object)} without chain call utility. */
	protected final void internalAddValue(Object value) {
		_values.add(value);
	}

	/**
	 * Removes a value from the {@link #getValues()} list.
	 */
	public final void removeValue(Object value) {
		_values.remove(value);
	}

	public final java.util.List<String> getRenamed() {
		return _renamed;
	}

	/**
	 * @see #getRenamed()
	 */
	public test.xmllists.nointerfaces.data.Base setRenamed(java.util.List<? extends String> value) {
		internalSetRenamed(value);
		return this;
	}

	/** Internal setter for {@link #getRenamed()} without chain call utility. */
	protected final void internalSetRenamed(java.util.List<? extends String> value) {
		_renamed.clear();
		_renamed.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getRenamed()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addRenamed(String value) {
		internalAddRenamed(value);
		return this;
	}

	/** Implementation of {@link #addRenamed(String)} without chain call utility. */
	protected final void internalAddRenamed(String value) {
		_renamed.add(value);
	}

	/**
	 * Removes a value from the {@link #getRenamed()} list.
	 */
	public final void removeRenamed(String value) {
		_renamed.remove(value);
	}

	public final java.util.List<String> getOptional() {
		return _optional;
	}

	/**
	 * @see #getOptional()
	 */
	public test.xmllists.nointerfaces.data.Base setOptional(java.util.List<? extends String> value) {
		internalSetOptional(value);
		return this;
	}

	/** Internal setter for {@link #getOptional()} without chain call utility. */
	protected final void internalSetOptional(java.util.List<? extends String> value) {
		if (_optional == null) _optional = new java.util.ArrayList<>();
		_optional.clear();
		_optional.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getOptional()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addOptional(String value) {
		internalAddOptional(value);
		return this;
	}

	/** Implementation of {@link #addOptional(String)} without chain call utility. */
	protected final void internalAddOptional(String value) {
		if (_optional == null) _optional = new java.util.ArrayList<>();
		_optional.add(value);
	}

	/**
	 * Removes a value from the {@link #getOptional()} list.
	 */
	public final void removeOptional(String value) {
		if (_optional == null) _optional = new java.util.ArrayList<>();
		_optional.remove(value);
	}

	/**
	 * Checks, whether {@link #getOptional()} has a value.
	 */
	public final boolean hasOptional() {
		return _optional != null;
	}

	public final java.util.List<test.xmllists.nointerfaces.data.Mode> getModes() {
		return _modes;
	}

	/**
	 * @see #getModes()
	 */
	public test.xmllists.nointerfaces.data.Base setModes(java.util.List<? extends test.xmllists.nointerfaces.data.Mode> value) {
		internalSetModes(value);
		return this;
	}

	/** Internal setter for {@link #getModes()} without chain call utility. */
	protected final void internalSetModes(java.util.List<? extends test.xmllists.nointerfaces.data.Mode> value) {
		if (value == null) throw new IllegalArgumentException("Property 'modes' cannot be null.");
		_modes.clear();
		_modes.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getModes()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addMode(test.xmllists.nointerfaces.data.Mode value) {
		internalAddMode(value);
		return this;
	}

	/** Implementation of {@link #addMode(test.xmllists.nointerfaces.data.Mode)} without chain call utility. */
	protected final void internalAddMode(test.xmllists.nointerfaces.data.Mode value) {
		_modes.add(value);
	}

	/**
	 * Removes a value from the {@link #getModes()} list.
	 */
	public final void removeMode(test.xmllists.nointerfaces.data.Mode value) {
		_modes.remove(value);
	}

	public final java.util.List<Integer> getNumbers() {
		return _numbers;
	}

	/**
	 * @see #getNumbers()
	 */
	public test.xmllists.nointerfaces.data.Base setNumbers(java.util.List<? extends Integer> value) {
		internalSetNumbers(value);
		return this;
	}

	/** Internal setter for {@link #getNumbers()} without chain call utility. */
	protected final void internalSetNumbers(java.util.List<? extends Integer> value) {
		_numbers.clear();
		_numbers.addAll(value);
	}

	/**
	 * Adds a value to the {@link #getNumbers()} list.
	 */
	public test.xmllists.nointerfaces.data.Base addNumber(int value) {
		internalAddNumber(value);
		return this;
	}

	/** Implementation of {@link #addNumber(int)} without chain call utility. */
	protected final void internalAddNumber(int value) {
		_numbers.add(value);
	}

	/**
	 * Removes a value from the {@link #getNumbers()} list.
	 */
	public final void removeNumber(int value) {
		_numbers.remove(value);
	}

	public final String getLabel() {
		return _label;
	}

	/**
	 * @see #getLabel()
	 */
	public test.xmllists.nointerfaces.data.Base setLabel(String value) {
		internalSetLabel(value);
		return this;
	}

	/** Internal setter for {@link #getLabel()} without chain call utility. */
	protected final void internalSetLabel(String value) {
		_listener.beforeSet(this, LABEL__PROP, value);
		_label = value;
		_listener.afterChanged(this, LABEL__PROP);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.xmllists.nointerfaces.data.Base registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.xmllists.nointerfaces.data.Base unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return BASE__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			NAMES__PROP, 
			VALUES__PROP, 
			RENAMED__PROP, 
			OPTIONAL__PROP, 
			MODES__PROP, 
			NUMBERS__PROP, 
			LABEL__PROP);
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
			case NAMES__PROP: return getNames();
			case VALUES__PROP: return getValues();
			case RENAMED__PROP: return getRenamed();
			case OPTIONAL__PROP: return getOptional();
			case MODES__PROP: return getModes();
			case NUMBERS__PROP: return getNumbers();
			case LABEL__PROP: return getLabel();
			default: return null;
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case NAMES__PROP: internalSetNames(de.haumacher.msgbuf.util.Conversions.asList(String.class, value)); break;
			case VALUES__PROP: internalSetValues(de.haumacher.msgbuf.util.Conversions.asList(Object.class, value)); break;
			case RENAMED__PROP: internalSetRenamed(de.haumacher.msgbuf.util.Conversions.asList(String.class, value)); break;
			case OPTIONAL__PROP: internalSetOptional(de.haumacher.msgbuf.util.Conversions.asList(String.class, value)); break;
			case MODES__PROP: internalSetModes(de.haumacher.msgbuf.util.Conversions.asList(test.xmllists.nointerfaces.data.Mode.class, value)); break;
			case NUMBERS__PROP: internalSetNumbers(de.haumacher.msgbuf.util.Conversions.asList(Integer.class, value)); break;
			case LABEL__PROP: internalSetLabel((String) value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.xmllists.nointerfaces.data.Base readBase(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.xmllists.nointerfaces.data.Base result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Base.BASE__TYPE: result = test.xmllists.nointerfaces.data.Base.readBase(in); break;
				case Derived.DERIVED__TYPE: result = test.xmllists.nointerfaces.data.Derived.readDerived(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.xmllists.nointerfaces.data.Base result = new test.xmllists.nointerfaces.data.Base();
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
		out.name(NAMES__PROP);
		out.beginArray();
		for (String x : getNames()) {
			out.value(x);
		}
		out.endArray();
		out.name(VALUES__PROP);
		out.beginArray();
		for (Object x : getValues()) {
			de.haumacher.msgbuf.json.JsonUtil.writeJsonValue(out, x);
		}
		out.endArray();
		out.name(RENAMED__PROP);
		out.beginArray();
		for (String x : getRenamed()) {
			out.value(x);
		}
		out.endArray();
		if (hasOptional()) {
			out.name(OPTIONAL__PROP);
			out.beginArray();
			for (String x : getOptional()) {
				out.value(x);
			}
			out.endArray();
		}
		out.name(MODES__PROP);
		out.beginArray();
		for (test.xmllists.nointerfaces.data.Mode x : getModes()) {
			x.writeTo(out);
		}
		out.endArray();
		out.name(NUMBERS__PROP);
		out.beginArray();
		for (int x : getNumbers()) {
			out.value(x);
		}
		out.endArray();
		out.name(LABEL__PROP);
		out.value(getLabel());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case NAMES__PROP: {
				java.util.List<String> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in));
				}
				in.endArray();
				setNames(newValue);
			}
			break;
			case VALUES__PROP: {
				java.util.List<Object> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(de.haumacher.msgbuf.json.JsonUtil.nextJsonValue(in));
				}
				in.endArray();
				setValues(newValue);
			}
			break;
			case RENAMED__PROP: {
				java.util.List<String> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in));
				}
				in.endArray();
				setRenamed(newValue);
			}
			break;
			case OPTIONAL__PROP: {
				java.util.List<String> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in));
				}
				in.endArray();
				setOptional(newValue);
			}
			break;
			case MODES__PROP: {
				java.util.List<test.xmllists.nointerfaces.data.Mode> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.xmllists.nointerfaces.data.Mode.readMode(in));
				}
				in.endArray();
				setModes(newValue);
			}
			break;
			case NUMBERS__PROP: {
				java.util.List<Integer> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(in.nextInt());
				}
				in.endArray();
				setNumbers(newValue);
			}
			break;
			case LABEL__PROP: setLabel(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.xmllists.nointerfaces.data.Base} hierarchy. */
	public int typeId() {
		return BASE__TYPE_ID;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		int typeId = typeId();
		if (typeId != BASE__TYPE_ID) {
			// A subtype.
			out.name(0);
			out.value(typeId);
		}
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
		out.name(NAMES__ID);
		{
			java.util.List<String> values = getNames();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.STRING, values.size());
			for (String x : values) {
				out.value(x);
			}
			out.endArray();
		}
		out.name(VALUES__ID);
		{
			java.util.List<Object> values = getValues();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (Object x : values) {
				de.haumacher.msgbuf.json.JsonUtil.toJsonValue(x).writeTo(out);
			}
			out.endArray();
		}
		out.name(RENAMED__ID);
		{
			java.util.List<String> values = getRenamed();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.STRING, values.size());
			for (String x : values) {
				out.value(x);
			}
			out.endArray();
		}
		if (hasOptional()) {
			out.name(OPTIONAL__ID);
			{
				java.util.List<String> values = getOptional();
				out.beginArray(de.haumacher.msgbuf.binary.DataType.STRING, values.size());
				for (String x : values) {
					out.value(x);
				}
				out.endArray();
			}
		}
		out.name(MODES__ID);
		{
			java.util.List<test.xmllists.nointerfaces.data.Mode> values = getModes();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.INT, values.size());
			for (test.xmllists.nointerfaces.data.Mode x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
		out.name(NUMBERS__ID);
		{
			java.util.List<Integer> values = getNumbers();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.INT, values.size());
			for (int x : values) {
				out.value(x);
			}
			out.endArray();
		}
		out.name(LABEL__ID);
		out.value(getLabel());
	}

	/** Reads a new instance from the given reader. */
	public static test.xmllists.nointerfaces.data.Base readBase(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.xmllists.nointerfaces.data.Base result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.xmllists.nointerfaces.data.Base.BASE__TYPE_ID: result = test.xmllists.nointerfaces.data.Base.readBase_Content(in); break;
				case test.xmllists.nointerfaces.data.Derived.DERIVED__TYPE_ID: result = test.xmllists.nointerfaces.data.Derived.readDerived_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.xmllists.nointerfaces.data.Base.readBase_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Helper for creating an object of type {@link test.xmllists.nointerfaces.data.Base} from a polymorphic composition. */
	public static test.xmllists.nointerfaces.data.Base readBase_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.xmllists.nointerfaces.data.Base result = new Base();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.xmllists.nointerfaces.data.Base}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.xmllists.nointerfaces.data.Base readBase_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.xmllists.nointerfaces.data.Base result = new Base();
		if (field >= 0) {
			result.readField(in, field);
		}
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
			case NAMES__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addName(in.nextString());
				}
				in.endArray();
			}
			break;
			case VALUES__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addValue(de.haumacher.msgbuf.json.JsonUtil.fromJsonValue(de.haumacher.msgbuf.json.value.JsonValue.readJsonValue(in)));
				}
				in.endArray();
			}
			break;
			case RENAMED__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addRenamed(in.nextString());
				}
				in.endArray();
			}
			break;
			case OPTIONAL__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addOptional(in.nextString());
				}
				in.endArray();
			}
			break;
			case MODES__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addMode(test.xmllists.nointerfaces.data.Mode.readMode(in));
				}
				in.endArray();
			}
			break;
			case NUMBERS__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addNumber(in.nextInt());
				}
				in.endArray();
			}
			break;
			case LABEL__ID: setLabel(in.nextString()); break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.xmllists.nointerfaces.data.Base} type. */
	public static final String BASE__XML_ELEMENT = "base";

	/** XML attribute or element name of a {@link #getNames} property. */
	private static final String NAMES__XML_ATTR = "names";

	/** XML attribute or element name of a {@link #getValues} property. */
	private static final String VALUES__XML_ATTR = "values";

	/** XML attribute or element name of a {@link #getRenamed} property. */
	private static final String RENAMED__XML_ATTR = "other";

	/** XML attribute or element name of a {@link #getOptional} property. */
	private static final String OPTIONAL__XML_ATTR = "optional";

	/** XML attribute or element name of a {@link #getModes} property. */
	private static final String MODES__XML_ATTR = "modes";

	/** XML attribute or element name of a {@link #getNumbers} property. */
	private static final String NUMBERS__XML_ATTR = "numbers";

	/** XML attribute or element name of a {@link #getLabel} property. */
	private static final String LABEL__XML_ATTR = "caption";

	@Override
	public String getXmlTagName() {
		return BASE__XML_ELEMENT;
	}

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		{
			java.util.List<String> texts = getNames().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(NAMES__XML_ATTR, String.join(", ", texts));
			}
		}
		{
			java.util.List<String> texts = getValues().stream().map(x -> String.valueOf(de.haumacher.msgbuf.json.JsonUtil.jsonStringValue(x))).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(VALUES__XML_ATTR, String.join(", ", texts));
			}
		}
		{
			java.util.List<String> texts = getRenamed().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(RENAMED__XML_ATTR, String.join(", ", texts));
			}
		}
		if (hasOptional()) {
			java.util.List<String> texts = getOptional().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(OPTIONAL__XML_ATTR, String.join(", ", texts));
			}
		}
		{
			java.util.List<String> texts = getModes().stream().map(x -> String.valueOf(x.protocolName())).collect(java.util.stream.Collectors.toList());
			if (internalIsXmlTextListAttribute(texts)) {
				out.writeAttribute(MODES__XML_ATTR, String.join(", ", texts));
			}
		}
		out.writeAttribute(NUMBERS__XML_ATTR, getNumbers().stream().map(x -> Integer.toString(x)).collect(java.util.stream.Collectors.joining(", ")));
		if (internalIsXmlTextAttribute(getLabel())) {
			out.writeAttribute(LABEL__XML_ATTR, getLabel());
		}
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		{
			java.util.List<String> texts = getNames().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(NAMES__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		{
			java.util.List<String> texts = getValues().stream().map(x -> String.valueOf(de.haumacher.msgbuf.json.JsonUtil.jsonStringValue(x))).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(VALUES__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		{
			java.util.List<String> texts = getRenamed().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(RENAMED__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		if (hasOptional()) {
			java.util.List<String> texts = getOptional().stream().map(x -> String.valueOf(x)).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(OPTIONAL__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		{
			java.util.List<String> texts = getModes().stream().map(x -> String.valueOf(x.protocolName())).collect(java.util.stream.Collectors.toList());
			if (!internalIsXmlTextListAttribute(texts)) {
				out.writeStartElement(MODES__XML_ATTR);
				for (String text : texts) {
					out.writeStartElement("value");
					out.writeCharacters(text);
					out.writeEndElement();
				}
				out.writeEndElement();
			}
		}
		if (!internalIsXmlTextAttribute(getLabel())) {
			out.writeStartElement(LABEL__XML_ATTR);
			out.writeCharacters(getLabel());
			out.writeEndElement();
		}
	}

	/** Creates a new {@link test.xmllists.nointerfaces.data.Base} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Base readBase_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Base result = new Base();
		result.readContentXml(in);
		return result;
	}

	/** Reads a {@link test.xmllists.nointerfaces.data.Base} or a value of a subtype from the currently open element, whose name is the type of the value. */
	public static Base readBase_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case Base.BASE__XML_ELEMENT: {
				return test.xmllists.nointerfaces.data.Base.readBase_XmlContent(in);
			}

			case Derived.DERIVED__XML_ELEMENT: {
				return test.xmllists.nointerfaces.data.Derived.readDerived_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads the value of a field of type {@link test.xmllists.nointerfaces.data.Base} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
	public static Base readBase_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Base result = new Base();
		int attributes = in.getAttributeCount();
		for (int n = 0; n < attributes; n++) {
			result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
		}
		if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
			return result;
		}

		if (attributes == 0) {
			switch (in.getLocalName()) {
				case Derived.DERIVED__XML_ELEMENT: {
					Base value = test.xmllists.nointerfaces.data.Derived.readDerived_XmlContent(in);
					internalSkipUntilMatchingEndElement(in);
					return value;
				}

				case "names":
				case "values":
				case "other":
				case "optional":
				case "modes":
				case "numbers":
				case "caption":
				// A property of a value of exactly this type.
				break;

				default: {
					internalSkipUntilMatchingEndElement(in);
					if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
						// The only element, a value of an unknown type.
						return null;
					}
					// An unknown property of a value of exactly this type.
					break;
				}
			}
		}

		do {
			result.readFieldXmlElement(in, in.getLocalName());
		} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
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
			case NAMES__XML_ATTR: {
				setNames(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case VALUES__XML_ATTR: {
				setValues(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> de.haumacher.msgbuf.json.JsonUtil.parseJsonValue(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case OPTIONAL__XML_ATTR: {
				setOptional(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case MODES__XML_ATTR: {
				setModes(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> test.xmllists.nointerfaces.data.Mode.valueOfProtocol(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case NUMBERS__XML_ATTR: {
				setNumbers(java.util.Arrays.stream(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*")).map(x -> Integer.parseInt(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case LABEL__XML_ATTR: {
				setLabel(value);
				break;
			}
			default: {
				// Skip unknown attribute.
			}
		}
	}

	/** Reads the element under the cursor and assigns its contents to the field with the given name. */
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case NAMES__XML_ATTR: {
				setNames(internalReadXmlTextList(in).stream().map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case VALUES__XML_ATTR: {
				setValues(internalReadXmlTextList(in).stream().map(x -> de.haumacher.msgbuf.json.JsonUtil.parseJsonValue(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case RENAMED__XML_ATTR: {
				setRenamed(internalReadXmlTextList(in).stream().map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case OPTIONAL__XML_ATTR: {
				setOptional(internalReadXmlTextList(in).stream().map(x -> x).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case MODES__XML_ATTR: {
				setModes(internalReadXmlTextList(in).stream().map(x -> test.xmllists.nointerfaces.data.Mode.valueOfProtocol(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case NUMBERS__XML_ATTR: {
				String text = in.getElementText();
				setNumbers(java.util.Arrays.stream(text.isEmpty() ? new String[0] : text.split("\\s*,\\s*")).map(x -> Integer.parseInt(x)).collect(java.util.stream.Collectors.toList()));
				break;
			}
			case LABEL__XML_ATTR: {
				setLabel(in.getElementText());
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

	/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
	private static boolean internalIsXmlTextAttribute(String text) {
		return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
	}

	/** Whether the given values can be read back from a comma-separated attribute value. */
	private static boolean internalIsXmlTextListAttribute(java.util.List<String> texts) {
		String value = String.join(", ", texts);
		return internalIsXmlTextAttribute(value) && texts.equals(internalSplitXmlTextList(value));
	}

	private static java.util.List<String> internalSplitXmlTextList(String value) {
		return java.util.Arrays.asList(value.isEmpty() ? new String[0] : value.split("\\s*,\\s*"));
	}

	/** Reads the values from the element under the cursor, either one child element per value, or a comma-separated text. */
	private static java.util.List<String> internalReadXmlTextList(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		java.util.List<String> texts = new java.util.ArrayList<>();
		StringBuilder value = new StringBuilder();
		while (true) {
			switch (in.next()) {
				case javax.xml.stream.XMLStreamConstants.START_ELEMENT:
				texts.add(in.getElementText());
				break;
				case javax.xml.stream.XMLStreamConstants.CHARACTERS:
				case javax.xml.stream.XMLStreamConstants.CDATA:
				case javax.xml.stream.XMLStreamConstants.SPACE:
				case javax.xml.stream.XMLStreamConstants.ENTITY_REFERENCE:
				value.append(in.getText());
				break;
				case javax.xml.stream.XMLStreamConstants.END_ELEMENT:
				return texts.isEmpty() ? internalSplitXmlTextList(value.toString()) : texts;
			}
		}
	}

	/** Creates a new {@link Base} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Base readBase(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.xmllists.nointerfaces.data.Base.readBase_XmlContent(in);
	}

}
