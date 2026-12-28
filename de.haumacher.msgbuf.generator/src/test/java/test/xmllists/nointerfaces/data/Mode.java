package test.xmllists.nointerfaces.data;

public enum Mode implements de.haumacher.msgbuf.data.ProtocolEnum {

	PLAIN("PLAIN"),

	/**
	 * A protocol name that would be split in the attribute form.
	 */
	SWITCHED("on, off"),

	;

	private final String _protocolName;

	private Mode(String protocolName) {
		_protocolName = protocolName;
	}

	/**
	 * The protocol name of a {@link Mode} constant.
	 *
	 * @see #valueOfProtocol(String)
	 */
	@Override
	public String protocolName() {
		return _protocolName;
	}

	/** Looks up a {@link Mode} constant by it's protocol name. */
	public static Mode valueOfProtocol(String protocolName) {
		if (protocolName == null) { return null; }
		switch (protocolName) {
			case "PLAIN": return PLAIN;
			case "on, off": return SWITCHED;
		}
		return PLAIN;
	}

	/** Writes this instance to the given output. */
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		out.value(protocolName());
	}

	/** Reads a new instance from the given reader. */
	public static Mode readMode(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		return valueOfProtocol(in.nextString());
	}

	/** Writes this instance to the given binary output. */
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		switch (this) {
			case PLAIN: out.value(1); break;
			case SWITCHED: out.value(2); break;
			default: out.value(0);
		}
	}

	/** Reads a new instance from the given binary reader. */
	public static Mode readMode(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		switch (in.nextInt()) {
			case 1: return PLAIN;
			case 2: return SWITCHED;
			default: return PLAIN;
		}
	}
}
