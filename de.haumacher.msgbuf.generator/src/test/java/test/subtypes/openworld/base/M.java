package test.subtypes.openworld.base;

public interface M extends test.subtypes.openworld.base.K {

	/** Visitor interface for the {@link test.subtypes.openworld.base.M} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> {

		/** Visit case for {@link test.subtypes.openworld.base.N}.*/
		R visit(test.subtypes.openworld.base.N self, A arg) throws E;

		/** Fallback for visiting subtypes not known at compile time. */
		R visitDefault(test.subtypes.openworld.base.M self, A arg) throws E;

	}

	@Override
	test.subtypes.openworld.base.M setK(String value);

	@Override
	test.subtypes.openworld.base.M setS(String value);

	/** Reads a new instance from the given reader. */
	static test.subtypes.openworld.base.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.openworld.base.M result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case N.N__TYPE: result = test.subtypes.openworld.base.N.readN(in); break;
			default: {
				de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
				de.haumacher.msgbuf.data.Factory<? extends test.subtypes.openworld.base.S> factory = test.subtypes.openworld.base.S.REGISTRY.get(type);
				test.subtypes.openworld.base.S instance = factory == null ? null : factory.create();
				if (instance instanceof test.subtypes.openworld.base.M) {
					result = (test.subtypes.openworld.base.M) instance;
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

	/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.openworld.base.impl.M_Impl.readM_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
