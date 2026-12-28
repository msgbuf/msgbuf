package test.subtypes.openworld.ext.impl;

/**
 * Implementation of {@link test.subtypes.openworld.ext.ExtHolder}.
 */
public class ExtHolder_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.openworld.ext.ExtHolder {

	private test.subtypes.openworld.base.R _r = null;

	private test.subtypes.openworld.base.Lone _lone = null;

	private test.subtypes.openworld.ext.ExtR _extR = null;

	private test.subtypes.openworld.ext.ExtB _extB = null;

	private final java.util.List<test.subtypes.openworld.ext.ExtR> _extRList = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.openworld.ext.ExtR>() {
		@Override
		protected void beforeAdd(int index, test.subtypes.openworld.ext.ExtR element) {
			_listener.beforeAdd(ExtHolder_Impl.this, EXT_RLIST__PROP, index, element);
		}

		@Override
		protected void afterRemove(int index, test.subtypes.openworld.ext.ExtR element) {
			_listener.afterRemove(ExtHolder_Impl.this, EXT_RLIST__PROP, index, element);
		}

		@Override
		protected void afterChanged() {
			_listener.afterChanged(ExtHolder_Impl.this, EXT_RLIST__PROP);
		}
	};

	/**
	 * Creates a {@link ExtHolder_Impl} instance.
	 *
	 * @see test.subtypes.openworld.ext.ExtHolder#create()
	 */
	public ExtHolder_Impl() {
		super();
	}

