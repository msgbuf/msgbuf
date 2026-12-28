package test.subtypes.openworld.ext;

/**
 * An abstract message below an extension.
 */
public interface ExtB extends test.subtypes.openworld.ext.ExtR {

	/** Visitor interface for the {@link test.subtypes.openworld.ext.ExtB} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.openworld.ext.ExtD}.*/
		R visit(test.subtypes.openworld.ext.ExtD self, A arg) throws E;

	}

	/** @see #getZ() */
	String Z__PROP = "z";

	String getZ();

	/**
	 * @see #getZ()
	 */
	test.subtypes.openworld.ext.ExtB setZ(String value);

	@Override
	test.subtypes.openworld.ext.ExtB setX(int value);

	@Override
	test.subtypes.openworld.ext.ExtB setA(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.ext.ExtB readExtB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.ext.ExtB result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case ExtD.EXT_D__TYPE: result = test.subtypes.openworld.ext.ExtD.readExtD(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	/** Creates a new {@link ExtB} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtB readExtB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.ext.impl.ExtB_Impl.readExtB_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
