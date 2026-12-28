package test.openworld.base;

/**
 * A simple text event.
 */
public interface TextEvent extends test.openworld.base.SSEEvent {

	/**
	 * Creates a {@link test.openworld.base.TextEvent} instance.
	 */
	static test.openworld.base.TextEvent create() {
		return new test.openworld.base.impl.TextEvent_Impl();
	}

	/** Identifier for the {@link test.openworld.base.TextEvent} type in JSON format. */
	String TEXT_EVENT__TYPE = "TextEvent";

	/** @see #getText() */
	String TEXT__PROP = "text";

	/**
	 * The text content.
	 */
	String getText();

	/**
	 * @see #getText()
	 */
	test.openworld.base.TextEvent setText(String value);

	@Override
	test.openworld.base.TextEvent setTimestamp(long value);

	/** Reads a new instance from the given reader. */
	static test.openworld.base.TextEvent readTextEvent(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
			// A value of a subtype with its type.
			test.openworld.base.TextEvent result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case TextEvent.TEXT_EVENT__TYPE: result = test.openworld.base.TextEvent.readTextEvent(in); break;
				default: {
					de.haumacher.msgbuf.data.TypeRegistryLoader.ensureLoaded();
					de.haumacher.msgbuf.data.Factory<? extends test.openworld.base.SSEEvent> factory = test.openworld.base.SSEEvent.REGISTRY.get(type);
					test.openworld.base.SSEEvent instance = factory == null ? null : factory.create();
					if (instance instanceof test.openworld.base.TextEvent) {
						result = (test.openworld.base.TextEvent) instance;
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

		test.openworld.base.impl.TextEvent_Impl result = new test.openworld.base.impl.TextEvent_Impl();
		result.readContent(in);
		return result;
	}

	/** Creates a new {@link TextEvent} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static TextEvent readTextEvent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.openworld.base.impl.TextEvent_Impl.readTextEvent_XmlContent(in);
	}

}
