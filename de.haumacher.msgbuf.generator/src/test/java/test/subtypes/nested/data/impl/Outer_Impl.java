package test.subtypes.nested.data.impl;

/**
 * Implementation of {@link test.subtypes.nested.data.Outer}.
 */
public class Outer_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.nested.data.Outer {
	/**
	 * Implementation of {@link test.subtypes.nested.data.Outer.R}.
	 */
	public static class R_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.nested.data.Outer.R {
		/**
		 * Implementation of {@link test.subtypes.nested.data.Outer.R.A}.
		 */
		public static abstract class A_Impl extends test.subtypes.nested.data.impl.Outer_Impl.R_Impl implements test.subtypes.nested.data.Outer.R.A {
			/**
			 * Implementation of {@link test.subtypes.nested.data.Outer.R.A.C1}.
			 */
			public static class C1_Impl extends test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl implements test.subtypes.nested.data.Outer.R.A.C1 {

				private int _c = 0;

				/**
				 * Creates a {@link C1_Impl} instance.
				 *
				 * @see test.subtypes.nested.data.Outer.R.A.C1#create()
				 */
				public C1_Impl() {
					super();
				}

				@Override
				public TypeKind kind() {
					return TypeKind.C_1;
				}

				@Override
				public final int getC() {
					return _c;
				}

				@Override
				public test.subtypes.nested.data.Outer.R.A.C1 setC(int value) {
					internalSetC(value);
					return this;
				}

				/** Internal setter for {@link #getC()} without chain call utility. */
				protected final void internalSetC(int value) {
					_listener.beforeSet(this, C__PROP, value);
					_c = value;
					_listener.afterChanged(this, C__PROP);
				}

				@Override
				public test.subtypes.nested.data.Outer.R.A.C1 setB(String value) {
					internalSetB(value);
					return this;
				}

				@Override
				public test.subtypes.nested.data.Outer.R.A.C1 setA(String value) {
					internalSetA(value);
					return this;
				}

				@Override
				public String jsonType() {
					return C_1__TYPE;
				}

				@SuppressWarnings("hiding")
				static final java.util.List<String> PROPERTIES;
				static {
					java.util.List<String> local = java.util.Arrays.asList(
						C__PROP);
					java.util.List<String> tmp = new java.util.ArrayList<>();
					tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.PROPERTIES);
					tmp.addAll(local);
					PROPERTIES = java.util.Collections.unmodifiableList(tmp);
				}

				@SuppressWarnings("hiding")
				static final java.util.Set<String> TRANSIENT_PROPERTIES;
				static {
					java.util.HashSet<String> tmp = new java.util.HashSet<>();
					tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.TRANSIENT_PROPERTIES);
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
						case C__PROP: return getC();
						default: return super.get(field);
					}
				}

				@Override
				public void set(String field, Object value) {
					switch (field) {
						case C__PROP: internalSetC((int) value); break;
						default: super.set(field, value); break;
					}
				}

