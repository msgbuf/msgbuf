package test.nointerfaces;

/**
 * An abstract base class for all shapes
 */
public abstract class Shape extends de.haumacher.msgbuf.data.AbstractDataObject implements de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

	/** Type codes for the {@link test.nointerfaces.Shape} hierarchy. */
	public enum TypeKind {

		/** Type literal for {@link test.nointerfaces.Circle}. */
		CIRCLE,

		/** Type literal for {@link test.nointerfaces.Rectangle}. */
		RECTANGLE,

		/** Type literal for {@link test.nointerfaces.Group}. */
		GROUP,

		/** Type literal for {@link test.nointerfaces.Car}. */
		CAR,
		;

	}

	/** Visitor interface for the {@link test.nointerfaces.Shape} hierarchy.*/
	public interface Visitor<R,A,E extends Throwable> extends test.nointerfaces.AtomicShape.Visitor<R,A,E> {

		/** Visit case for {@link test.nointerfaces.Group}.*/
		R visit(test.nointerfaces.Group self, A arg) throws E;

		/** Visit case for {@link test.nointerfaces.Car}.*/
		R visit(test.nointerfaces.Car self, A arg) throws E;

	}

	/** @see #getXCoordinate() */
	public static final String X_COORDINATE__PROP = "x";

	/** @see #getYCoordinate() */
	public static final String Y_COORDINATE__PROP = "y";

	/** Identifier for the property {@link #getXCoordinate()} in binary format. */
	static final int X_COORDINATE__ID = 1;

	/** Identifier for the property {@link #getYCoordinate()} in binary format. */
	static final int Y_COORDINATE__ID = 2;

	private int _xCoordinate = 0;

	private int _yCoordinate = 0;

	/**
	 * Creates a {@link Shape} instance.
	 */
	protected Shape() {
		super();
	}

	/** The type code of this instance. */
	public abstract TypeKind kind();

	/**
	 * X coordinate of the origin of the coordinate system of this {@link Shape}.
	 */
	public final int getXCoordinate() {
		return _xCoordinate;
	}

	/**
	 * @see #getXCoordinate()
	 */
	public test.nointerfaces.Shape setXCoordinate(int value) {
		internalSetXCoordinate(value);
		return this;
	}

	/** Internal setter for {@link #getXCoordinate()} without chain call utility. */
	protected final void internalSetXCoordinate(int value) {
		_listener.beforeSet(this, X_COORDINATE__PROP, value);
		_xCoordinate = value;
		_listener.afterChanged(this, X_COORDINATE__PROP);
	}

	/**
	 * Y coordinate of the origin of the coordinate system of this {@link Shape}.
	 */
	public final int getYCoordinate() {
		return _yCoordinate;
	}

	/**
	 * @see #getYCoordinate()
	 */
	public test.nointerfaces.Shape setYCoordinate(int value) {
		internalSetYCoordinate(value);
		return this;
	}

	/** Internal setter for {@link #getYCoordinate()} without chain call utility. */
	protected final void internalSetYCoordinate(int value) {
		_listener.beforeSet(this, Y_COORDINATE__PROP, value);
		_yCoordinate = value;
		_listener.afterChanged(this, Y_COORDINATE__PROP);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.nointerfaces.Shape registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.nointerfaces.Shape unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			X_COORDINATE__PROP, 
			Y_COORDINATE__PROP);
		PROPERTIES = java.util.Collections.unmodifiableList(local);
	}

	static final java.util.Set<String> TRANSIENT_PROPERTIES;
	static {
		java.util.HashSet<String> tmp = new java.util.HashSet<>();
		tmp.addAll(java.util.Arrays.asList(
				));
		TRANSIENT_PROPERTIES = java.util.Collections.unmodifiableSet(tmp);
	}

	@Override
	public java.util.List<String> properties() {
		return PROPERTIES;
	}

	@Override
	public java.util.Set<String> transientProperties() {
		return TRANSIENT_PROPERTIES;
	}

	@Override
	public Object get(String field) {
		switch (field) {
			case X_COORDINATE__PROP: return getXCoordinate();
			case Y_COORDINATE__PROP: return getYCoordinate();
			default: return null;
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case X_COORDINATE__PROP: internalSetXCoordinate((int) value); break;
			case Y_COORDINATE__PROP: internalSetYCoordinate((int) value); break;
		}
	}

	/** Reads a new instance from the given reader. */
	public static test.nointerfaces.Shape readShape(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.nointerfaces.Shape result;
		in.beginArray();
		String type = in.nextString();
		switch (type) {
			case Circle.CIRCLE__TYPE: result = test.nointerfaces.Circle.readCircle(in); break;
			case Rectangle.RECTANGLE__TYPE: result = test.nointerfaces.Rectangle.readRectangle(in); break;
			case Group.GROUP__TYPE: result = test.nointerfaces.Group.readGroup(in); break;
			case Car.CAR__TYPE: result = test.nointerfaces.Car.readCar(in); break;
			default: in.skipValue(); result = null; break;
		}
		in.endArray();
		return result;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		out.beginArray();
		out.value(jsonType());
		writeContent(out);
		out.endArray();
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		out.name(X_COORDINATE__PROP);
		out.value(getXCoordinate());
		out.name(Y_COORDINATE__PROP);
		out.value(getYCoordinate());
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case X_COORDINATE__PROP: setXCoordinate(in.nextInt()); break;
			case Y_COORDINATE__PROP: setYCoordinate(in.nextInt()); break;
			default: super.readField(in, field);
		}
	}

	/** The binary identifier for this concrete type in the polymorphic {@link test.nointerfaces.Shape} hierarchy. */
	abstract int typeId();

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
		out.name(0);
		out.value(typeId());
		writeFields(out);
		out.endObject();
	}

	/**
	 * Serializes all fields of this instance to the given binary output.
	 *
	 * @param out
	 *        The binary output to write to.
	 * @throws java.io.IOException If writing fails.
	 */
	protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.name(X_COORDINATE__ID);
		out.value(getXCoordinate());
		out.name(Y_COORDINATE__ID);
		out.value(getYCoordinate());
	}

	/** Reads a new instance from the given reader. */
	public static test.nointerfaces.Shape readShape(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		int typeField = in.nextName();
		assert typeField == 0;
		int type = in.nextInt();
		test.nointerfaces.Shape result;
		switch (type) {
			case test.nointerfaces.Circle.CIRCLE__TYPE_ID: result = test.nointerfaces.Circle.readCircle_Content(in); break;
			case test.nointerfaces.Rectangle.RECTANGLE__TYPE_ID: result = test.nointerfaces.Rectangle.readRectangle_Content(in); break;
			case test.nointerfaces.Group.GROUP__TYPE_ID: result = test.nointerfaces.Group.readGroup_Content(in); break;
			case test.nointerfaces.Car.CAR__TYPE_ID: result = test.nointerfaces.Car.readCar_Content(in); break;
			default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
		}
		in.endObject();
		return result;
	}

	/** Helper for reading all fields of this instance. */
	protected final void readContent(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		while (in.hasNext()) {
			int field = in.nextName();
			readField(in, field);
		}
	}

	/** Consumes the value for the field with the given ID and assigns its value. */
	protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
		switch (field) {
			case X_COORDINATE__ID: setXCoordinate(in.nextInt()); break;
			case Y_COORDINATE__ID: setYCoordinate(in.nextInt()); break;
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.nointerfaces.Shape} type. */
	public static final String SHAPE__XML_ELEMENT = "shape";

	/** XML attribute or element name of a {@link #getXCoordinate} property. */
	private static final String X_COORDINATE__XML_ATTR = "x";

	/** XML attribute or element name of a {@link #getYCoordinate} property. */
	private static final String Y_COORDINATE__XML_ATTR = "y";

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		out.writeAttribute(X_COORDINATE__XML_ATTR, Integer.toString(getXCoordinate()));
		out.writeAttribute(Y_COORDINATE__XML_ATTR, Integer.toString(getYCoordinate()));
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		// No element fields.
	}

	/** Creates a new {@link test.nointerfaces.Shape} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Shape readShape_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		switch (in.getLocalName()) {
			case Circle.CIRCLE__XML_ELEMENT: {
				return test.nointerfaces.Circle.readCircle_XmlContent(in);
			}

			case Rectangle.RECTANGLE__XML_ELEMENT: {
				return test.nointerfaces.Rectangle.readRectangle_XmlContent(in);
			}

			case Group.GROUP__XML_ELEMENT: {
				return test.nointerfaces.Group.readGroup_XmlContent(in);
			}

			case Car.CAR__XML_ELEMENT: {
				return test.nointerfaces.Car.readCar_XmlContent(in);
			}

			default: {
				internalSkipUntilMatchingEndElement(in);
				return null;
			}
		}
	}

	/** Reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	protected final void readContentXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		for (int n = 0, cnt = in.getAttributeCount(); n < cnt; n++) {
			String name = in.getAttributeLocalName(n);
			String value = in.getAttributeValue(n);

			readFieldXmlAttribute(name, value);
		}
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}
			assert event == javax.xml.stream.XMLStreamConstants.START_ELEMENT;

			String localName = in.getLocalName();
			readFieldXmlElement(in, localName);
		}
	}

	/** Parses the given attribute value and assigns it to the field with the given name. */
	protected void readFieldXmlAttribute(String name, String value) {
		switch (name) {
			case X_COORDINATE__XML_ATTR: {
				setXCoordinate(Integer.parseInt(value));
				break;
			}
			case Y_COORDINATE__XML_ATTR: {
				setYCoordinate(Integer.parseInt(value));
				break;
			}
			default: {
				// Skip unknown attribute.
			}
		}
	}

	/** Reads the element under the cursor and assigns its contents to the field with the given name. */
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case X_COORDINATE__XML_ATTR: {
				setXCoordinate(Integer.parseInt(in.getElementText()));
				break;
			}
			case Y_COORDINATE__XML_ATTR: {
				setYCoordinate(Integer.parseInt(in.getElementText()));
				break;
			}
			default: {
				internalSkipUntilMatchingEndElement(in);
			}
		}
	}

	protected static final void internalSkipUntilMatchingEndElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		int level = 0;
		while (true) {
			switch (in.next()) {
				case javax.xml.stream.XMLStreamConstants.START_ELEMENT: level++; break;
				case javax.xml.stream.XMLStreamConstants.END_ELEMENT: if (level == 0) { return; } else { level--; break; }
			}
		}
	}

	/** Creates a new {@link Shape} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Shape readShape(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.nointerfaces.Shape.readShape_XmlContent(in);
	}

	/** Accepts the given visitor. */
	public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

}
