package test.subtypes.openworld.ext;

public interface ExtD extends test.subtypes.openworld.ext.ExtB {

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtD} instance.
	 */
	static test.subtypes.openworld.ext.ExtD create() {
		return new test.subtypes.openworld.ext.impl.ExtD_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtD} type in JSON format. */
	String EXT_D__TYPE = "ExtD";

	@Override
	test.subtypes.openworld.ext.ExtD setZ(String value);

	@Override
	test.subtypes.openworld.ext.ExtD setX(int value);

	@Override
	test.subtypes.openworld.ext.ExtD setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtD readExtD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.impl.ExtD_Impl result = new test.subtypes.openworld.ext.impl.ExtD_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtD} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtD readExtD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtD_Impl.readExtD_XmlContent(in);
	}

}
