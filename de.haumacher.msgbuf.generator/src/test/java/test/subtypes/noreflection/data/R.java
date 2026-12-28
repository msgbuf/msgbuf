package test.subtypes.noreflection.data;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.noreflection.data.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.noreflection.data.R}. */
		R,

		/** Type literal for {@link test.subtypes.noreflection.data.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.noreflection.data.D}. */
		D,

		/** Type literal for {@link test.subtypes.noreflection.data.C2}. */
		C_2,
		;

	}

	/**
	 * Creates a {@link test.subtypes.noreflection.data.R} instance.
	 */
	static test.subtypes.noreflection.data.R create() {
		return new test.subtypes.noreflection.data.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.noreflection.data.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** Identifier for the {@link test.subtypes.noreflection.data.R} type in binary format. */
	static final int R__TYPE_ID = 1;

	/** Identifier for the property {@link #getA()} in binary format. */
	static final int A__ID = 1;

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.noreflection.data.R setA(String value);

	/** The type identifier for this concrete subtype. */
	String jsonType();

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.R readR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.noreflection.data.R result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case R.R__TYPE: result = test.subtypes.noreflection.data.R.readR(in); break;
				case C1.C_1__TYPE: result = test.subtypes.noreflection.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.noreflection.data.D.readD(in); break;
				case C2.C_2__TYPE: result = test.subtypes.noreflection.data.C2.readC2(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.noreflection.data.impl.R_Impl result = new test.subtypes.noreflection.data.impl.R_Impl();
		result.readContent(in);
		return result;
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.noreflection.data.R} hierarchy. */
	abstract int typeId();

	/** Reads a new instance from the given reader. */
	static test.subtypes.noreflection.data.R readR(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.noreflection.data.R result;
		int field = in.hasNext() ? in.nextName() : -1;
		if (field == 0) {
			int type = in.nextInt();
			switch (type) {
				case test.subtypes.noreflection.data.R.R__TYPE_ID: result = test.subtypes.noreflection.data.impl.R_Impl.readR_Content(in); break;
				case test.subtypes.noreflection.data.C1.C_1__TYPE_ID: result = test.subtypes.noreflection.data.impl.C1_Impl.readC1_Content(in); break;
				case test.subtypes.noreflection.data.D.D__TYPE_ID: result = test.subtypes.noreflection.data.impl.D_Impl.readD_Content(in); break;
				case test.subtypes.noreflection.data.C2.C_2__TYPE_ID: result = test.subtypes.noreflection.data.impl.C2_Impl.readC2_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
		} else {
			// A value of exactly this type.
			result = test.subtypes.noreflection.data.impl.R_Impl.readR_Content(in, field);
		}
		in.endObject();
		return result;
	}

	/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.noreflection.data.impl.R_Impl.readR_XmlContent(in);
	}

}
