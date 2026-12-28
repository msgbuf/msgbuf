package test.subtypes.openworld.ext;

/**
 * Extends an abstract message below the concrete root.
 */
public interface ExtA extends test.subtypes.openworld.base.A {

	/** Extended visitor that can handle {@link ExtA}. */
	public interface Visitor<R,A,E extends Throwable> extends test.subtypes.openworld.base.A.Visitor<R,A,E> {

		/** Visit case for {@link ExtA}. */
		R visit(test.subtypes.openworld.ext.ExtA self, A arg) throws E;

	}

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtA} instance.
	 */
	static test.subtypes.openworld.ext.ExtA create() {
		return new test.subtypes.openworld.ext.impl.ExtA_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtA} type in JSON format. */
	String EXT_A__TYPE = "ExtA";

	/** @see #getY() */
	String Y__PROP = "y";

	int getY();

	/**
	 * @see #getY()
	 */
	test.subtypes.openworld.ext.ExtA setY(int value);

	@Override
	test.subtypes.openworld.ext.ExtA setB(String value);

	@Override
	test.subtypes.openworld.ext.ExtA setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtA readExtA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.impl.ExtA_Impl result = new test.subtypes.openworld.ext.impl.ExtA_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtA} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtA readExtA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtA_Impl.readExtA_XmlContent(in);
	}

}
