package test.subtypes.openworld.ext;

/**
 * Extends a concrete message below an abstract root.
 */
public interface ExtK extends test.subtypes.openworld.base.K {

	/** Extended visitor that can handle {@link ExtK}. */
	public interface Visitor<R,A,E extends Throwable> extends test.subtypes.openworld.base.S.Visitor<R,A,E> {

		/** Visit case for {@link ExtK}. */
		R visit(test.subtypes.openworld.ext.ExtK self, A arg) throws E;

	}

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtK} instance.
	 */
	static test.subtypes.openworld.ext.ExtK create() {
		return new test.subtypes.openworld.ext.impl.ExtK_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtK} type in JSON format. */
	String EXT_K__TYPE = "ExtK";

	/** @see #getV() */
	String V__PROP = "v";

	int getV();

	/**
	 * @see #getV()
	 */
	test.subtypes.openworld.ext.ExtK setV(int value);

	@Override
	test.subtypes.openworld.ext.ExtK setK(String value);

	@Override
	test.subtypes.openworld.ext.ExtK setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtK readExtK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.impl.ExtK_Impl result = new test.subtypes.openworld.ext.impl.ExtK_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtK} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtK readExtK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtK_Impl.readExtK_XmlContent(in);
	}

}
