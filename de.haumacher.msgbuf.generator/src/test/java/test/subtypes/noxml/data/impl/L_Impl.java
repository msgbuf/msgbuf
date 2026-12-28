package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.L}.
 */
public class L_Impl extends test.subtypes.noxml.data.impl.K_Impl implements test.subtypes.noxml.data.L {

	private String _l = "";

	/**
	 * Creates a {@link L_Impl} instance.
	 *
	 * @see test.subtypes.noxml.data.L#create()
	 */
	public L_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.L;
	}

	@Override
	public final String getL() {
		return _l;
	}

	@Override
	public test.subtypes.noxml.data.L setL(String value) {
		internalSetL(value);
		return this;
	}

	/** Internal setter for {@link #getL()} without chain call utility. */
	protected final void internalSetL(String value) {
		_listener.beforeSet(this, L__PROP, value);
		_l = value;
		_listener.afterChanged(this, L__PROP);
	}

	@Override
	public test.subtypes.noxml.data.L setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.L setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public String jsonType() {
		return L__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			L__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.noxml.data.impl.K_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.noxml.data.impl.K_Impl.TRANSIENT_PROPERTIES);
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
			case L__PROP: return getL();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case L__PROP: internalSetL((String) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(L__PROP);
		out.value(getL());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case L__PROP: setL(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return L__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(L__ID);
		out.value(getL());
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.L} from a polymorphic composition. */
	public static test.subtypes.noxml.data.L readL_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.L_Impl result = new L_Impl();
		result.readContent(in);
		return result;
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case L__ID: setL(in.nextString()); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.noxml.data.S.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
