package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.K}.
 */
public class K_Impl extends test.subtypes.noxml.data.impl.S_Impl implements test.subtypes.noxml.data.K {

	private String _k = null;

	/**
	 * Creates a {@link K_Impl} instance.
	 *
	 * @see test.subtypes.noxml.data.K#create()
	 */
	public K_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.K;
	}

	@Override
	public final String getK() {
		return _k;
	}

	@Override
	public test.subtypes.noxml.data.K setK(String value) {
		internalSetK(value);
		return this;
	}

	/** Internal setter for {@link #getK()} without chain call utility. */
	protected final void internalSetK(String value) {
		_listener.beforeSet(this, K__PROP, value);
		_k = value;
		_listener.afterChanged(this, K__PROP);
	}

	@Override
	public final boolean hasK() {
		return _k != null;
	}

	@Override
	public test.subtypes.noxml.data.K setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return K__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			K__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.noxml.data.impl.S_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.noxml.data.impl.S_Impl.TRANSIENT_PROPERTIES);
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
			case K__PROP: return getK();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case K__PROP: internalSetK((String) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasK()) {
			out.name(K__PROP);
			out.value(getK());
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case K__PROP: setK(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return K__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasK()) {
			out.name(K__ID);
			out.value(getK());
		}
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.K} from a polymorphic composition. */
	public static test.subtypes.noxml.data.K readK_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.K_Impl result = new K_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.K}, if the name of its first field has already been read (negative, if there is no field). */
	public static test.subtypes.noxml.data.K readK_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		test.subtypes.noxml.data.impl.K_Impl result = new K_Impl();
		if (field >= 0) {
			result.readField(in, field);
		}
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case K__ID: setK(in.nextString()); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.noxml.data.S.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
