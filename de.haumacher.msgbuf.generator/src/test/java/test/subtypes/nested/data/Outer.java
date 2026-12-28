package test.subtypes.nested.data;

/**
 * Namespace for the hierarchies.
 */
public interface Outer extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {
	/**
	 * Concrete root of a hierarchy, with nested subtypes.
	 */
	public interface R extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

		/** Type codes for the {@link test.subtypes.nested.data.Outer.R} hierarchy. */
		public enum TypeKind {

			/** Type literal for {@link test.subtypes.nested.data.Outer.R}. */
			R,

			/** Type literal for {@link test.subtypes.nested.data.Outer.R.A.C1}. */
			C_1,

			/** Type literal for {@link test.subtypes.nested.data.Outer.B.D}. */
			D,

			/** Type literal for {@link test.subtypes.nested.data.Outer.R.C2}. */
			C_2,
			;

		}
		public interface A extends test.subtypes.nested.data.Outer.R {

			/** Visitor interface for the {@link test.subtypes.nested.data.Outer.R.A} hierarchy.*/
			public interface Visitor<R,A,E extends Throwable> {

				/** Visit case for {@link test.subtypes.nested.data.Outer.R.A.C1}.*/
				R visit(test.subtypes.nested.data.Outer.R.A.C1 self, A arg) throws E;

			}
			public interface C1 extends test.subtypes.nested.data.Outer.R.A {

				/**
				 * Creates a {@link test.subtypes.nested.data.Outer.R.A.C1} instance.
				 */
				static test.subtypes.nested.data.Outer.R.A.C1 create() {
					return new test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl();
				}

				/** Identifier for the {@link test.subtypes.nested.data.Outer.R.A.C1} type in JSON format. */
				String C_1__TYPE = "C1";

				/** @see #getC() */
				String C__PROP = "c";

				/** Identifier for the {@link test.subtypes.nested.data.Outer.R.A.C1} type in binary format. */
				static final int C_1__TYPE_ID = 2;

				/** Identifier for the property {@link #getC()} in binary format. */
				static final int C__ID = 3;

				int getC();

				/**
				 * @see #getC()
				 */
				test.subtypes.nested.data.Outer.R.A.C1 setC(int value);

				@Override
				test.subtypes.nested.data.Outer.R.A.C1 setB(String value);

				@Override
				test.subtypes.nested.data.Outer.R.A.C1 setA(String value);

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.R.A.C1 readC1(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
					if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
						// A value of a subtype with its type.
						test.subtypes.nested.data.Outer.R.A.C1 result;
						in.beginArray();
						String type = in.nextString();
						switch (type) {
							case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE: result = test.subtypes.nested.data.Outer.R.A.C1.readC1(in); break;
							case test.subtypes.nested.data.Outer.B.D.D__TYPE: result = test.subtypes.nested.data.Outer.B.D.readD(in); break;
							default: in.skipValue(); result = null; break;
						}
						in.endArray();
						return result;
					}

					test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl();
					result.readContent(in);
					return result;
				}

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.R.A.C1 readC1(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
					in.beginObject();
					test.subtypes.nested.data.Outer.R.A.C1 result;
					int field = in.hasNext() ? in.nextName() : -1;
					if (field == 0) {
						int type = in.nextInt();
						switch (type) {
							case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_Content(in); break;
							case test.subtypes.nested.data.Outer.B.D.D__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_Content(in); break;
							default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
						}
					} else {
						// A value of exactly this type.
						result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_Content(in, field);
					}
					in.endObject();
					return result;
				}

				/** Creates a new {@link C1} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static C1 readC1(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					in.nextTag();
					return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_XmlContent(in);
				}

			}

			/** @see #getB() */
			String B__PROP = "b";

			/** Identifier for the property {@link #getB()} in binary format. */
			static final int B__ID = 2;

			String getB();

			/**
			 * @see #getB()
			 */
			test.subtypes.nested.data.Outer.R.A setB(String value);