				@Override
				protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
					super.writeFields(out);
					out.name(C__PROP);
					out.value(getC());
				}

				@Override
				protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
					switch (field) {
						case C__PROP: setC(in.nextInt()); break;
						default: super.readField(in, field);
					}
				}

				@Override
				public int typeId() {
					return C_1__TYPE_ID;
				}

				@Override
				protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
					super.writeFields(out);
					out.name(C__ID);
					out.value(getC());
				}

				/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.R.A.C1} from a polymorphic composition. */
				public static test.subtypes.nested.data.Outer.R.A.C1 readC1_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
					test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl result = new C1_Impl();
					result.readContent(in);
					return result;
				}

				/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.R.A.C1}, if the name of its first field has already been read (negative, if there is no field). */
				public static test.subtypes.nested.data.Outer.R.A.C1 readC1_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
					test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl result = new C1_Impl();
					if (field >= 0) {
						result.readField(in, field);
					}
					result.readContent(in);
					return result;
				}

				/** Helper for writing a value of a field of type {@link test.subtypes.nested.data.Outer.R.A.C1}, with type ID only for a value of a subtype. */
				public static void writeC1_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nested.data.Outer.R.A.C1 value) throws java.io.IOException {
					if (value.typeId() != C_1__TYPE_ID) {
						value.writeTo(out);
						return;
					}
					out.beginObject();
					((C1_Impl) value).writeFields(out);
					out.endObject();
				}

				@Override
				protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
					switch (field) {
						case C__ID: setC(in.nextInt()); break;
						default: super.readField(in, field);
					}
				}

				/** XML element name representing a {@link test.subtypes.nested.data.Outer.R.A.C1} type. */
				public static final String C_1__XML_ELEMENT = "c-1";

				/** XML attribute or element name of a {@link #getC} property. */
				private static final String C__XML_ATTR = "c";

				@Override
				public String getXmlTagName() {
					return C_1__XML_ELEMENT;
				}

				/** Serializes all fields that are written as XML attributes. */
				@Override
				protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeAttributes(out);
					out.writeAttribute(C__XML_ATTR, Integer.toString(getC()));
				}

				/** Serializes all fields that are written as XML elements. */
				@Override
				protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeElements(out);
					// No element fields.
				}

				/** Creates a new {@link test.subtypes.nested.data.Outer.R.A.C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static C1_Impl readC1_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					C1_Impl result = new C1_Impl();
					result.readContentXml(in);
					return result;
				}

				/** Reads a {@link test.subtypes.nested.data.Outer.R.A.C1} or a value of a subtype from the currently open element, whose name is the type of the value. */
				public static C1_Impl readC1_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					switch (in.getLocalName()) {
						case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.C_1__XML_ELEMENT: {
							return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_XmlContent(in);
						}

						case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
							return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
						}

						default: {
							internalSkipUntilMatchingEndElement(in);
							return null;
						}
					}
				}

				/** Reads the value of a field of type {@link test.subtypes.nested.data.Outer.R.A.C1} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
				public static C1_Impl readC1_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					C1_Impl result = new C1_Impl();
					int attributes = in.getAttributeCount();
					for (int n = 0; n < attributes; n++) {
						result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
					}
					if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
						return result;
					}

					if (attributes == 0) {
						switch (in.getLocalName()) {
							case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
								C1_Impl value = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
								internalSkipUntilMatchingEndElement(in);
								return value;
							}

							case "c":
							case "b":
							case "a":
							// A property of a value of exactly this type.
							break;

							default: {
								internalSkipUntilMatchingEndElement(in);
								if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
									// The only element, a value of an unknown type.
									return null;
								}
								// An unknown property of a value of exactly this type.
								break;
							}
						}
					}

					do {
						result.readFieldXmlElement(in, in.getLocalName());
					} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
					return result;
				}

				@Override
				protected void readFieldXmlAttribute(String name, String value) {
					switch (name) {
						case C__XML_ATTR: {
							setC(Integer.parseInt(value));
							break;
						}
						default: {
							super.readFieldXmlAttribute(name, value);
						}
					}
				}

				@Override
				protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
					switch (localName) {
						case C__XML_ATTR: {
							setC(Integer.parseInt(in.getElementText()));
							break;
						}
						default: {
							super.readFieldXmlElement(in, localName);
						}
					}
				}

				@Override
				public <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.R.A.Visitor<R,A,E> v, A arg) throws E {
					return v.visit(this, arg);
				}

			}

			private String _b = "";

			/**
			 * Creates a {@link A_Impl} instance.
			 */
			public A_Impl() {
				super();
			}

			@Override
			public final String getB() {
				return _b;
			}

			@Override
			public test.subtypes.nested.data.Outer.R.A setB(String value) {
				internalSetB(value);
				return this;
			}

			/** Internal setter for {@link #getB()} without chain call utility. */
			protected final void internalSetB(String value) {
				_listener.beforeSet(this, B__PROP, value);
				_b = value;
				_listener.afterChanged(this, B__PROP);
			}

			@Override
			public test.subtypes.nested.data.Outer.R.A setA(String value) {
				internalSetA(value);
				return this;
			}

			@SuppressWarnings("hiding")
			static final java.util.List<String> PROPERTIES;
			static {
				java.util.List<String> local = java.util.Arrays.asList(
					B__PROP);
				java.util.List<String> tmp = new java.util.ArrayList<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.PROPERTIES);
				tmp.addAll(local);
				PROPERTIES = java.util.Collections.unmodifiableList(tmp);
			}

			@SuppressWarnings("hiding")
			static final java.util.Set<String> TRANSIENT_PROPERTIES;
			static {
				java.util.HashSet<String> tmp = new java.util.HashSet<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.TRANSIENT_PROPERTIES);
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
					case B__PROP: return getB();
					default: return super.get(field);
				}
			}

			@Override
			public void set(String field, Object value) {
				switch (field) {
					case B__PROP: internalSetB((String) value); break;
					default: super.set(field, value); break;
				}
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(B__PROP);
				out.value(getB());
			}

			@Override
			protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
				switch (field) {
					case B__PROP: setB(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
					default: super.readField(in, field);
				}
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(B__ID);
				out.value(getB());
			}

			@Override
			protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
				switch (field) {
					case B__ID: setB(in.nextString()); break;
					default: super.readField(in, field);
				}
			}

			/** XML element name representing a {@link test.subtypes.nested.data.Outer.R.A} type. */
			public static final String A__XML_ELEMENT = "a";

			/** XML attribute or element name of a {@link #getB} property. */
			private static final String B__XML_ATTR = "b";

			/** Serializes all fields that are written as XML attributes. */
			@Override
			protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeAttributes(out);
				if (internalIsXmlTextAttribute(getB())) {
					out.writeAttribute(B__XML_ATTR, getB());
				}
			}

			/** Serializes all fields that are written as XML elements. */
			@Override
			protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeElements(out);
				if (!internalIsXmlTextAttribute(getB())) {
					out.writeStartElement(B__XML_ATTR);
					out.writeCharacters(getB());
					out.writeEndElement();
				}
			}

			/** Creates a new {@link test.subtypes.nested.data.Outer.R.A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static A_Impl readA_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				switch (in.getLocalName()) {
					case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.C_1__XML_ELEMENT: {
						return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_XmlContent(in);
					}

					case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
						return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
					}

					default: {
						internalSkipUntilMatchingEndElement(in);
						return null;
					}
				}
			}

			@Override
			protected void readFieldXmlAttribute(String name, String value) {
				switch (name) {
					case B__XML_ATTR: {
						setB(value);
						break;
					}
					default: {
						super.readFieldXmlAttribute(name, value);
					}
				}
			}

			@Override
			protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
				switch (localName) {
					case B__XML_ATTR: {
						setB(in.getElementText());
						break;
					}
					default: {
						super.readFieldXmlElement(in, localName);
					}
				}
			}

			/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
			private static boolean internalIsXmlTextAttribute(String text) {
				return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
			}

		}
		/**
		 * Implementation of {@link test.subtypes.nested.data.Outer.R.C2}.
		 */
		public static class C2_Impl extends test.subtypes.nested.data.impl.Outer_Impl.R_Impl implements test.subtypes.nested.data.Outer.R.C2 {

			private final java.util.List<test.subtypes.nested.data.Outer.R> _children = new de.haumacher.msgbuf.util.ReferenceList<test.subtypes.nested.data.Outer.R>() {
				@Override
				protected void beforeAdd(int index, test.subtypes.nested.data.Outer.R element) {
					_listener.beforeAdd(C2_Impl.this, CHILDREN__PROP, index, element);
				}

				@Override
				protected void afterRemove(int index, test.subtypes.nested.data.Outer.R element) {
					_listener.afterRemove(C2_Impl.this, CHILDREN__PROP, index, element);
				}

				@Override
				protected void afterChanged() {
					_listener.afterChanged(C2_Impl.this, CHILDREN__PROP);
				}
			};

			/**
			 * Creates a {@link C2_Impl} instance.
			 *
			 * @see test.subtypes.nested.data.Outer.R.C2#create()
			 */
			public C2_Impl() {
				super();
			}

			@Override
			public TypeKind kind() {
				return TypeKind.C_2;
			}

			@Override
			public final java.util.List<test.subtypes.nested.data.Outer.R> getChildren() {
				return _children;
			}

			@Override
			public test.subtypes.nested.data.Outer.R.C2 setChildren(java.util.List<? extends test.subtypes.nested.data.Outer.R> value) {
				internalSetChildren(value);
				return this;
			}

			/** Internal setter for {@link #getChildren()} without chain call utility. */
			protected final void internalSetChildren(java.util.List<? extends test.subtypes.nested.data.Outer.R> value) {
				if (value == null) throw new IllegalArgumentException("Property 'children' cannot be null.");
				_children.clear();
				_children.addAll(value);
			}

			@Override
			public test.subtypes.nested.data.Outer.R.C2 addChildren(test.subtypes.nested.data.Outer.R value) {
				internalAddChildren(value);
				return this;
			}

			/** Implementation of {@link #addChildren(test.subtypes.nested.data.Outer.R)} without chain call utility. */
			protected final void internalAddChildren(test.subtypes.nested.data.Outer.R value) {
				_children.add(value);
			}

			@Override
			public final void removeChildren(test.subtypes.nested.data.Outer.R value) {
				_children.remove(value);
			}

			@Override
			public test.subtypes.nested.data.Outer.R.C2 setA(String value) {
				internalSetA(value);
				return this;
			}

			@Override
			public String jsonType() {
				return C_2__TYPE;
			}

			@SuppressWarnings("hiding")
			static final java.util.List<String> PROPERTIES;
			static {
				java.util.List<String> local = java.util.Arrays.asList(
					CHILDREN__PROP);
				java.util.List<String> tmp = new java.util.ArrayList<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.PROPERTIES);
				tmp.addAll(local);
				PROPERTIES = java.util.Collections.unmodifiableList(tmp);
			}

			@SuppressWarnings("hiding")
			static final java.util.Set<String> TRANSIENT_PROPERTIES;
			static {
				java.util.HashSet<String> tmp = new java.util.HashSet<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.TRANSIENT_PROPERTIES);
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
					case CHILDREN__PROP: return getChildren();
					default: return super.get(field);
				}
			}

			@Override
			public void set(String field, Object value) {
				switch (field) {
					case CHILDREN__PROP: internalSetChildren(de.haumacher.msgbuf.util.Conversions.asList(test.subtypes.nested.data.Outer.R.class, value)); break;
					default: super.set(field, value); break;
				}
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(CHILDREN__PROP);
				out.beginArray();
				for (test.subtypes.nested.data.Outer.R x : getChildren()) {
					if (test.subtypes.nested.data.Outer.R.R__TYPE.equals(x.jsonType())) {
						x.writeTo(out);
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
					case CHILDREN__PROP: {
						java.util.List<test.subtypes.nested.data.Outer.R> newValue = new java.util.ArrayList<>();
						in.beginArray();
						while (in.hasNext()) {
							newValue.add(test.subtypes.nested.data.Outer.R.readR(in));
						}
						in.endArray();
						setChildren(newValue);
					}
					break;
					default: super.readField(in, field);
				}
			}

			@Override
			public int typeId() {
				return C_2__TYPE_ID;
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(CHILDREN__ID);
				{
					java.util.List<test.subtypes.nested.data.Outer.R> values = getChildren();
					out.beginArray(de.haumacher.msgbuf.binary.DataType.OBJECT, values.size());
					for (test.subtypes.nested.data.Outer.R x : values) {
						x.writeTo(out);
					}
					out.endArray();
				}
			}

			/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.R.C2} from a polymorphic composition. */
			public static test.subtypes.nested.data.Outer.R.C2 readC2_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl result = new C2_Impl();
				result.readContent(in);
				return result;
			}

			/** Helper for writing a value of a field of type {@link test.subtypes.nested.data.Outer.R.C2}, with type ID only for a value of a subtype. */
			public static void writeC2_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nested.data.Outer.R.C2 value) throws java.io.IOException {
				out.beginObject();
				((C2_Impl) value).writeFields(out);
				out.endObject();
			}

			@Override
			protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
				switch (field) {
					case CHILDREN__ID: {
						in.beginArray();
						while (in.hasNext()) {
							addChildren(test.subtypes.nested.data.Outer.R.readR(in));
						}
						in.endArray();
					}
					break;
					default: super.readField(in, field);
				}
			}

			/** XML element name representing a {@link test.subtypes.nested.data.Outer.R.C2} type. */
			public static final String C_2__XML_ELEMENT = "c-2";

			/** XML attribute or element name of a {@link #getChildren} property. */
			private static final String CHILDREN__XML_ATTR = "children";

			@Override
			public String getXmlTagName() {
				return C_2__XML_ELEMENT;
			}

			/** Serializes all fields that are written as XML attributes. */
			@Override
			protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeAttributes(out);
			}

			/** Serializes all fields that are written as XML elements. */
			@Override
			protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeElements(out);
				out.writeStartElement(CHILDREN__XML_ATTR);
				for (test.subtypes.nested.data.Outer.R element : getChildren()) {
					element.writeTo(out);
				}
				out.writeEndElement();
			}

			/** Creates a new {@link test.subtypes.nested.data.Outer.R.C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static C2_Impl readC2_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				C2_Impl result = new C2_Impl();
				result.readContentXml(in);
				return result;
			}

			@Override
			protected void readFieldXmlAttribute(String name, String value) {
				switch (name) {
					default: {
						super.readFieldXmlAttribute(name, value);
					}
				}
			}

			@Override
			protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
				switch (localName) {
					case CHILDREN__XML_ATTR: {
						internalReadChildrenListXml(in);
						break;
					}
					default: {
						super.readFieldXmlElement(in, localName);
					}
				}
			}

			private void internalReadChildrenListXml(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				while (true) {
					int event = in.nextTag();
					if (event == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
						break;
					}

					addChildren(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_XmlElement(in));
				}
			}

		}

		private String _a = "";

		/**
		 * Creates a {@link R_Impl} instance.
		 *
		 * @see test.subtypes.nested.data.Outer.R#create()
		 */
		public R_Impl() {
			super();
		}

		@Override
		public TypeKind kind() {
			return TypeKind.R;
		}

		@Override
		public final String getA() {
			return _a;
		}

		@Override
		public test.subtypes.nested.data.Outer.R setA(String value) {
			internalSetA(value);
			return this;
		}

		/** Internal setter for {@link #getA()} without chain call utility. */
		protected final void internalSetA(String value) {
			_listener.beforeSet(this, A__PROP, value);
			_a = value;
			_listener.afterChanged(this, A__PROP);
		}

		protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

		@Override
		public test.subtypes.nested.data.Outer.R registerListener(de.haumacher.msgbuf.observer.Listener l) {
			internalRegisterListener(l);
			return this;
		}

		protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
			_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
		}

		@Override
		public test.subtypes.nested.data.Outer.R unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
			internalUnregisterListener(l);
			return this;
		}

		protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
			_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
		}

		@Override
		public String jsonType() {
			return R__TYPE;
		}

		static final java.util.List<String> PROPERTIES;
		static {
			java.util.List<String> local = java.util.Arrays.asList(
				A__PROP);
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
				case A__PROP: return getA();
				default: return test.subtypes.nested.data.Outer.R.super.get(field);
			}
		}

		@Override
		public void set(String field, Object value) {
			switch (field) {
				case A__PROP: internalSetA((String) value); break;
			}
		}

		@Override
		public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
			writeContent(out);
		}

		@Override
		protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
			super.writeFields(out);
			out.name(A__PROP);
			out.value(getA());
		}

		@Override
		protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
			switch (field) {
				case A__PROP: setA(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
				default: super.readField(in, field);
			}
		}

		@Override
		public int typeId() {
			return R__TYPE_ID;
		}

		@Override
		public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
			out.beginObject();
			int typeId = typeId();
			if (typeId != R__TYPE_ID) {
				// A subtype.
				out.name(0);
				out.value(typeId);
			}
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
			out.name(A__ID);
			out.value(getA());
		}

		/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.R} from a polymorphic composition. */
		public static test.subtypes.nested.data.Outer.R readR_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
			test.subtypes.nested.data.impl.Outer_Impl.R_Impl result = new R_Impl();
			result.readContent(in);
			return result;
		}

		/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.R}, if the name of its first field has already been read (negative, if there is no field). */
		public static test.subtypes.nested.data.Outer.R readR_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
			test.subtypes.nested.data.impl.Outer_Impl.R_Impl result = new R_Impl();
			if (field >= 0) {
				result.readField(in, field);
			}
			result.readContent(in);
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
				case A__ID: setA(in.nextString()); break;
				default: in.skipValue(); 
			}
		}

		/** XML element name representing a {@link test.subtypes.nested.data.Outer.R} type. */
		public static final String R__XML_ELEMENT = "r";

		/** XML attribute or element name of a {@link #getA} property. */
		private static final String A__XML_ATTR = "a";

		@Override
		public String getXmlTagName() {
			return R__XML_ELEMENT;
		}

		@Override
		public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			writeAttributes(out);
			writeElements(out);
		}

		/** Serializes all fields that are written as XML attributes. */
		protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			if (internalIsXmlTextAttribute(getA())) {
				out.writeAttribute(A__XML_ATTR, getA());
			}
		}

		/** Serializes all fields that are written as XML elements. */
		protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			if (!internalIsXmlTextAttribute(getA())) {
				out.writeStartElement(A__XML_ATTR);
				out.writeCharacters(getA());
				out.writeEndElement();
			}
		}

		/** Creates a new {@link test.subtypes.nested.data.Outer.R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static R_Impl readR_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			R_Impl result = new R_Impl();
			result.readContentXml(in);
			return result;
		}

		/** Reads a {@link test.subtypes.nested.data.Outer.R} or a value of a subtype from the currently open element, whose name is the type of the value. */
		public static R_Impl readR_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			switch (in.getLocalName()) {
				case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.R__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_XmlContent(in);
				}

				case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.C_1__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_XmlContent(in);
				}

				case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
				}

				case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.C_2__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.readC2_XmlContent(in);
				}

				default: {
					internalSkipUntilMatchingEndElement(in);
					return null;
				}
			}
		}

		/** Reads the value of a field of type {@link test.subtypes.nested.data.Outer.R} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
		public static R_Impl readR_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			R_Impl result = new R_Impl();
			int attributes = in.getAttributeCount();
			for (int n = 0; n < attributes; n++) {
				result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
			}
			if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
				return result;
			}

			if (attributes == 0) {
				switch (in.getLocalName()) {
					case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.C_1__XML_ELEMENT: {
						R_Impl value = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_XmlContent(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}

					case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
						R_Impl value = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}

					case test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.C_2__XML_ELEMENT: {
						R_Impl value = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.readC2_XmlContent(in);
						internalSkipUntilMatchingEndElement(in);
						return value;
					}

					case "a":
					// A property of a value of exactly this type.
					break;

					default: {
						internalSkipUntilMatchingEndElement(in);
						if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
							// The only element, a value of an unknown type.
							return null;
						}
						// An unknown property of a value of exactly this type.
						break;
					}
				}
			}

			do {
				result.readFieldXmlElement(in, in.getLocalName());
			} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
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
				case A__XML_ATTR: {
					setA(value);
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
				case A__XML_ATTR: {
					setA(in.getElementText());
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

		/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
		private static boolean internalIsXmlTextAttribute(String text) {
			return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
		}

	}
	/**
	 * Implementation of {@link test.subtypes.nested.data.Outer.B}.
	 */
	public static abstract class B_Impl extends test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl implements test.subtypes.nested.data.Outer.B {
		/**
		 * Implementation of {@link test.subtypes.nested.data.Outer.B.D}.
		 */
		public static class D_Impl extends test.subtypes.nested.data.impl.Outer_Impl.B_Impl implements test.subtypes.nested.data.Outer.B.D {

			private int _d = 0;

			/**
			 * Creates a {@link D_Impl} instance.
			 *
			 * @see test.subtypes.nested.data.Outer.B.D#create()
			 */
			public D_Impl() {
				super();
			}

			@Override
			public TypeKind kind() {
				return TypeKind.D;
			}

			@Override
			public final int getD() {
				return _d;
			}

			@Override
			public test.subtypes.nested.data.Outer.B.D setD(int value) {
				internalSetD(value);
				return this;
			}

			/** Internal setter for {@link #getD()} without chain call utility. */
			protected final void internalSetD(int value) {
				_listener.beforeSet(this, D__PROP, value);
				_d = value;
				_listener.afterChanged(this, D__PROP);
			}

			@Override
			public test.subtypes.nested.data.Outer.B.D setInner(test.subtypes.nested.data.Outer.R value) {
				internalSetInner(value);
				return this;
			}

			@Override
			public test.subtypes.nested.data.Outer.B.D setC(int value) {
				internalSetC(value);
				return this;
			}

			@Override
			public test.subtypes.nested.data.Outer.B.D setB(String value) {
				internalSetB(value);
				return this;
			}

			@Override
			public test.subtypes.nested.data.Outer.B.D setA(String value) {
				internalSetA(value);
				return this;
			}

			@Override
			public String jsonType() {
				return D__TYPE;
			}

			@SuppressWarnings("hiding")
			static final java.util.List<String> PROPERTIES;
			static {
				java.util.List<String> local = java.util.Arrays.asList(
					D__PROP);
				java.util.List<String> tmp = new java.util.ArrayList<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.B_Impl.PROPERTIES);
				tmp.addAll(local);
				PROPERTIES = java.util.Collections.unmodifiableList(tmp);
			}

			@SuppressWarnings("hiding")
			static final java.util.Set<String> TRANSIENT_PROPERTIES;
			static {
				java.util.HashSet<String> tmp = new java.util.HashSet<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.B_Impl.TRANSIENT_PROPERTIES);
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
					case D__PROP: return getD();
					default: return super.get(field);
				}
			}

			@Override
			public void set(String field, Object value) {
				switch (field) {
					case D__PROP: internalSetD((int) value); break;
					default: super.set(field, value); break;
				}
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(D__PROP);
				out.value(getD());
			}

			@Override
			protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
				switch (field) {
					case D__PROP: setD(in.nextInt()); break;
					default: super.readField(in, field);
				}
			}

			@Override
			public int typeId() {
				return D__TYPE_ID;
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
				super.writeFields(out);
				out.name(D__ID);
				out.value(getD());
			}

			/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.B.D} from a polymorphic composition. */
			public static test.subtypes.nested.data.Outer.B.D readD_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl result = new D_Impl();
				result.readContent(in);
				return result;
			}

			/** Helper for writing a value of a field of type {@link test.subtypes.nested.data.Outer.B.D}, with type ID only for a value of a subtype. */
			public static void writeD_Content(de.haumacher.msgbuf.binary.DataWriter out, test.subtypes.nested.data.Outer.B.D value) throws java.io.IOException {
				out.beginObject();
				((D_Impl) value).writeFields(out);
				out.endObject();
			}

			@Override
			protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
				switch (field) {
					case D__ID: setD(in.nextInt()); break;
					default: super.readField(in, field);
				}
			}

			/** XML element name representing a {@link test.subtypes.nested.data.Outer.B.D} type. */
			public static final String D__XML_ELEMENT = "d";

			/** XML attribute or element name of a {@link #getD} property. */
			private static final String D__XML_ATTR = "d";

			@Override
			public String getXmlTagName() {
				return D__XML_ELEMENT;
			}

			/** Serializes all fields that are written as XML attributes. */
			@Override
			protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeAttributes(out);
				out.writeAttribute(D__XML_ATTR, Integer.toString(getD()));
			}

			/** Serializes all fields that are written as XML elements. */
			@Override
			protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeElements(out);
				// No element fields.
			}

			/** Creates a new {@link test.subtypes.nested.data.Outer.B.D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static D_Impl readD_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				D_Impl result = new D_Impl();
				result.readContentXml(in);
				return result;
			}

			@Override
			protected void readFieldXmlAttribute(String name, String value) {
				switch (name) {
					case D__XML_ATTR: {
						setD(Integer.parseInt(value));
						break;
					}
					default: {
						super.readFieldXmlAttribute(name, value);
					}
				}
			}

			@Override
			protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
				switch (localName) {
					case D__XML_ATTR: {
						setD(Integer.parseInt(in.getElementText()));
						break;
					}
					default: {
						super.readFieldXmlElement(in, localName);
					}
				}
			}

			@Override
			public <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.B.Visitor<R,A,E> v, A arg) throws E {
				return v.visit(this, arg);
			}

		}

		private test.subtypes.nested.data.Outer.R _inner = null;

		/**
		 * Creates a {@link B_Impl} instance.
		 */
		public B_Impl() {
			super();
		}

		@Override
		public final test.subtypes.nested.data.Outer.R getInner() {
			return _inner;
		}

		@Override
		public test.subtypes.nested.data.Outer.B setInner(test.subtypes.nested.data.Outer.R value) {
			internalSetInner(value);
			return this;
		}

		/** Internal setter for {@link #getInner()} without chain call utility. */
		protected final void internalSetInner(test.subtypes.nested.data.Outer.R value) {
			_listener.beforeSet(this, INNER__PROP, value);
			_inner = value;
			_listener.afterChanged(this, INNER__PROP);
		}

		@Override
		public final boolean hasInner() {
			return _inner != null;
		}

		@Override
		public test.subtypes.nested.data.Outer.B setC(int value) {
			internalSetC(value);
			return this;
		}

		@Override
		public test.subtypes.nested.data.Outer.B setB(String value) {
			internalSetB(value);
			return this;
		}

		@Override
		public test.subtypes.nested.data.Outer.B setA(String value) {
			internalSetA(value);
			return this;
		}

		@SuppressWarnings("hiding")
		static final java.util.List<String> PROPERTIES;
		static {
			java.util.List<String> local = java.util.Arrays.asList(
				INNER__PROP);
			java.util.List<String> tmp = new java.util.ArrayList<>();
			tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.PROPERTIES);
			tmp.addAll(local);
			PROPERTIES = java.util.Collections.unmodifiableList(tmp);
		}

		@SuppressWarnings("hiding")
		static final java.util.Set<String> TRANSIENT_PROPERTIES;
		static {
			java.util.HashSet<String> tmp = new java.util.HashSet<>();
			tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.TRANSIENT_PROPERTIES);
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
				case INNER__PROP: return getInner();
				default: return super.get(field);
			}
		}

		@Override
		public void set(String field, Object value) {
			switch (field) {
				case INNER__PROP: internalSetInner((test.subtypes.nested.data.Outer.R) value); break;
				default: super.set(field, value); break;
			}
		}

		@Override
		protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
			super.writeFields(out);
			if (hasInner()) {
				out.name(INNER__PROP);
				if (test.subtypes.nested.data.Outer.R.R__TYPE.equals(getInner().jsonType())) {
					getInner().writeTo(out);
				} else {
					out.beginArray();
					out.value(getInner().jsonType());
					getInner().writeContent(out);
					out.endArray();
				}
			}
		}

		@Override
		protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
			switch (field) {
				case INNER__PROP: setInner(test.subtypes.nested.data.Outer.R.readR(in)); break;
				default: super.readField(in, field);
			}
		}

		@Override
		protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
			super.writeFields(out);
			if (hasInner()) {
				out.name(INNER__ID);
				getInner().writeTo(out);
			}
		}

		@Override
		protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
			switch (field) {
				case INNER__ID: setInner(test.subtypes.nested.data.Outer.R.readR(in)); break;
				default: super.readField(in, field);
			}
		}

		/** XML element name representing a {@link test.subtypes.nested.data.Outer.B} type. */
		public static final String B__XML_ELEMENT = "b";

		/** XML attribute or element name of a {@link #getInner} property. */
		private static final String INNER__XML_ATTR = "inner";

		/** Serializes all fields that are written as XML attributes. */
		@Override
		protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			super.writeAttributes(out);
		}

		/** Serializes all fields that are written as XML elements. */
		@Override
		protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			super.writeElements(out);
			if (hasInner()) {
				out.writeStartElement(INNER__XML_ATTR);
				if (test.subtypes.nested.data.impl.Outer_Impl.R_Impl.R__XML_ELEMENT.equals(getInner().getXmlTagName())) {
					getInner().writeContent(out);
				} else {
					// Create element encoding the subtype.
					getInner().writeTo(out);
				}
				out.writeEndElement();
			}
		}

		/** Creates a new {@link test.subtypes.nested.data.Outer.B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static B_Impl readB_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			switch (in.getLocalName()) {
				case test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.D__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
				}

				default: {
					internalSkipUntilMatchingEndElement(in);
					return null;
				}
			}
		}

		@Override
		protected void readFieldXmlAttribute(String name, String value) {
			switch (name) {
				default: {
					super.readFieldXmlAttribute(name, value);
				}
			}
		}

		@Override
		protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
			switch (localName) {
				case INNER__XML_ATTR: {
					setInner(test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_XmlField(in));
					break;
				}
				default: {
					super.readFieldXmlElement(in, localName);
				}
			}
		}

		@Override
		public final <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.R.A.Visitor<R,A,E> v, A arg) throws E {
			return visit((test.subtypes.nested.data.Outer.B.Visitor<R,A,E>) v, arg);
		}

	}
	/**
	 * Implementation of {@link test.subtypes.nested.data.Outer.S}.
	 */
	public static abstract class S_Impl extends de.haumacher.msgbuf.data.AbstractDataObject implements test.subtypes.nested.data.Outer.S {
		/**
		 * Implementation of {@link test.subtypes.nested.data.Outer.S.K}.
		 */
		public static class K_Impl extends test.subtypes.nested.data.impl.Outer_Impl.S_Impl implements test.subtypes.nested.data.Outer.S.K {
			/**
			 * Implementation of {@link test.subtypes.nested.data.Outer.S.K.L}.
			 */
			public static class L_Impl extends test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl implements test.subtypes.nested.data.Outer.S.K.L {

				private String _l = "";

				/**
				 * Creates a {@link L_Impl} instance.
				 *
				 * @see test.subtypes.nested.data.Outer.S.K.L#create()
				 */
				public L_Impl() {
					super();
				}

				@Override
				public TypeKind kind() {
					return TypeKind.L;
				}

				@Override
				public final String getL() {
					return _l;
				}

				@Override
				public test.subtypes.nested.data.Outer.S.K.L setL(String value) {
					internalSetL(value);
					return this;
				}

				/** Internal setter for {@link #getL()} without chain call utility. */
				protected final void internalSetL(String value) {
					_listener.beforeSet(this, L__PROP, value);
					_l = value;
					_listener.afterChanged(this, L__PROP);
				}

				@Override
				public test.subtypes.nested.data.Outer.S.K.L setK(String value) {
					internalSetK(value);
					return this;
				}

				@Override
				public test.subtypes.nested.data.Outer.S.K.L setS(String value) {
					internalSetS(value);
					return this;
				}

				@Override
				public String jsonType() {
					return L__TYPE;
				}

				@SuppressWarnings("hiding")
				static final java.util.List<String> PROPERTIES;
				static {
					java.util.List<String> local = java.util.Arrays.asList(
						L__PROP);
					java.util.List<String> tmp = new java.util.ArrayList<>();
					tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.PROPERTIES);
					tmp.addAll(local);
					PROPERTIES = java.util.Collections.unmodifiableList(tmp);
				}

				@SuppressWarnings("hiding")
				static final java.util.Set<String> TRANSIENT_PROPERTIES;
				static {
					java.util.HashSet<String> tmp = new java.util.HashSet<>();
					tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.TRANSIENT_PROPERTIES);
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
						case L__PROP: return getL();
						default: return super.get(field);
					}
				}

				@Override
				public void set(String field, Object value) {
					switch (field) {
						case L__PROP: internalSetL((String) value); break;
						default: super.set(field, value); break;
					}
				}

				@Override
				protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
					super.writeFields(out);
					out.name(L__PROP);
					out.value(getL());
				}

				@Override
				protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
					switch (field) {
						case L__PROP: setL(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
						default: super.readField(in, field);
					}
				}

				@Override
				public int typeId() {
					return L__TYPE_ID;
				}

				@Override
				protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
					super.writeFields(out);
					out.name(L__ID);
					out.value(getL());
				}

				/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.S.K.L} from a polymorphic composition. */
				public static test.subtypes.nested.data.Outer.S.K.L readL_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
					test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl result = new L_Impl();
					result.readContent(in);
					return result;
				}

				@Override
				protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
					switch (field) {
						case L__ID: setL(in.nextString()); break;
						default: super.readField(in, field);
					}
				}

				/** XML element name representing a {@link test.subtypes.nested.data.Outer.S.K.L} type. */
				public static final String L__XML_ELEMENT = "l";

				/** XML attribute or element name of a {@link #getL} property. */
				private static final String L__XML_ATTR = "l";

				@Override
				public String getXmlTagName() {
					return L__XML_ELEMENT;
				}

				/** Serializes all fields that are written as XML attributes. */
				@Override
				protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeAttributes(out);
					if (internalIsXmlTextAttribute(getL())) {
						out.writeAttribute(L__XML_ATTR, getL());
					}
				}

				/** Serializes all fields that are written as XML elements. */
				@Override
				protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeElements(out);
					if (!internalIsXmlTextAttribute(getL())) {
						out.writeStartElement(L__XML_ATTR);
						out.writeCharacters(getL());
						out.writeEndElement();
					}
				}

				/** Creates a new {@link test.subtypes.nested.data.Outer.S.K.L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static L_Impl readL_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					L_Impl result = new L_Impl();
					result.readContentXml(in);
					return result;
				}

				@Override
				protected void readFieldXmlAttribute(String name, String value) {
					switch (name) {
						case L__XML_ATTR: {
							setL(value);
							break;
						}
						default: {
							super.readFieldXmlAttribute(name, value);
						}
					}
				}

				@Override
				protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
					switch (localName) {
						case L__XML_ATTR: {
							setL(in.getElementText());
							break;
						}
						default: {
							super.readFieldXmlElement(in, localName);
						}
					}
				}

				/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
				private static boolean internalIsXmlTextAttribute(String text) {
					return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
				}

				@Override
				public <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.S.Visitor<R,A,E> v, A arg) throws E {
					return v.visit(this, arg);
				}

			}
			/**
			 * Implementation of {@link test.subtypes.nested.data.Outer.S.K.M}.
			 */
			public static abstract class M_Impl extends test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl implements test.subtypes.nested.data.Outer.S.K.M {
				/**
				 * Implementation of {@link test.subtypes.nested.data.Outer.S.K.M.N}.
				 */
				public static class N_Impl extends test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl implements test.subtypes.nested.data.Outer.S.K.M.N {

					private int _n = 0;

					/**
					 * Creates a {@link N_Impl} instance.
					 *
					 * @see test.subtypes.nested.data.Outer.S.K.M.N#create()
					 */
					public N_Impl() {
						super();
					}

					@Override
					public TypeKind kind() {
						return TypeKind.N;
					}

					@Override
					public final int getN() {
						return _n;
					}

					@Override
					public test.subtypes.nested.data.Outer.S.K.M.N setN(int value) {
						internalSetN(value);
						return this;
					}

					/** Internal setter for {@link #getN()} without chain call utility. */
					protected final void internalSetN(int value) {
						_listener.beforeSet(this, N__PROP, value);
						_n = value;
						_listener.afterChanged(this, N__PROP);
					}

					@Override
					public test.subtypes.nested.data.Outer.S.K.M.N setK(String value) {
						internalSetK(value);
						return this;
					}

					@Override
					public test.subtypes.nested.data.Outer.S.K.M.N setS(String value) {
						internalSetS(value);
						return this;
					}

					@Override
					public String jsonType() {
						return N__TYPE;
					}

					@SuppressWarnings("hiding")
					static final java.util.List<String> PROPERTIES;
					static {
						java.util.List<String> local = java.util.Arrays.asList(
							N__PROP);
						java.util.List<String> tmp = new java.util.ArrayList<>();
						tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.PROPERTIES);
						tmp.addAll(local);
						PROPERTIES = java.util.Collections.unmodifiableList(tmp);
					}

					@SuppressWarnings("hiding")
					static final java.util.Set<String> TRANSIENT_PROPERTIES;
					static {
						java.util.HashSet<String> tmp = new java.util.HashSet<>();
						tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.TRANSIENT_PROPERTIES);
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
							case N__PROP: return getN();
							default: return super.get(field);
						}
					}

					@Override
					public void set(String field, Object value) {
						switch (field) {
							case N__PROP: internalSetN((int) value); break;
							default: super.set(field, value); break;
						}
					}

					@Override
					protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
						super.writeFields(out);
						out.name(N__PROP);
						out.value(getN());
					}

					@Override
					protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
						switch (field) {
							case N__PROP: setN(in.nextInt()); break;
							default: super.readField(in, field);
						}
					}

					@Override
					public int typeId() {
						return N__TYPE_ID;
					}

					@Override
					protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
						super.writeFields(out);
						out.name(N__ID);
						out.value(getN());
					}

					/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.S.K.M.N} from a polymorphic composition. */
					public static test.subtypes.nested.data.Outer.S.K.M.N readN_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
						test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl result = new N_Impl();
						result.readContent(in);
						return result;
					}

					@Override
					protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
						switch (field) {
							case N__ID: setN(in.nextInt()); break;
							default: super.readField(in, field);
						}
					}

					/** XML element name representing a {@link test.subtypes.nested.data.Outer.S.K.M.N} type. */
					public static final String N__XML_ELEMENT = "n";

					/** XML attribute or element name of a {@link #getN} property. */
					private static final String N__XML_ATTR = "n";

					@Override
					public String getXmlTagName() {
						return N__XML_ELEMENT;
					}

					/** Serializes all fields that are written as XML attributes. */
					@Override
					protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
						super.writeAttributes(out);
						out.writeAttribute(N__XML_ATTR, Integer.toString(getN()));
					}

					/** Serializes all fields that are written as XML elements. */
					@Override
					protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
						super.writeElements(out);
						// No element fields.
					}

					/** Creates a new {@link test.subtypes.nested.data.Outer.S.K.M.N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
					public static N_Impl readN_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
						N_Impl result = new N_Impl();
						result.readContentXml(in);
						return result;
					}

					@Override
					protected void readFieldXmlAttribute(String name, String value) {
						switch (name) {
							case N__XML_ATTR: {
								setN(Integer.parseInt(value));
								break;
							}
							default: {
								super.readFieldXmlAttribute(name, value);
							}
						}
					}

					@Override
					protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
						switch (localName) {
							case N__XML_ATTR: {
								setN(Integer.parseInt(in.getElementText()));
								break;
							}
							default: {
								super.readFieldXmlElement(in, localName);
							}
						}
					}

					@Override
					public <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.S.K.M.Visitor<R,A,E> v, A arg) throws E {
						return v.visit(this, arg);
					}

				}

				/**
				 * Creates a {@link M_Impl} instance.
				 */
				public M_Impl() {
					super();
				}

				@Override
				public test.subtypes.nested.data.Outer.S.K.M setK(String value) {
					internalSetK(value);
					return this;
				}

				@Override
				public test.subtypes.nested.data.Outer.S.K.M setS(String value) {
					internalSetS(value);
					return this;
				}

				/** XML element name representing a {@link test.subtypes.nested.data.Outer.S.K.M} type. */
				public static final String M__XML_ELEMENT = "m";

				/** Serializes all fields that are written as XML attributes. */
				@Override
				protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeAttributes(out);
				}

				/** Serializes all fields that are written as XML elements. */
				@Override
				protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
					super.writeElements(out);
					// No element fields.
				}

				/** Creates a new {@link test.subtypes.nested.data.Outer.S.K.M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static M_Impl readM_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					switch (in.getLocalName()) {
						case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.N__XML_ELEMENT: {
							return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_XmlContent(in);
						}

						default: {
							internalSkipUntilMatchingEndElement(in);
							return null;
						}
					}
				}

				@Override
				protected void readFieldXmlAttribute(String name, String value) {
					switch (name) {
						default: {
							super.readFieldXmlAttribute(name, value);
						}
					}
				}

				@Override
				protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
					switch (localName) {
						default: {
							super.readFieldXmlElement(in, localName);
						}
					}
				}

				@Override
				public final <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.S.Visitor<R,A,E> v, A arg) throws E {
					return visit((test.subtypes.nested.data.Outer.S.K.M.Visitor<R,A,E>) v, arg);
				}

			}

			private String _k = null;

			/**
			 * Creates a {@link K_Impl} instance.
			 *
			 * @see test.subtypes.nested.data.Outer.S.K#create()
			 */
			public K_Impl() {
				super();
			}

			@Override
			public TypeKind kind() {
				return TypeKind.K;
			}

			@Override
			public final String getK() {
				return _k;
			}

			@Override
			public test.subtypes.nested.data.Outer.S.K setK(String value) {
				internalSetK(value);
				return this;
			}

			/** Internal setter for {@link #getK()} without chain call utility. */
			protected final void internalSetK(String value) {
				_listener.beforeSet(this, K__PROP, value);
				_k = value;
				_listener.afterChanged(this, K__PROP);
			}

			@Override
			public final boolean hasK() {
				return _k != null;
			}

			@Override
			public test.subtypes.nested.data.Outer.S.K setS(String value) {
				internalSetS(value);
				return this;
			}

			@Override
			public String jsonType() {
				return K__TYPE;
			}

			@SuppressWarnings("hiding")
			static final java.util.List<String> PROPERTIES;
			static {
				java.util.List<String> local = java.util.Arrays.asList(
					K__PROP);
				java.util.List<String> tmp = new java.util.ArrayList<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.PROPERTIES);
				tmp.addAll(local);
				PROPERTIES = java.util.Collections.unmodifiableList(tmp);
			}

			@SuppressWarnings("hiding")
			static final java.util.Set<String> TRANSIENT_PROPERTIES;
			static {
				java.util.HashSet<String> tmp = new java.util.HashSet<>();
				tmp.addAll(test.subtypes.nested.data.impl.Outer_Impl.S_Impl.TRANSIENT_PROPERTIES);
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
					case K__PROP: return getK();
					default: return super.get(field);
				}
			}

			@Override
			public void set(String field, Object value) {
				switch (field) {
					case K__PROP: internalSetK((String) value); break;
					default: super.set(field, value); break;
				}
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
				super.writeFields(out);
				if (hasK()) {
					out.name(K__PROP);
					out.value(getK());
				}
			}

			@Override
			protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
				switch (field) {
					case K__PROP: setK(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
					default: super.readField(in, field);
				}
			}

			@Override
			public int typeId() {
				return K__TYPE_ID;
			}

			@Override
			protected void writeFields(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
				super.writeFields(out);
				if (hasK()) {
					out.name(K__ID);
					out.value(getK());
				}
			}

			/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.S.K} from a polymorphic composition. */
			public static test.subtypes.nested.data.Outer.S.K readK_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl result = new K_Impl();
				result.readContent(in);
				return result;
			}

			/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer.S.K}, if the name of its first field has already been read (negative, if there is no field). */
			public static test.subtypes.nested.data.Outer.S.K readK_Content(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl result = new K_Impl();
				if (field >= 0) {
					result.readField(in, field);
				}
				result.readContent(in);
				return result;
			}

			@Override
			protected void readField(de.haumacher.msgbuf.binary.DataReader in, int field) throws java.io.IOException {
				switch (field) {
					case K__ID: setK(in.nextString()); break;
					default: super.readField(in, field);
				}
			}

			/** XML element name representing a {@link test.subtypes.nested.data.Outer.S.K} type. */
			public static final String K__XML_ELEMENT = "k";

			/** XML attribute or element name of a {@link #getK} property. */
			private static final String K__XML_ATTR = "k";

			@Override
			public String getXmlTagName() {
				return K__XML_ELEMENT;
			}

			/** Serializes all fields that are written as XML attributes. */
			@Override
			protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeAttributes(out);
				if (hasK() && internalIsXmlTextAttribute(getK())) {
					out.writeAttribute(K__XML_ATTR, getK());
				}
			}

			/** Serializes all fields that are written as XML elements. */
			@Override
			protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
				super.writeElements(out);
				if (hasK() && !internalIsXmlTextAttribute(getK())) {
					out.writeStartElement(K__XML_ATTR);
					out.writeCharacters(getK());
					out.writeEndElement();
				}
			}

			/** Creates a new {@link test.subtypes.nested.data.Outer.S.K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static K_Impl readK_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				K_Impl result = new K_Impl();
				result.readContentXml(in);
				return result;
			}

			/** Reads a {@link test.subtypes.nested.data.Outer.S.K} or a value of a subtype from the currently open element, whose name is the type of the value. */
			public static K_Impl readK_XmlElement(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				switch (in.getLocalName()) {
					case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.K__XML_ELEMENT: {
						return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_XmlContent(in);
					}

					case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.L__XML_ELEMENT: {
						return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_XmlContent(in);
					}

					case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.N__XML_ELEMENT: {
						return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_XmlContent(in);
					}

					default: {
						internalSkipUntilMatchingEndElement(in);
						return null;
					}
				}
			}

			/** Reads the value of a field of type {@link test.subtypes.nested.data.Outer.S.K} from the currently open element, which contains either the properties of the value, or an element with the name of a subtype. */
			public static K_Impl readK_XmlField(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				K_Impl result = new K_Impl();
				int attributes = in.getAttributeCount();
				for (int n = 0; n < attributes; n++) {
					result.readFieldXmlAttribute(in.getAttributeLocalName(n), in.getAttributeValue(n));
				}
				if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
					return result;
				}

				if (attributes == 0) {
					switch (in.getLocalName()) {
						case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.L__XML_ELEMENT: {
							K_Impl value = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_XmlContent(in);
							internalSkipUntilMatchingEndElement(in);
							return value;
						}

						case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.N__XML_ELEMENT: {
							K_Impl value = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_XmlContent(in);
							internalSkipUntilMatchingEndElement(in);
							return value;
						}

						case "k":
						case "s":
						// A property of a value of exactly this type.
						break;

						default: {
							internalSkipUntilMatchingEndElement(in);
							if (in.nextTag() == javax.xml.stream.XMLStreamConstants.END_ELEMENT) {
								// The only element, a value of an unknown type.
								return null;
							}
							// An unknown property of a value of exactly this type.
							break;
						}
					}
				}

				do {
					result.readFieldXmlElement(in, in.getLocalName());
				} while (in.nextTag() == javax.xml.stream.XMLStreamConstants.START_ELEMENT);
				return result;
			}

			@Override
			protected void readFieldXmlAttribute(String name, String value) {
				switch (name) {
					case K__XML_ATTR: {
						setK(value);
						break;
					}
					default: {
						super.readFieldXmlAttribute(name, value);
					}
				}
			}

			@Override
			protected void readFieldXmlElement(javax.xml.stream.XMLStreamReader in, String localName) throws javax.xml.stream.XMLStreamException {
				switch (localName) {
					case K__XML_ATTR: {
						setK(in.getElementText());
						break;
					}
					default: {
						super.readFieldXmlElement(in, localName);
					}
				}
			}

			/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
			private static boolean internalIsXmlTextAttribute(String text) {
				return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
			}

			@Override
			public <R,A,E extends Throwable> R visit(test.subtypes.nested.data.Outer.S.Visitor<R,A,E> v, A arg) throws E {
				return v.visit(this, arg);
			}

		}

		private String _s = "";

		/**
		 * Creates a {@link S_Impl} instance.
		 */
		public S_Impl() {
			super();
		}

		@Override
		public final String getS() {
			return _s;
		}

		@Override
		public test.subtypes.nested.data.Outer.S setS(String value) {
			internalSetS(value);
			return this;
		}

		/** Internal setter for {@link #getS()} without chain call utility. */
		protected final void internalSetS(String value) {
			_listener.beforeSet(this, S__PROP, value);
			_s = value;
			_listener.afterChanged(this, S__PROP);
		}

		protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

		@Override
		public test.subtypes.nested.data.Outer.S registerListener(de.haumacher.msgbuf.observer.Listener l) {
			internalRegisterListener(l);
			return this;
		}

		protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
			_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
		}

		@Override
		public test.subtypes.nested.data.Outer.S unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
			internalUnregisterListener(l);
			return this;
		}

		protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
			_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
		}

		static final java.util.List<String> PROPERTIES;
		static {
			java.util.List<String> local = java.util.Arrays.asList(
				S__PROP);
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
				case S__PROP: return getS();
				default: return test.subtypes.nested.data.Outer.S.super.get(field);
			}
		}

		@Override
		public void set(String field, Object value) {
			switch (field) {
				case S__PROP: internalSetS((String) value); break;
			}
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
			out.name(S__PROP);
			out.value(getS());
		}

		@Override
		protected void readField(de.haumacher.msgbuf.json.JsonReader in, String field) throws java.io.IOException {
			switch (field) {
				case S__PROP: setS(de.haumacher.msgbuf.json.JsonUtil.nextStringOptional(in)); break;
				default: super.readField(in, field);
			}
		}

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
			out.name(S__ID);
			out.value(getS());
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
				case S__ID: setS(in.nextString()); break;
				default: in.skipValue(); 
			}
		}

		/** XML element name representing a {@link test.subtypes.nested.data.Outer.S} type. */
		public static final String S__XML_ELEMENT = "s";

		/** XML attribute or element name of a {@link #getS} property. */
		private static final String S__XML_ATTR = "s";

		@Override
		public final void writeContent(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			writeAttributes(out);
			writeElements(out);
		}

		/** Serializes all fields that are written as XML attributes. */
		protected void writeAttributes(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			if (internalIsXmlTextAttribute(getS())) {
				out.writeAttribute(S__XML_ATTR, getS());
			}
		}

		/** Serializes all fields that are written as XML elements. */
		protected void writeElements(javax.xml.stream.XMLStreamWriter out) throws javax.xml.stream.XMLStreamException {
			if (!internalIsXmlTextAttribute(getS())) {
				out.writeStartElement(S__XML_ATTR);
				out.writeCharacters(getS());
				out.writeEndElement();
			}
		}

		/** Creates a new {@link test.subtypes.nested.data.Outer.S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static S_Impl readS_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			switch (in.getLocalName()) {
				case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.K__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_XmlContent(in);
				}

				case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.L__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_XmlContent(in);
				}

				case test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.N__XML_ELEMENT: {
					return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_XmlContent(in);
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
				case S__XML_ATTR: {
					setS(value);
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
				case S__XML_ATTR: {
					setS(in.getElementText());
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

		/** Whether the given text can be read back from an attribute value, where line breaks and tabs are normalized to blanks. */
		private static boolean internalIsXmlTextAttribute(String text) {
			return text == null || (text.indexOf('\n') < 0 && text.indexOf('\r') < 0 && text.indexOf('\t') < 0);
		}

	}

	/**
	 * Creates a {@link Outer_Impl} instance.
	 *
	 * @see test.subtypes.nested.data.Outer#create()
	 */
	public Outer_Impl() {
		super();
	}

	protected de.haumacher.msgbuf.observer.Listener _listener = de.haumacher.msgbuf.observer.Listener.NONE;

	@Override
	public test.subtypes.nested.data.Outer registerListener(de.haumacher.msgbuf.observer.Listener l) {
		internalRegisterListener(l);
		return this;
	}

	protected final void internalRegisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.register(_listener, l);
	}

	@Override
	public test.subtypes.nested.data.Outer unregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		internalUnregisterListener(l);
		return this;
	}

	protected final void internalUnregisterListener(de.haumacher.msgbuf.observer.Listener l) {
		_listener = de.haumacher.msgbuf.observer.Listener.unregister(_listener, l);
	}

	@Override
	public String jsonType() {
		return OUTER__TYPE;
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.json.JsonWriter out) throws java.io.IOException {
		writeContent(out);
	}

	@Override
	public final void writeTo(de.haumacher.msgbuf.binary.DataWriter out) throws java.io.IOException {
		out.beginObject();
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
		// No fields to write, hook for subclasses.
	}

	/** Helper for creating an object of type {@link test.subtypes.nested.data.Outer} from a polymorphic composition. */
	public static test.subtypes.nested.data.Outer readOuter_Content(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		test.subtypes.nested.data.impl.Outer_Impl result = new Outer_Impl();
		result.readContent(in);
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
			default: in.skipValue(); 
		}
	}

	/** XML element name representing a {@link test.subtypes.nested.data.Outer} type. */
	public static final String OUTER__XML_ELEMENT = "outer";

	@Override
	public String getXmlTagName() {
		return OUTER__XML_ELEMENT;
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
		// No element fields.
	}

	/** Creates a new {@link test.subtypes.nested.data.Outer} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Outer_Impl readOuter_XmlContent(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		Outer_Impl result = new Outer_Impl();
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

}
