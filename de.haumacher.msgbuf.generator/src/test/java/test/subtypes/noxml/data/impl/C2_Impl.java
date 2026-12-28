package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.C2}.
 */
public class C2_Impl extends test.subtypes.noxml.data.impl.R_Impl implements test.subtypes.noxml.data.C2 {

	private final java.util.List<test.subtypes.noxml.data.R> _children = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.noxml.data.R>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.noxml.data.R element) {
			_listener.beforeAdd(C2_Impl.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.noxml.data.R element) {
			_listener.afterRemove(C2_Impl.this, CHILDREN__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(C2_Impl.this, CHILDREN__PROP);
		}
	};

	/**
	 * Creates a {@link C2_Impl} instance.
	 *
	 * @see test.subtypes.noxml.data.C2#create()
	 */
	public C2_Impl() {
		super();
	}

	@Override
	public TypeKind kind() {
		return TypeKind.C_2;
	}

	@Override
	public final java.util.List<test.subtypes.noxml.data.R> getChildren() {
		return _children;
	}

	@Override
	public test.subtypes.noxml.data.C2 setChildren(java.util.List<? extends test.subtypes.noxml.data.R> value) {
		internalSetChildren(value);
		return this;
	}

	/** Internal setter for {@link #getChildren()} without chain call utility. */
	protected final void internalSetChildren(java.util.List<? extends test.subtypes.noxml.data.R> value) {
		if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
		_children.clear();
		_children.addAll(value);
	}

	@Override
	public test.subtypes.noxml.data.C2 addChildren(test.subtypes.noxml.data.R value) {
		internalAddChildren(value);
		return this;
	}

	/** Implementation of {@link #addChildren(test.subtypes.noxml.data.R)} without chain call utility. */
	protected final void internalAddChildren(test.subtypes.noxml.data.R value) {
		_children.add(value);
	}

	@Override
	public final void removeChildren(test.subtypes.noxml.data.R value) {
		_children.remove(value);
	}

	@Override
	public test.subtypes.noxml.data.C2 setA(String value) {
		internalSetA(value);
		return this;
	}

	@Override
	public String jsonType() {
		return C_2__TYPE;
	}

	@SuppressWarnings("hiding")
	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			CHILDREN__PROP);
		java.util.List<String> tmp = new java.util.ArrayList<>();
		tmp.addAll(test.subtypes.noxml.data.impl.R_Impl.PROPERTIES);
		tmp.addAll(local);
		PROPERTIES = java.util.Collections.unmodifiableList(tmp);
	}

	@SuppressWarnings("hiding")
	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(test.subtypes.noxml.data.impl.R_Impl.TRANSIENT_PROPERTIES);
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
			case CHILDREN__PROP: return getChildren();
			default: return super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case CHILDREN__PROP: internalSetChildren(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.noxml.data.R.class, value)); break;
			default: super.set(field, value); break;
		}
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__PROP);
		out.beginArray();
		for (test.subtypes.noxml.data.R x : getChildren()) {
			if (test.subtypes.noxml.data.R.R__TYPE.equals(x.jsonType())) {
				x.writeTo(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case CHILDREN__PROP: {
				java.util.List<test.subtypes.noxml.data.R> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.noxml.data.R.readR(in));
				}
				in.endArray();
				setChildren(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	@Override
	public int typeId() {
		return C_2__TYPE_ID;
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(CHILDREN__ID);
		{
			java.util.List<test.subtypes.noxml.data.R> values = getChildren();
			out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
			for (test.subtypes.noxml.data.R x : values) {
				x.writeTo(out);
			}
			out.endArray();
		}
	}

	/** Helper for creating an object of type {@link test.subtypes.noxml.data.C2} from a polymorphic composition. */
	public static test.subtypes.noxml.data.C2 readC2_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.noxml.data.impl.C2_Impl result = new C2_Impl();
		result.readContent(in);
		return result;
	}

	/** Helper for writing a value of a field of type {@link test.subtypes.noxml.data.C2}, with type ID only for a value of a subtype. */
	public static void writeC2_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.noxml.data.C2 value) throws java.io.IOException {
		out.beginObject();
		((C2_Impl) value).writeFields(out);
		out.endObject();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case CHILDREN__ID: {
				in.beginArray();
				while (in.hasNext()) {
					addChildren(test.subtypes.noxml.data.R.readR(in));
				}
				in.endArray();
			}
			break;
			default: super.readField(in, field);
		}
	}

}
