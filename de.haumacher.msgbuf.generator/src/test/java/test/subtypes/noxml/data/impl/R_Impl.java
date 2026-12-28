package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.R}.
 */
public class R_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.noxml.data.R {

	private String _a = "";

	/**
	 * Creates a {@link R_Impl} instance.
	 *
	 * @see test.subtypes.noxml.data.R#create()
	 */
	public R_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.R;
	}

	@Override
	public final String getA() {
		return _a;
	}

	@Override
	public test.subtypes.noxml.data.R setA(String value) {
		internalSetA(value);
		return this;
	}

	/** Internal setter for {@link #getA()} without chain call utility. */
	protected final void internalSetA(String value) {
		_listener.beforeSet(this, A__PROP, value);
		_a = value;
		_listener.afterChanged(this, A__PROP);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.noxml.data.R registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.noxml.data.R unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return R__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			A__PROP);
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
			case A__PROP: return getA();
			default: return test.subtypes.noxml.data.R.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case A__PROP: internalSetA((String) value); break;
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(A__PROP);
		out.value(getA());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case A__PROP: setA(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return R__TYPE_ID;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		int typeId = typeId();
		if (typeId != R__TYPE_ID) {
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
		out.name(A__ID);
		out.value(getA());
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.R} from a polymorphic composition. */
	public static test.subtypes.noxml.data.R readR_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.R_Impl result = new R_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.R}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.subtypes.noxml.data.R readR_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.subtypes.noxml.data.impl.R_Impl result = new R_Impl();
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
			case A__ID: setA(in.nextString()); break;
			default: in.skipValue(); 
		}
	}

}
