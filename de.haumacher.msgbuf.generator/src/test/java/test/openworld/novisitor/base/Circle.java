package test.openworld.novisitor.base;

public interface Circle extends test.openworld.novisitor.base.Shape {

	/**
	 * Creates a {@link test.openworld.novisitor.base.Circle} instance.
	 */
	static test.openworld.novisitor.base.Circle create() {
		return new test.openworld.novisitor.base.impl.Circle_Impl();
	}

	/** Identifier for the {@link test.openworld.novisitor.base.Circle} type in JSON format. */
	String CIRCLE__TYPE = "Circle";

	/** @see #getRadius() */
	String RADIUS__PROP = "radius";

	int getRadius();

	/**
	 * @see #getRadius()
	 */
	test.openworld.novisitor.base.Circle setRadius(int value);

	@Override
	test.openworld.novisitor.base.Circle setName(String value);

	/** Reads a new instance from the given reader. */
	static test.openworld.novisitor.base.Circle readCircle(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.novisitor.base.Circle result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case Circle.CIRCLE__TYPE: result = test.openworld.novisitor.base.Circle.readCircle(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.novisitor.base.Shape> factory = test.openworld.novisitor.base.Shape.REGISTRY.get(type);
					test.openworld.novisitor.base.Shape instance = factory == null ? null : factory.create();
					if (instance instanceof test.openworld.novisitor.base.Circle) {
						result = (test.openworld.novisitor.base.Circle) instance;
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

		test.openworld.novisitor.base.impl.Circle_Impl result = new test.openworld.novisitor.base.impl.Circle_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link Circle} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Circle readCircle(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.novisitor.base.impl.Circle_Impl.readCircle_XmlContent(in);
	}

}