			@Override
			test.subtypes.nested.data.Outer.R.A setA(String value);

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.R.A readA(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
				test.subtypes.nested.data.Outer.R.A result;
				in.beginArray();
				String type = in.nextString();
				switch (type) {
					case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE: result = test.subtypes.nested.data.Outer.R.A.C1.readC1(in); break;
					case test.subtypes.nested.data.Outer.B.D.D__TYPE: result = test.subtypes.nested.data.Outer.B.D.readD(in); break;
					default: in.skipValue(); result = null; break;
				}
				in.endArray();
				return result;
			}

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.R.A readA(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				in.beginObject();
				int typeField = in.nextName();
				assert typeField == 0;
				int type = in.nextInt();
				test.subtypes.nested.data.Outer.R.A result;
				switch (type) {
					case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_Content(in); break;
					case test.subtypes.nested.data.Outer.B.D.D__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_Content(in); break;
					default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
				}
				in.endObject();
				return result;
			}

			/** Creates a new {@link A} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static A readA(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				in.nextTag();
				return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.readA_XmlContent(in);
			}

			/** Accepts the given visitor. */
			public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

		}
		public interface C2 extends test.subtypes.nested.data.Outer.R {

			/**
			 * Creates a {@link test.subtypes.nested.data.Outer.R.C2} instance.
			 */
			static test.subtypes.nested.data.Outer.R.C2 create() {
				return new test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl();
			}

			/** Identifier for the {@link test.subtypes.nested.data.Outer.R.C2} type in JSON format. */
			String C_2__TYPE = "C2";

			/** @see #getChildren() */
			String CHILDREN__PROP = "children";

			/** Identifier for the {@link test.subtypes.nested.data.Outer.R.C2} type in binary format. */
			static final int C_2__TYPE_ID = 4;

			/** Identifier for the property {@link #getChildren()} in binary format. */
			static final int CHILDREN__ID = 2;

			java.util.List<test.subtypes.nested.data.Outer.R> getChildren();

			/**
			 * @see #getChildren()
			 */
			test.subtypes.nested.data.Outer.R.C2 setChildren(java.util.List<? extends test.subtypes.nested.data.Outer.R> value);

			/**
			 * Adds a value to the {@link #getChildren()} list.
			 */
			test.subtypes.nested.data.Outer.R.C2 addChildren(test.subtypes.nested.data.Outer.R value);

			/**
			 * Removes a value from the {@link #getChildren()} list.
			 */
			void removeChildren(test.subtypes.nested.data.Outer.R value);

			@Override
			test.subtypes.nested.data.Outer.R.C2 setA(String value);

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.R.C2 readC2(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl();
				result.readContent(in);
				return result;
			}

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.R.C2 readC2(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				in.beginObject();
				test.subtypes.nested.data.Outer.R.C2 result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.readC2_Content(in);
				in.endObject();
				return result;
			}

			/** Creates a new {@link C2} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static C2 readC2(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				in.nextTag();
				return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.readC2_XmlContent(in);
			}

		}

		/**
		 * Creates a {@link test.subtypes.nested.data.Outer.R} instance.
		 */
		static test.subtypes.nested.data.Outer.R create() {
			return new test.subtypes.nested.data.impl.Outer_Impl.R_Impl();
		}

		/** Identifier for the {@link test.subtypes.nested.data.Outer.R} type in JSON format. */
		String R__TYPE = "R";

		/** @see #getA() */
		String A__PROP = "a";

		/** Identifier for the {@link test.subtypes.nested.data.Outer.R} type in binary format. */
		static final int R__TYPE_ID = 1;

		/** Identifier for the property {@link #getA()} in binary format. */
		static final int A__ID = 1;

		/** The type code of this instance. */
		TypeKind kind();

		String getA();

		/**
		 * @see #getA()
		 */
		test.subtypes.nested.data.Outer.R setA(String value);

		@Override
		public test.subtypes.nested.data.Outer.R registerListener(de.haumacher.msgbuf.observer.Listener l);

		@Override
		public test.subtypes.nested.data.Outer.R unregisterListener(de.haumacher.msgbuf.observer.Listener l);

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.R readR(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
			if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
				// A value of a subtype with its type.
				test.subtypes.nested.data.Outer.R result;
				in.beginArray();
				String type = in.nextString();
				switch (type) {
					case test.subtypes.nested.data.Outer.R.R__TYPE: result = test.subtypes.nested.data.Outer.R.readR(in); break;
					case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE: result = test.subtypes.nested.data.Outer.R.A.C1.readC1(in); break;
					case test.subtypes.nested.data.Outer.B.D.D__TYPE: result = test.subtypes.nested.data.Outer.B.D.readD(in); break;
					case test.subtypes.nested.data.Outer.R.C2.C_2__TYPE: result = test.subtypes.nested.data.Outer.R.C2.readC2(in); break;
					default: in.skipValue(); result = null; break;
				}
				in.endArray();
				return result;
			}

