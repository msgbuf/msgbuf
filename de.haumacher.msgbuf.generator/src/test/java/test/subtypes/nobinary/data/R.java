package test.subtypes.nobinary.data;

/**
 * Concrete root of a hierarchy.
 */
public interface R extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.subtypes.nobinary.data.R} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.subtypes.nobinary.data.R}. */
		R,

		/** Type literal for {@link test.subtypes.nobinary.data.C1}. */
		C_1,

		/** Type literal for {@link test.subtypes.nobinary.data.D}. */
		D,

		/** Type literal for {@link test.subtypes.nobinary.data.C2}. */
		C_2,
		;

	}

	/**
	 * Creates a {@link test.subtypes.nobinary.data.R} instance.
	 */
	static test.subtypes.nobinary.data.R create() {
		return new test.subtypes.nobinary.data.impl.R_Impl();
	}

	/** Identifier for the {@link test.subtypes.nobinary.data.R} type in JSON format. */
	String R__TYPE = "R";

	/** @see #getA() */
	String A__PROP = "a";

	/** The type code of this instance. */
	TypeKind kind();

	String getA();

	/**
	 * @see #getA()
	 */
	test.subtypes.nobinary.data.R setA(String value);

	@Override
	public test.subtypes.nobinary.data.R registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nobinary.data.R unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nobinary.data.R readR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.nobinary.data.R result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case R.R__TYPE: result = test.subtypes.nobinary.data.R.readR(in); break;
				case C1.C_1__TYPE: result = test.subtypes.nobinary.data.C1.readC1(in); break;
				case D.D__TYPE: result = test.subtypes.nobinary.data.D.readD(in); break;
				case C2.C_2__TYPE: result = test.subtypes.nobinary.data.C2.readC2(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.nobinary.data.impl.R_Impl result = new test.subtypes.nobinary.data.impl.R_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nobinary.data.impl.R_Impl.readR_XmlContent(in);
	}

}
