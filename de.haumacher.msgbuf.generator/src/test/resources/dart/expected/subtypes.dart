import 'package:jsontool/jsontool.dart';

/// Common functionality for JSON generation and parsing.
abstract class _JsonObject {
	@override
	String toString() {
		var buffer = StringBuffer();
		writeTo(jsonStringWriter(buffer));
		return buffer.toString();
	}

	/// The ID to announce the type of the object.
	String _jsonType();

	/// Reads the object contents (after the type information).
	void _readContent(JsonReader json) {
		json.expectObject();
		while (json.hasNextKey()) {
			var key = json.nextKey();
			_readProperty(key!, json);
		}
	}

	/// Reads the value of the property with the given name.
	void _readProperty(String key, JsonReader json) {
		json.skipAnyValue();
	}

	/// Writes this object to the given writer (including type information).
	void writeTo(JsonSink json) {
		json.startArray();
		json.addString(_jsonType());
		writeContent(json);
		json.endArray();
	}

	/// Writes the contents of this object to the given writer (excluding type information).
	void writeContent(JsonSink json) {
		json.startObject();
		_writeProperties(json);
		json.endObject();
	}

	/// Writes all key/value pairs of this object.
	void _writeProperties(JsonSink json) {
		// No properties.
	}
}

///  Concrete root of a hierarchy.
class R extends _JsonObject {
	String a;

	/// Creates a R.
	R({
			this.a = "",
	});

	/// Parses a R from a string source.
	static R? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a R instance from the given reader.
	static R? read(JsonReader json) {
		if (json.tryArray()) {
			// A value of a subtype with its type.
			R? result;

			if (!json.hasNext()) {
				return null;
			}

			switch (json.expectString()) {
				case "R": result = R(); break;
				case "C1": result = C1(); break;
				default: result = null;
			}

			if (!json.hasNext() || json.tryNull()) {
				return null;
			}

			if (result == null) {
				json.skipAnyValue();
			} else {
				result._readContent(json);
			}
			json.endArray();

			return result;
		}

		R result = R();
		result._readContent(json);
		return result;
	}

	@override
	String _jsonType() => "R";

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "a": {
				a = json.expectString();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("a");
		json.addString(a);
	}

}

/// Visitor interface for A.
abstract class AVisitor<R, A> {
	R visitC1(C1 self, A arg);
}

///  Abstract message below a concrete root.
abstract class A extends R {
	String b;

	/// Creates a A.
	A({
			super.a,
			this.b = "",
	});

	/// Parses a A from a string source.
	static A? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a A instance from the given reader.
	static A? read(JsonReader json) {
		A? result;

		json.expectArray();
		if (!json.hasNext()) {
			return null;
		}

		switch (json.expectString()) {
			case "C1": result = C1(); break;
			default: result = null;
		}

		if (!json.hasNext() || json.tryNull()) {
			return null;
		}

		if (result == null) {
			json.skipAnyValue();
		} else {
			result._readContent(json);
		}
		json.endArray();

		return result;
	}

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "b": {
				b = json.expectString();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("b");
		json.addString(b);
	}

	R visitA<R, A>(AVisitor<R, A> v, A arg);

}

class C1 extends A {
	int c;

	/// Creates a C1.
	C1({
			super.b,
			super.a,
			this.c = 0,
	});

	/// Parses a C1 from a string source.
	static C1? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a C1 instance from the given reader.
	static C1 read(JsonReader json) {
		C1 result = C1();
		result._readContent(json);
		return result;
	}

	@override
	String _jsonType() => "C1";

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "c": {
				c = json.expectInt();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("c");
		json.addNumber(c);
	}

	@override
	R visitA<R, A>(AVisitor<R, A> v, A arg) => v.visitC1(this, arg);

}

/// Visitor interface for S.
abstract class SVisitor<R, A> {
	R visitK(K self, A arg);
}

///  Abstract root of a hierarchy.
abstract class S extends _JsonObject {
	String s;

	/// Creates a S.
	S({
			this.s = "",
	});

	/// Parses a S from a string source.
	static S? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a S instance from the given reader.
	static S? read(JsonReader json) {
		S? result;

		json.expectArray();
		if (!json.hasNext()) {
			return null;
		}

		switch (json.expectString()) {
			case "K": result = K(); break;
			case "L": result = L(); break;
			default: result = null;
		}

		if (!json.hasNext() || json.tryNull()) {
			return null;
		}

		if (result == null) {
			json.skipAnyValue();
		} else {
			result._readContent(json);
		}
		json.endArray();

		return result;
	}

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "s": {
				s = json.expectString();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("s");
		json.addString(s);
	}

