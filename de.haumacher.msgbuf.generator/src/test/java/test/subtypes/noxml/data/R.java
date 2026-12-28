package test.subtypes.noxml.data;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable {

	/** Type codes for the {@link test.subtypes.noxml.data.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.noxml.data.R}. */
		R,

		/** Type literal for {@link test.subtypes.noxml.data.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.noxml.data.D}. */
		D,

		/** Type literal for {@link test.subtypes.noxml.data.C2}. */
		C_2,
		;

	}

	/**
	 * Creates a {@link test.subtypes.noxml.data.R} instance.
	 */
	static test.subtypes.noxml.data.R create() {
		return new test.subtypes.noxml.data.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.noxml.data.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** Identifier for the {@link test.subtypes.noxml.data.R} type in binary format. */
	static final int R__TYPE_ID = 1;

	/** Identifier for the property {@link #getA()} in binary format. */
	static final int A__ID = 1;

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.noxml.data.R setA(String value);

	@Override
	public test.subtypes.noxml.data.R registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.noxml.data.R unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.R readR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.noxml.data.R result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case R.R__TYPE: result = test.subtypes.noxml.data.R.readR(in); break;
				case C1.C_1__TYPE: result = test.subtypes.noxml.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.noxml.data.D.readD(in); break;
				case C2.C_2__TYPE: result = test.subtypes.noxml.data.C2.readC2(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.noxml.data.impl.R_Impl result = new test.subtypes.noxml.data.impl.R_Impl();
		result.readContent(in);
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.noxml.data.R} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.noxml.data.R readR(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noxml.data.R result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.noxml.data.R.R__TYPE_ID: result = test.subtypes.noxml.data.impl.R_Impl.readR_Content(in); break;
				case test.subtypes.noxml.data.C1.C_1__TYPE_ID: result = test.subtypes.noxml.data.impl.C1_Impl.readC1_Content(in); break;
				case test.subtypes.noxml.data.D.D__TYPE_ID: result = test.subtypes.noxml.data.impl.D_Impl.readD_Content(in); break;
				case test.subtypes.noxml.data.C2.C_2__TYPE_ID: result = test.subtypes.noxml.data.impl.C2_Impl.readC2_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.noxml.data.impl.R_Impl.readR_Content(in, field);
		}
		in.endObject();
		return result;
	}

}
