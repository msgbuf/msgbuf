package test.subtypes.openworld.ext;

/**
 * Extends the concrete root of the other file.
 */
public interface ExtR extends test.subtypes.openworld.base.R {

	/**
	 * Creates a {@link test.subtypes.openworld.ext.ExtR} instance.
	 */
	static test.subtypes.openworld.ext.ExtR create() {
		return new test.subtypes.openworld.ext.impl.ExtR_Impl();
	}

	/** Identifier for the {@link test.subtypes.openworld.ext.ExtR} type in JSON format. */
	String EXT_R__TYPE = "ExtR";

	/** @see #getX() */
	String X__PROP = "x";

	int getX();

	/**
	 * @see #getX()
	 */
	test.subtypes.openworld.ext.ExtR setX(int value);

	@Override
	test.subtypes.openworld.ext.ExtR setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtR readExtR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.subtypes.openworld.ext.ExtR result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case ExtR.EXT_R__TYPE: result = test.subtypes.openworld.ext.ExtR.readExtR(in); break;
				case ExtD.EXT_D__TYPE: result = test.subtypes.openworld.ext.ExtD.readExtD(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		test.subtypes.openworld.ext.impl.ExtR_Impl result = new test.subtypes.openworld.ext.impl.ExtR_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link ExtR} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtR readExtR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtR_Impl.readExtR_XmlContent(in);
	}

}