	@Override
	public final test.subtypes.openworld.base.R getR() {
		return _r;
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder setR(test.subtypes.openworld.base.R value) {
		internalSetR(value);
		return this;
	}

	/** Internal setter for {@link #getR()} without chain call utility. */
	protected final void internalSetR(test.subtypes.openworld.base.R value) {
		_listener.beforeSet(this, R__PROP, value);
		_r = value;
		_listener.afterChanged(this, R__PROP);
	}

	@Override
	public final boolean hasR() {
		return _r != null;
	}

	@Override
	public final test.subtypes.openworld.base.Lone getLone() {
		return _lone;
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder setLone(test.subtypes.openworld.base.Lone value) {
		internalSetLone(value);
		return this;
	}

	/** Internal setter for {@link #getLone()} without chain call utility. */
	protected final void internalSetLone(test.subtypes.openworld.base.Lone value) {
		_listener.beforeSet(this, LONE__PROP, value);
		_lone = value;
		_listener.afterChanged(this, LONE__PROP);
	}

	@Override
	public final boolean hasLone() {
		return _lone != null;
	}

	@Override
	public final test.subtypes.openworld.ext.ExtR getExtR() {
		return _extR;
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder setExtR(test.subtypes.openworld.ext.ExtR value) {
		internalSetExtR(value);
		return this;
	}

	/** Internal setter for {@link #getExtR()} without chain call utility. */
	protected final void internalSetExtR(test.subtypes.openworld.ext.ExtR value) {
		_listener.beforeSet(this, EXT_R__PROP, value);
		_extR = value;
		_listener.afterChanged(this, EXT_R__PROP);
	}

	@Override
	public final boolean hasExtR() {
		return _extR != null;
	}

	@Override
	public final test.subtypes.openworld.ext.ExtB getExtB() {
		return _extB;
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder setExtB(test.subtypes.openworld.ext.ExtB value) {
		internalSetExtB(value);
		return this;
	}

	/** Internal setter for {@link #getExtB()} without chain call utility. */
	protected final void internalSetExtB(test.subtypes.openworld.ext.ExtB value) {
		_listener.beforeSet(this, EXT_B__PROP, value);
		_extB = value;
		_listener.afterChanged(this, EXT_B__PROP);
	}

	@Override
	public final boolean hasExtB() {
		return _extB != null;
	}

	@Override
	public final java.util.List<test.subtypes.openworld.ext.ExtR> getExtRList() {
		return _extRList;
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder setExtRList(java.util.List<? extends test.subtypes.openworld.ext.ExtR> value) {
		internalSetExtRList(value);
		return this;
	}

	/** Internal setter for {@link #getExtRList()} without chain call utility. */
	protected final void internalSetExtRList(java.util.List<? extends test.subtypes.openworld.ext.ExtR> value) {
		if (value == null) throw new IllegalArgumentException("Property 'extRList' cannot be null.");
		_extRList.clear();
		_extRList.addAll(value);
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder addExtRList(test.subtypes.openworld.ext.ExtR value) {
		internalAddExtRList(value);
		return this;
	}

	/** Implementation of {@link #addExtRList(test.subtypes.openworld.ext.ExtR)} without chain call utility. */
	protected final void internalAddExtRList(test.subtypes.openworld.ext.ExtR value) {
		_extRList.add(value);
	}

	@Override
	public final void removeExtRList(test.subtypes.openworld.ext.ExtR value) {
		_extRList.remove(value);
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.openworld.ext.ExtHolder registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.openworld.ext.ExtHolder unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return EXT_HOLDER__TYPE;
	}

	static final java.util.List<String> PROPERTIES;
	static {
		java.util.List<String> local = java.util.Arrays.asList(
			R__PROP, 
			LONE__PROP, 
			EXT_R__PROP, 
			EXT_B__PROP, 
			EXT_RLIST__PROP);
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
			case R__PROP: return getR();
			case LONE__PROP: return getLone();
			case EXT_R__PROP: return getExtR();
			case EXT_B__PROP: return getExtB();
			case EXT_RLIST__PROP: return getExtRList();
			default: return test.subtypes.openworld.ext.ExtHolder.super.get(field);
		}
	}

	@Override
	public void set(String field, Object value) {
		switch (field) {
			case R__PROP: internalSetR((test.subtypes.openworld.base.R) value); break;
			case LONE__PROP: internalSetLone((test.subtypes.openworld.base.Lone) value); break;
			case EXT_R__PROP: internalSetExtR((test.subtypes.openworld.ext.ExtR) value); break;
			case EXT_B__PROP: internalSetExtB((test.subtypes.openworld.ext.ExtB) value); break;
			case EXT_RLIST__PROP: internalSetExtRList(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.openworld.ext.ExtR.class, value)); break;
		}
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		super.writeFields(out);
		if (hasR()) {
			out.name(R__PROP);
			if (test.subtypes.openworld.base.R.R__TYPE.equals(getR().jsonType())) {
				getR().writeTo(out);
			} else {
				out.beginArray();
				out.value(getR().jsonType());
				getR().writeContent(out);
				out.endArray();
			}
		}
		if (hasLone()) {
			out.name(LONE__PROP);
			if (test.subtypes.openworld.base.Lone.LONE__TYPE.equals(getLone().jsonType())) {
				getLone().writeTo(out);
			} else {
				out.beginArray();
				out.value(getLone().jsonType());
				getLone().writeContent(out);
				out.endArray();
			}
		}
		if (hasExtR()) {
			out.name(EXT_R__PROP);
			if (test.subtypes.openworld.ext.ExtR.EXT_R__TYPE.equals(getExtR().jsonType())) {
				getExtR().writeContent(out);
			} else {
				out.beginArray();
				out.value(getExtR().jsonType());
				getExtR().writeContent(out);
				out.endArray();
			}
		}
		if (hasExtB()) {
			out.name(EXT_B__PROP);
			out.beginArray();
			out.value(getExtB().jsonType());
			getExtB().writeContent(out);
			out.endArray();
		}
		out.name(EXT_RLIST__PROP);
		out.beginArray();
		for (test.subtypes.openworld.ext.ExtR x : getExtRList()) {
			if (test.subtypes.openworld.ext.ExtR.EXT_R__TYPE.equals(x.jsonType())) {
				x.writeContent(out);
			} else {
				out.beginArray();
				out.value(x.jsonType());
				x.writeContent(out);
				out.endArray();
			}
		}
		out.endArray();
	}

	@Override
	protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
		switch (field) {
			case R__PROP: setR(test.subtypes.openworld.base.R.readR(in)); break;
			case LONE__PROP: setLone(test.subtypes.openworld.base.Lone.readLone(in)); break;
			case EXT_R__PROP: setExtR(test.subtypes.openworld.ext.ExtR.readExtR(in)); break;
			case EXT_B__PROP: setExtB(test.subtypes.openworld.ext.ExtB.readExtB(in)); break;
			case EXT_RLIST__PROP: {
				java.util.List<test.subtypes.openworld.ext.ExtR> newValue = new java.util.ArrayList<>();
				in.beginArray();
				while (in.hasNext()) {
					newValue.add(test.subtypes.openworld.ext.ExtR.readExtR(in));
				}
				in.endArray();
				setExtRList(newValue);
			}
			break;
			default: super.readField(in, field);
		}
	}

	/** XML element name representing a {@link test.subtypes.openworld.ext.ExtHolder} type. */
	public static final String EXT_HOLDER__XML_ELEMENT = "ext-holder";

	/** XML attribute or element name of a {@link #getR} property. */
	private static final String R__XML_ATTR = "r";

	/** XML attribute or element name of a {@link #getLone} property. */
	private static final String LONE__XML_ATTR = "lone";

	/** XML attribute or element name of a {@link #getExtR} property. */
	private static final String EXT_R__XML_ATTR = "ext-r";

	/** XML attribute or element name of a {@link #getExtB} property. */
	private static final String EXT_B__XML_ATTR = "ext-b";

	/** XML attribute or element name of a {@link #getExtRList} property. */
	private static final String EXT_RLIST__XML_ATTR = "ext-rlist";

	@Override
	public String getXmlTagName() {
		return EXT_HOLDER__XML_ELEMENT;
	}

	@Override
	public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		writeAttributes(out);
		writeElements(out);
	}

	/** Serializes all fields that are written as XML attributes. */
	protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
	}

	/** Serializes all fields that are written as XML elements. */
	protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
		if (hasR()) {
			out.writeStartElement(R__XML_ATTR);
			if (test.subtypes.openworld.base.impl.R_Impl.R__XML_ELEMENT.equals(getR().getXmlTagName())) {
				getR().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getR().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasLone()) {
			out.writeStartElement(LONE__XML_ATTR);
			if (test.subtypes.openworld.base.impl.Lone_Impl.LONE__XML_ELEMENT.equals(getLone().getXmlTagName())) {
				getLone().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getLone().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasExtR()) {
			out.writeStartElement(EXT_R__XML_ATTR);
			if (test.subtypes.openworld.ext.impl.ExtR_Impl.EXT_R__XML_ELEMENT.equals(getExtR().getXmlTagName())) {
				getExtR().writeContent(out);
			} else {
				// Create element encoding the subtype.
				getExtR().writeTo(out);
			}
			out.writeEndElement();
		}
		if (hasExtB()) {
			out.writeStartElement(EXT_B__XML_ATTR);
			getExtB().writeTo(out);
			out.writeEndElement();
		}
		out.writeStartElement(EXT_RLIST__XML_ATTR);
		for (test.subtypes.openworld.ext.ExtR element : getExtRList()) {
			element.writeTo(out);
		}
		out.writeEndElement();
	}

	/** Creates a new {@link test.subtypes.openworld.ext.ExtHolder} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static ExtHolder_Impl readExtHolder_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		ExtHolder_Impl result = new ExtHolder_Impl();
		result.readContentXml(in);
		return result;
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
			default: {
				// Skip unknown attribute.
			}
		}
	}

	/** Reads the element under the cursor and assigns its contents to the field with the given name. */
	protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
		switch (localName) {
			case R__XML_ATTR: {
				setR(test.subtypes.openworld.base.impl.R_Impl.readR_XmlField(in));
				break;
			}
			case LONE__XML_ATTR: {
				setLone(test.subtypes.openworld.base.impl.Lone_Impl.readLone_XmlField(in));
				break;
			}
			case EXT_R__XML_ATTR: {
				setExtR(test.subtypes.openworld.ext.impl.ExtR_Impl.readExtR_XmlField(in));
				break;
			}
			case EXT_B__XML_ATTR: {
				in.nextTag();
				setExtB(test.subtypes.openworld.ext.impl.ExtB_Impl.readExtB_XmlContent(in));
				internalSkipUntilMatchingEndElement(in);
				break;
			}
			case EXT_RLIST__XML_ATTR: {
				internalReadExtRListListXml(in);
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

	private void internalReadExtRListListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		while (true) {
			int event = in.nextTag();
			if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				break;
			}

			addExtRList(test.subtypes.openworld.ext.impl.ExtR_Impl.readExtR_XmlElement(in));
		}
	}

}
