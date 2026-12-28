package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.D}.
 */
public class D_Impl extends test.subtypes.noxml.data.impl.B_Impl implements test.subtypes.noxml.data.D {

	private int _d = 0;

	/**
	 * Creates a {@link D_Impl} instance.
	 *
	 * @see test.subtypes.noxml.data.D#create()
	 */
	public D_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.D;
	}

	@Override
	public final int getD() {
		return _d;
	}

	@Override
	public test.subtypes.noxml.data.D setD(int value) {
		internalSetD(value);
		return this;
	}

	/** Internal setter for {@link #getD()} without chain call utility. */
	protected final void internalSetD(int value) {
		_listener.beforeSet(this, D__PROP, value);
		_d = value;
		_listener.afterChanged(this, D__PROP);
	}

	@Override
	public test.subtypes.noxml.data.D setInner(test.subtypes.noxml.data.R value) {
		internalSetInner(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.D setC(int value) {
		internalSetC(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.D setB(String value) {
		internalSetB(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.D setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return D__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			D__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.noxml.data.impl.B_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.noxml.data.impl.B_Impl.TRANSIENT_PROPERTIES);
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
			case D__PROP: return getD();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case D__PROP: internalSetD((int) value); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__PROP);
		out.value(getD());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case D__PROP: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return D__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(D__ID);
		out.value(getD());
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.D} from a polymorphic composition. */
	public static test.subtypes.noxml.data.D readD_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.D_Impl result = new D_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.noxml.data.D}, with type ID only for a value of a subtype. */
	public static void writeD_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.noxml.data.D value) throws java.io.IOException {
		out.beginObject();
		((D_Impl) value).writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case D__ID: setD(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	@Override
	public <R,A,E extends Throwable> R visit(test.subtypes.noxml.data.B.Visitor<R,A,E> v, A arg) throws E {
		return v.visit(this, arg);
	}

}