	R visitS<R, A>(SVisitor<R, A> v, A arg);

}

///  Concrete message with a subtype below an abstract root.
class K extends S {
	String k;

	/// Creates a K.
	K({
			super.s,
			this.k = "",
	});

	/// Parses a K from a string source.
	static K? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a K instance from the given reader.
	static K? read(JsonReader json) {
		if (json.tryArray()) {
			// A value of a subtype with its type.
			K? result;

			if (!json.hasNext()) {
				return null;
			}

			switch (json.expectString()) {
				case "K": result = K(); break;
				case "L": result = L(); break;
				default: result = null;
			}

			if (!json.hasNext() || json.tryNull()) {
				return null;
			}

			if (result == null) {
				json.skipAnyValue();
			} else {
				result._readContent(json);
			}
			json.endArray();

			return result;
		}

		K result = K();
		result._readContent(json);
		return result;
	}

	@override
	String _jsonType() => "K";

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "k": {
				k = json.expectString();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("k");
		json.addString(k);
	}

	@override
	R visitS<R, A>(SVisitor<R, A> v, A arg) => v.visitK(this, arg);

}

class L extends K {
	String l;

	/// Creates a L.
	L({
			super.k,
			super.s,
			this.l = "",
	});

	/// Parses a L from a string source.
	static L? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a L instance from the given reader.
	static L read(JsonReader json) {
		L result = L();
		result._readContent(json);
		return result;
	}

	@override
	String _jsonType() => "L";

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "l": {
				l = json.expectString();
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		json.addKey("l");
		json.addString(l);
	}

}

class Holder extends _JsonObject {
	R? r;

	A? a;

	C1? c1;

	S? s;

	K? k;

	List<R> rs;

	List<K> ks;

	/// Creates a Holder.
	Holder({
			this.r,
			this.a,
			this.c1,
			this.s,
			this.k,
			this.rs = const [],
			this.ks = const [],
	});

	/// Parses a Holder from a string source.
	static Holder? fromString(String source) {
		return read(JsonReader.fromString(source));
	}

	/// Reads a Holder instance from the given reader.
	static Holder read(JsonReader json) {
		Holder result = Holder();
		result._readContent(json);
		return result;
	}

	@override
	String _jsonType() => "Holder";

	@override
	void _readProperty(String key, JsonReader json) {
		switch (key) {
			case "r": {
				r = json.tryNull() ? null : R.read(json);
				break;
			}
			case "a": {
				a = json.tryNull() ? null : A.read(json);
				break;
			}
			case "c1": {
				c1 = json.tryNull() ? null : C1.read(json);
				break;
			}
			case "s": {
				s = json.tryNull() ? null : S.read(json);
				break;
			}
			case "k": {
				k = json.tryNull() ? null : K.read(json);
				break;
			}
			case "rs": {
				json.expectArray();
				rs = [];
				while (json.hasNext()) {
					if (!json.tryNull()) {
						var value = R.read(json);
						if (value != null) {
							rs.add(value);
						}
					}
				}
				break;
			}
			case "ks": {
				json.expectArray();
				ks = [];
				while (json.hasNext()) {
					if (!json.tryNull()) {
						var value = K.read(json);
						if (value != null) {
							ks.add(value);
						}
					}
				}
				break;
			}
			default: super._readProperty(key, json);
		}
	}

	@override
	void _writeProperties(JsonSink json) {
		super._writeProperties(json);

		var _r = r;
		if (_r != null) {
			json.addKey("r");
			if (_r._jsonType() == "R") {
				_r.writeContent(json);
			} else {
				_r.writeTo(json);
			}
		}

		var _a = a;
		if (_a != null) {
			json.addKey("a");
			_a.writeTo(json);
		}

		var _c1 = c1;
		if (_c1 != null) {
			json.addKey("c1");
			_c1.writeContent(json);
		}

		var _s = s;
		if (_s != null) {
			json.addKey("s");
			_s.writeTo(json);
		}

		var _k = k;
		if (_k != null) {
			json.addKey("k");
			if (_k._jsonType() == "K") {
				_k.writeContent(json);
			} else {
				_k.writeTo(json);
			}
		}

		json.addKey("rs");
		json.startArray();
		for (var _element in rs) {
			if (_element._jsonType() == "R") {
				_element.writeContent(json);
			} else {
				_element.writeTo(json);
			}
		}
		json.endArray();

		json.addKey("ks");
		json.startArray();
		for (var _element in ks) {
			if (_element._jsonType() == "K") {
				_element.writeContent(json);
			} else {
				_element.writeTo(json);
			}
		}
		json.endArray();
	}

}

