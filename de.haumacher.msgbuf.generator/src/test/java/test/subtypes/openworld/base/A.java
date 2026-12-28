package test.subtypes.openworld.base;

/**
 * Abstract message below a concrete root.
 */
public interface A extends test.subtypes.openworld.base.R {

	/** Visitor interface for the {@link test.subtypes.openworld.base.A} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.openworld.base.C1}.*/
		R visit(test.subtypes.openworld.base.C1 self, A arg) throws E;

		/** Fallback for visiting subtypes not known at compile time. */
		R visitDefault(test.subtypes.openworld.base.A self, A arg) throws E;

	}

	/** @see #getB() */
	String B__PROP = "b";

	String getB();

	/**
	 * @see #getB()
	 */
	test.subtypes.openworld.base.A setB(String value);

	@Override
	test.subtypes.openworld.base.A setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.A readA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.base.A result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case C1.C_1__TYPE: result = test.subtypes.openworld.base.C1.readC1(in); break;
			case D.D__TYPE: result = test.subtypes.openworld.base.D.readD(in); break;
			default: {
				de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
				test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
				if (instance instanceof test.subtypes.openworld.base.A) {
					result = (test.subtypes.openworld.base.A) instance;
					result.readContent(in);
				} else {
					in.skipValue();
					result = null;
				}
			} break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.A_Impl.readA_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
