package test.subtypes.openworld.ext;

public interface ExtLone extends test.subtypes.openworld.base.Lone {

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtLone} instance.
	 */
	static test.subtypes.openworld.ext.ExtLone create() {
		return new test.subtypes.openworld.ext.impl.ExtLone_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtLone} type in JSON format. */
	String EXT_LONE__TYPE = "ExtLone";

	/** @see #getW() */
	String W__PROP = "w";

	int getW();

	/**
	 * @see #getW()
	 */
	test.subtypes.openworld.ext.ExtLone setW(int value);

	@Override
	test.subtypes.openworld.ext.ExtLone setX(int value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtLone readExtLone(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.impl.ExtLone_Impl result = new test.subtypes.openworld.ext.impl.ExtLone_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtLone} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtLone readExtLone(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtLone_Impl.readExtLone_XmlContent(in);
	}

}
