package test.subtypes.openworld.base;

/**
 * Abstract message below a concrete message.
 */
public interface B extends test.subtypes.openworld.base.C1 {

	/** Visitor interface for the {@link test.subtypes.openworld.base.B} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.openworld.base.D}.*/
		R visit(test.subtypes.openworld.base.D self, A arg) throws E;

		/** Fallback for visiting subtypes not known at compile time. */
		R visitDefault(test.subtypes.openworld.base.B self, A arg) throws E;

	}

	/** @see #getInner() */
	String INNER__PROP = "inner";

	/**
	 * Referencing the root recursively.
	 */
	test.subtypes.openworld.base.R getInner();

	/**
	 * @see #getInner()
	 */
	test.subtypes.openworld.base.B setInner(test.subtypes.openworld.base.R value);

	/**
	 * Checks, whether {@link #getInner()} has a value.
	 */
	boolean hasInner();

	@Override
	test.subtypes.openworld.base.B setC(int value);

	@Override
	test.subtypes.openworld.base.B setB(String value);

	@Override
	test.subtypes.openworld.base.B setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.base.B result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case D.D__TYPE: result = test.subtypes.openworld.base.D.readD(in); break;
			default: {
				de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.R> factory = test.subtypes.openworld.base.R.REGISTRY.get(type);
				test.subtypes.openworld.base.R instance = factory == null ? null : factory.create();
				if (instance instanceof test.subtypes.openworld.base.B) {
					result = (test.subtypes.openworld.base.B) instance;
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

	/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.B_Impl.readB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
