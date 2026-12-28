package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.B}.
 */
public abstract class B_Impl extends test.subtypes.noxml.data.impl.C1_Impl implements test.subtypes.noxml.data.B {

	private test.subtypes.noxml.data.R _inner = null;

	/**
	 * Creates a {@link B_Impl} instance.
	 */
	public B_Impl() {
		super();
	}

	@Override
	public final test.subtypes.noxml.data.R getInner() {
		return _inner;
	}

	@Override
	public test.subtypes.noxml.data.B setInner(test.subtypes.noxml.data.R value) {
		internalSetInner(value);
		return this;
	}

	/** Internal setter for {@link #getInner()} without chain call utility. */
	protected final void internalSetInner(test.subtypes.noxml.data.R value) {
		_listener.beforeSet(this, INNER__PROP, value);
		_inner = value;
		_listener.afterChanged(this, INNER__PROP);
	}

	@Override
	public final boolean hasInner() {
		return _inner != null;
	}

	@Override
	public test.subtypes.noxml.data.B setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.B setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.B setA(String value) {
		internalSetA(value);
		return this;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			INNER__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.noxml.data.impl.C1_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.noxml.data.impl.C1_Impl.TRANSIENT_PROPERTIES);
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
			case INNER__PROP: return getInner();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case INNER__PROP: internalSetInner((test.subtypes.noxml.data.R) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__PROP);
			if (test.subtypes.noxml.data.R.R__TYPE.equals(getInner().jsonType())) {
				getInner().writeTo(out);
			} else {
				out.beginArray();
				out.value(getInner().jsonType());
				getInner().writeContent(out);
				out.endArray();
			}
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case INNER__PROP: setInner(test.subtypes.noxml.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasInner()) {
			out.name(INNER__ID);
			getInner().writeTo(out);
		}
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case INNER__ID: setInner(test.subtypes.noxml.data.R.readR(in)); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.noxml.data.A.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.noxml.data.B.Visitor<R,A,E>) v, arg);
	}

}
