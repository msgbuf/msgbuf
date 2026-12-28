package test.subtypes.nojson.data;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.nojson.data.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.nojson.data.R}. */
		R,

		/** Type literal for {@link test.subtypes.nojson.data.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.nojson.data.D}. */
		D,

		/** Type literal for {@link test.subtypes.nojson.data.C2}. */
		C_2,
		;

	}

	/**
	 * Creates a {@link test.subtypes.nojson.data.R} instance.
	 */
	static test.subtypes.nojson.data.R create() {
		return new test.subtypes.nojson.data.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.nojson.data.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** Identifier for the {@link test.subtypes.nojson.data.R} type in binary format. */
	static final int R__TYPE_ID = 1;

	/** Identifier for the property {@link #getA()} in binary format. */
	static final int A__ID = 1;

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.nojson.data.R setA(String value);

	@Override
	public test.subtypes.nojson.data.R registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nojson.data.R unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nojson.data.R} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.nojson.data.R readR(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nojson.data.R result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.nojson.data.R.R__TYPE_ID: result = test.subtypes.nojson.data.impl.R_Impl.readR_Content(in); break;
				case test.subtypes.nojson.data.C1.C_1__TYPE_ID: result = test.subtypes.nojson.data.impl.C1_Impl.readC1_Content(in); break;
				case test.subtypes.nojson.data.D.D__TYPE_ID: result = test.subtypes.nojson.data.impl.D_Impl.readD_Content(in); break;
				case test.subtypes.nojson.data.C2.C_2__TYPE_ID: result = test.subtypes.nojson.data.impl.C2_Impl.readC2_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.nojson.data.impl.R_Impl.readR_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nojson.data.impl.R_Impl.readR_XmlContent(in);
	}

}