			test.subtypes.nested.data.impl.Outer_Impl.R_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.R_Impl();
			result.readContent(in);
			return result;
		}

		/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nested.data.Outer.R} hierarchy. */
		abstract int typeId();

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.R readR(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
			in.beginObject();
			test.subtypes.nested.data.Outer.R result;
			int field = in.hasNext() ? in.nextName() : -1;
			if (field == 0) {
				int type = in.nextInt();
				switch (type) {
					case test.subtypes.nested.data.Outer.R.R__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_Content(in); break;
					case test.subtypes.nested.data.Outer.R.A.C1.C_1__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.A_Impl.C1_Impl.readC1_Content(in); break;
					case test.subtypes.nested.data.Outer.B.D.D__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_Content(in); break;
					case test.subtypes.nested.data.Outer.R.C2.C_2__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.C2_Impl.readC2_Content(in); break;
					default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
				}
			} else {
				// A value of exactly this type.
				result = test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_Content(in, field);
			}
			in.endObject();
			return result;
		}

		/** Creates a new {@link R} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static R readR(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			in.nextTag();
			return test.subtypes.nested.data.impl.Outer_Impl.R_Impl.readR_XmlContent(in);
		}

	}
	/**
	 * Abstract message below a concrete message.
	 */
	public interface B extends test.subtypes.nested.data.Outer.R.A.C1 {

		/** Visitor interface for the {@link test.subtypes.nested.data.Outer.B} hierarchy.*/
		public interface Visitor<R,A,E extends Throwable> {

			/** Visit case for {@link test.subtypes.nested.data.Outer.B.D}.*/
			R visit(test.subtypes.nested.data.Outer.B.D self, A arg) throws E;

		}
		public interface D extends test.subtypes.nested.data.Outer.B {

			/**
			 * Creates a {@link test.subtypes.nested.data.Outer.B.D} instance.
			 */
			static test.subtypes.nested.data.Outer.B.D create() {
				return new test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl();
			}

			/** Identifier for the {@link test.subtypes.nested.data.Outer.B.D} type in JSON format. */
			String D__TYPE = "D";

			/** @see #getD() */
			String D__PROP = "d";

			/** Identifier for the {@link test.subtypes.nested.data.Outer.B.D} type in binary format. */
			static final int D__TYPE_ID = 3;

			/** Identifier for the property {@link #getD()} in binary format. */
			static final int D__ID = 5;

			int getD();

			/**
			 * @see #getD()
			 */
			test.subtypes.nested.data.Outer.B.D setD(int value);

			@Override
			test.subtypes.nested.data.Outer.B.D setInner(test.subtypes.nested.data.Outer.R value);

			@Override
			test.subtypes.nested.data.Outer.B.D setC(int value);

			@Override
			test.subtypes.nested.data.Outer.B.D setB(String value);

			@Override
			test.subtypes.nested.data.Outer.B.D setA(String value);

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.B.D readD(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
				test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl();
				result.readContent(in);
				return result;
			}

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.B.D readD(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				in.beginObject();
				test.subtypes.nested.data.Outer.B.D result = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_Content(in);
				in.endObject();
				return result;
			}

			/** Creates a new {@link D} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static D readD(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				in.nextTag();
				return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_XmlContent(in);
			}

		}

		/** @see #getInner() */
		String INNER__PROP = "inner";

		/** Identifier for the property {@link #getInner()} in binary format. */
		static final int INNER__ID = 4;

		/**
		 * Referencing the root recursively.
		 */
		test.subtypes.nested.data.Outer.R getInner();

		/**
		 * @see #getInner()
		 */
		test.subtypes.nested.data.Outer.B setInner(test.subtypes.nested.data.Outer.R value);

		/**
		 * Checks, whether {@link #getInner()} has a value.
		 */
		boolean hasInner();

		@Override
		test.subtypes.nested.data.Outer.B setC(int value);

		@Override
		test.subtypes.nested.data.Outer.B setB(String value);

		@Override
		test.subtypes.nested.data.Outer.B setA(String value);

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.B readB(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
			test.subtypes.nested.data.Outer.B result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case test.subtypes.nested.data.Outer.B.D.D__TYPE: result = test.subtypes.nested.data.Outer.B.D.readD(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.B readB(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
			in.beginObject();
			int typeField = in.nextName();
			assert typeField == 0;
			int type = in.nextInt();
			test.subtypes.nested.data.Outer.B result;
			switch (type) {
				case test.subtypes.nested.data.Outer.B.D.D__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.B_Impl.D_Impl.readD_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
			in.endObject();
			return result;
		}

		/** Creates a new {@link B} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static B readB(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			in.nextTag();
			return test.subtypes.nested.data.impl.Outer_Impl.B_Impl.readB_XmlContent(in);
		}

		/** Accepts the given visitor. */
		public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

	}
	public interface S extends de.haumacher.msgbuf.data.DataObject, de.haumacher.msgbuf.binary.BinaryDataObject, de.haumacher.msgbuf.observer.Observable, de.haumacher.msgbuf.xml.XmlSerializable {

		/** Type codes for the {@link test.subtypes.nested.data.Outer.S} hierarchy. */
		public enum TypeKind {

			/** Type literal for {@link test.subtypes.nested.data.Outer.S.K}. */
			K,

			/** Type literal for {@link test.subtypes.nested.data.Outer.S.K.L}. */
			L,

			/** Type literal for {@link test.subtypes.nested.data.Outer.S.K.M.N}. */
			N,
			;

		}

		/** Visitor interface for the {@link test.subtypes.nested.data.Outer.S} hierarchy.*/
		public interface Visitor<R,A,E extends Throwable> {

			/** Visit case for {@link test.subtypes.nested.data.Outer.S.K}.*/
			R visit(test.subtypes.nested.data.Outer.S.K self, A arg) throws E;

		}
		public interface K extends test.subtypes.nested.data.Outer.S {
			public interface L extends test.subtypes.nested.data.Outer.S.K {

				/**
				 * Creates a {@link test.subtypes.nested.data.Outer.S.K.L} instance.
				 */
				static test.subtypes.nested.data.Outer.S.K.L create() {
					return new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl();
				}

				/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K.L} type in JSON format. */
				String L__TYPE = "L";

				/** @see #getL() */
				String L__PROP = "l";

				/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K.L} type in binary format. */
				static final int L__TYPE_ID = 7;

				/** Identifier for the property {@link #getL()} in binary format. */
				static final int L__ID = 3;

				String getL();

				/**
				 * @see #getL()
				 */
				test.subtypes.nested.data.Outer.S.K.L setL(String value);

				@Override
				test.subtypes.nested.data.Outer.S.K.L setK(String value);

				@Override
				test.subtypes.nested.data.Outer.S.K.L setS(String value);

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.S.K.L readL(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
					test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl();
					result.readContent(in);
					return result;
				}

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.S.K.L readL(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
					in.beginObject();
					test.subtypes.nested.data.Outer.S.K.L result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_Content(in);
					in.endObject();
					return result;
				}

				/** Creates a new {@link L} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static L readL(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					in.nextTag();
					return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_XmlContent(in);
				}

			}
			public interface M extends test.subtypes.nested.data.Outer.S.K {

				/** Visitor interface for the {@link test.subtypes.nested.data.Outer.S.K.M} hierarchy.*/
				public interface Visitor<R,A,E extends Throwable> {

					/** Visit case for {@link test.subtypes.nested.data.Outer.S.K.M.N}.*/
					R visit(test.subtypes.nested.data.Outer.S.K.M.N self, A arg) throws E;

				}
				public interface N extends test.subtypes.nested.data.Outer.S.K.M {

					/**
					 * Creates a {@link test.subtypes.nested.data.Outer.S.K.M.N} instance.
					 */
					static test.subtypes.nested.data.Outer.S.K.M.N create() {
						return new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl();
					}

					/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K.M.N} type in JSON format. */
					String N__TYPE = "N";

					/** @see #getN() */
					String N__PROP = "n";

					/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K.M.N} type in binary format. */
					static final int N__TYPE_ID = 2;

					/** Identifier for the property {@link #getN()} in binary format. */
					static final int N__ID = 3;

					int getN();

					/**
					 * @see #getN()
					 */
					test.subtypes.nested.data.Outer.S.K.M.N setN(int value);

					@Override
					test.subtypes.nested.data.Outer.S.K.M.N setK(String value);

					@Override
					test.subtypes.nested.data.Outer.S.K.M.N setS(String value);

					/** Reads a new instance from the given reader. */
					static test.subtypes.nested.data.Outer.S.K.M.N readN(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
						test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl();
						result.readContent(in);
						return result;
					}

					/** Reads a new instance from the given reader. */
					static test.subtypes.nested.data.Outer.S.K.M.N readN(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
						in.beginObject();
						test.subtypes.nested.data.Outer.S.K.M.N result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_Content(in);
						in.endObject();
						return result;
					}

					/** Creates a new {@link N} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
					public static N readN(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
						in.nextTag();
						return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_XmlContent(in);
					}

				}

				@Override
				test.subtypes.nested.data.Outer.S.K.M setK(String value);

				@Override
				test.subtypes.nested.data.Outer.S.K.M setS(String value);

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.S.K.M readM(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
					test.subtypes.nested.data.Outer.S.K.M result;
					in.beginArray();
					String type = in.nextString();
					switch (type) {
						case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE: result = test.subtypes.nested.data.Outer.S.K.M.N.readN(in); break;
						default: in.skipValue(); result = null; break;
					}
					in.endArray();
					return result;
				}

				/** Reads a new instance from the given reader. */
				static test.subtypes.nested.data.Outer.S.K.M readM(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
					in.beginObject();
					int typeField = in.nextName();
					assert typeField == 0;
					int type = in.nextInt();
					test.subtypes.nested.data.Outer.S.K.M result;
					switch (type) {
						case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_Content(in); break;
						default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
					}
					in.endObject();
					return result;
				}

				/** Creates a new {@link M} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
				public static M readM(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
					in.nextTag();
					return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.readM_XmlContent(in);
				}

				/** Accepts the given visitor. */
				public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

			}

			/**
			 * Creates a {@link test.subtypes.nested.data.Outer.S.K} instance.
			 */
			static test.subtypes.nested.data.Outer.S.K create() {
				return new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl();
			}

			/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K} type in JSON format. */
			String K__TYPE = "K";

			/** @see #getK() */
			String K__PROP = "k";

			/** Identifier for the {@link test.subtypes.nested.data.Outer.S.K} type in binary format. */
			static final int K__TYPE_ID = 1;

			/** Identifier for the property {@link #getK()} in binary format. */
			static final int K__ID = 2;

			String getK();

			/**
			 * @see #getK()
			 */
			test.subtypes.nested.data.Outer.S.K setK(String value);

			/**
			 * Checks, whether {@link #getK()} has a value.
			 */
			boolean hasK();

			@Override
			test.subtypes.nested.data.Outer.S.K setS(String value);

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.S.K readK(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
				if (in.peek() == de.haumacher.msgbuf.json.JsonToken.BEGIN_ARRAY) {
					// A value of a subtype with its type.
					test.subtypes.nested.data.Outer.S.K result;
					in.beginArray();
					String type = in.nextString();
					switch (type) {
						case test.subtypes.nested.data.Outer.S.K.K__TYPE: result = test.subtypes.nested.data.Outer.S.K.readK(in); break;
						case test.subtypes.nested.data.Outer.S.K.L.L__TYPE: result = test.subtypes.nested.data.Outer.S.K.L.readL(in); break;
						case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE: result = test.subtypes.nested.data.Outer.S.K.M.N.readN(in); break;
						default: in.skipValue(); result = null; break;
					}
					in.endArray();
					return result;
				}

				test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl result = new test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl();
				result.readContent(in);
				return result;
			}

			/** Reads a new instance from the given reader. */
			static test.subtypes.nested.data.Outer.S.K readK(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
				in.beginObject();
				test.subtypes.nested.data.Outer.S.K result;
				int field = in.hasNext() ? in.nextName() : -1;
				if (field == 0) {
					int type = in.nextInt();
					switch (type) {
						case test.subtypes.nested.data.Outer.S.K.K__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_Content(in); break;
						case test.subtypes.nested.data.Outer.S.K.L.L__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_Content(in); break;
						case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_Content(in); break;
						default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
					}
				} else {
					// A value of exactly this type.
					result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_Content(in, field);
				}
				in.endObject();
				return result;
			}

			/** Creates a new {@link K} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
			public static K readK(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
				in.nextTag();
				return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_XmlContent(in);
			}

		}

		/** @see #getS() */
		String S__PROP = "s";

		/** Identifier for the property {@link #getS()} in binary format. */
		static final int S__ID = 1;

		/** The type code of this instance. */
		TypeKind kind();

		String getS();

		/**
		 * @see #getS()
		 */
		test.subtypes.nested.data.Outer.S setS(String value);

		@Override
		public test.subtypes.nested.data.Outer.S registerListener(de.haumacher.msgbuf.observer.Listener l);

		@Override
		public test.subtypes.nested.data.Outer.S unregisterListener(de.haumacher.msgbuf.observer.Listener l);

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.S readS(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
			test.subtypes.nested.data.Outer.S result;
			in.beginArray();
			String type = in.nextString();
			switch (type) {
				case test.subtypes.nested.data.Outer.S.K.K__TYPE: result = test.subtypes.nested.data.Outer.S.K.readK(in); break;
				case test.subtypes.nested.data.Outer.S.K.L.L__TYPE: result = test.subtypes.nested.data.Outer.S.K.L.readL(in); break;
				case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE: result = test.subtypes.nested.data.Outer.S.K.M.N.readN(in); break;
				default: in.skipValue(); result = null; break;
			}
			in.endArray();
			return result;
		}

		/** The binary identifier for this concrete type in the polymorphic {@link test.subtypes.nested.data.Outer.S} hierarchy. */
		abstract int typeId();

		/** Reads a new instance from the given reader. */
		static test.subtypes.nested.data.Outer.S readS(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
			in.beginObject();
			int typeField = in.nextName();
			assert typeField == 0;
			int type = in.nextInt();
			test.subtypes.nested.data.Outer.S result;
			switch (type) {
				case test.subtypes.nested.data.Outer.S.K.K__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.readK_Content(in); break;
				case test.subtypes.nested.data.Outer.S.K.L.L__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.L_Impl.readL_Content(in); break;
				case test.subtypes.nested.data.Outer.S.K.M.N.N__TYPE_ID: result = test.subtypes.nested.data.impl.Outer_Impl.S_Impl.K_Impl.M_Impl.N_Impl.readN_Content(in); break;
				default: result = null; while (in.hasNext()) { in.nextName(); in.skipValue(); }
			}
			in.endObject();
			return result;
		}

		/** Creates a new {@link S} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
		public static S readS(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
			in.nextTag();
			return test.subtypes.nested.data.impl.Outer_Impl.S_Impl.readS_XmlContent(in);
		}

		/** Accepts the given visitor. */
		public abstract <R,A,E extends Throwable> R visit(Visitor<R,A,E> v, A arg) throws E;

	}

	/**
	 * Creates a {@link test.subtypes.nested.data.Outer} instance.
	 */
	static test.subtypes.nested.data.Outer create() {
		return new test.subtypes.nested.data.impl.Outer_Impl();
	}

	/** Identifier for the {@link test.subtypes.nested.data.Outer} type in JSON format. */
	String OUTER__TYPE = "Outer";

	@Override
	public test.subtypes.nested.data.Outer registerListener(de.haumacher.msgbuf.observer.Listener l);

	@Override
	public test.subtypes.nested.data.Outer unregisterListener(de.haumacher.msgbuf.observer.Listener l);

	/** Reads a new instance from the given reader. */
	static test.subtypes.nested.data.Outer readOuter(de.haumacher.msgbuf.json.JsonReader in) throws java.io.IOException {
		test.subtypes.nested.data.impl.Outer_Impl result = new test.subtypes.nested.data.impl.Outer_Impl();
		result.readContent(in);
		return result;
	}

	/** Reads a new instance from the given reader. */
	static test.subtypes.nested.data.Outer readOuter(de.haumacher.msgbuf.binary.DataReader in) throws java.io.IOException {
		in.beginObject();
		test.subtypes.nested.data.Outer result = test.subtypes.nested.data.impl.Outer_Impl.readOuter_Content(in);
		in.endObject();
		return result;
	}

	/** Creates a new {@link Outer} and reads properties from the content (attributes and inner tags) of the currently open element in the given {@link javax.xml.stream.XMLStreamReader}. */
	public static Outer readOuter(javax.xml.stream.XMLStreamReader in) throws javax.xml.stream.XMLStreamException {
		in.nextTag();
		return test.subtypes.nested.data.impl.Outer_Impl.readOuter_XmlContent(in);
	}

}
