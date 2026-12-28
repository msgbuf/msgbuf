/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;

import de.haumacher.msgbuf.binary.BinaryDataObject;
import de.haumacher.msgbuf.binary.DataReader;
import de.haumacher.msgbuf.binary.DataWriter;
import de.haumacher.msgbuf.binary.OctetDataReader;
import de.haumacher.msgbuf.binary.OctetDataWriter;
import de.haumacher.msgbuf.data.DataObject;
import de.haumacher.msgbuf.graph.DefaultScope;
import de.haumacher.msgbuf.graph.Scope;
import de.haumacher.msgbuf.graph.SharedGraphNode;
import de.haumacher.msgbuf.io.StringR;
import de.haumacher.msgbuf.io.StringW;
import de.haumacher.msgbuf.json.JsonReader;
import de.haumacher.msgbuf.json.JsonWriter;
import de.haumacher.msgbuf.xml.XmlSerializable;
import junit.framework.TestCase;

/**
 * Writes and reads fields of all message types of two hierarchies with values of all possible types
 * (issue #47).
 *
 * <p>
 * The same definitions are generated with several combinations of options. Since the generated types
 * have nothing in common, they are accessed through Java reflection.
 * </p>
 */
@SuppressWarnings("javadoc")
public abstract class AbstractTestSubtypes extends TestCase {

	/** The concrete types a field of a type can be assigned to. */
	protected static final Map<String, List<String>> VALUES = new LinkedHashMap<>();

	static {
		VALUES.put("R", Arrays.asList("R", "C1", "D", "C2"));
		VALUES.put("A", Arrays.asList("C1", "D"));
		VALUES.put("C1", Arrays.asList("C1", "D"));
		VALUES.put("B", Arrays.asList("D"));
		VALUES.put("D", Arrays.asList("D"));
		VALUES.put("S", Arrays.asList("K", "L", "N"));
		VALUES.put("K", Arrays.asList("K", "L", "N"));
		VALUES.put("L", Arrays.asList("L"));
		VALUES.put("M", Arrays.asList("N"));
	}

	private final String _package;

	private final boolean _json;

	private final boolean _binary;

	private final boolean _xml;

	protected AbstractTestSubtypes(String pkg, boolean json, boolean binary, boolean xml) {
		_package = pkg;
		_json = json;
		_binary = binary;
		_xml = xml;
	}

	/** The concrete types that a value of a field of the given type can have. */
	protected Map<String, List<String>> values() {
		return VALUES;
	}

	/** The generated type for the message with the given name. */
	protected Class<?> type(String name) throws ClassNotFoundException {
		return Class.forName(_package + "." + name);
	}

	public void testSingle() throws Exception {
		for (Map.Entry<String, List<String>> field : values().entrySet()) {
			for (String type : field.getValue()) {
				Object holder = create("Holder");
				set(holder, field.getKey(), value(type));
				checkRoundTrip(holder);
			}
		}
	}

	/** A field with the XML name of a subtype of its type. */
	public void testFieldNamedLikeSubtype() throws Exception {
		for (String type : values().get("R")) {
			Object holder = create("Holder");
			set(holder, "Renamed", value(type));
			set(holder, "R", value(type));
			checkRoundTrip(holder);
		}
	}

	public void testList() throws Exception {
		for (Map.Entry<String, List<String>> field : values().entrySet()) {
			if (!hasList(field.getKey())) {
				continue;
			}
			Object holder = create("Holder");
			List<Object> list = new ArrayList<>();
			for (int n = 0; n < 2; n++) {
				for (String type : field.getValue()) {
					list.add(value(type));
				}
			}
			set(holder, field.getKey() + "List", list);
			checkRoundTrip(holder);
		}
	}

	protected boolean hasList(String type) {
		return !type.equals("D") && !type.equals("L");
	}

	public void testMap() throws Exception {
		if (!hasMaps()) {
			return;
		}
		for (Map.Entry<String, List<String>> field : values().entrySet()) {
			if (!hasList(field.getKey()) || field.getKey().equals("Lone")) {
				continue;
			}
			Object maps = create("Maps");
			Map<Object, Object> byName = new LinkedHashMap<>();
			Map<Object, Object> byIndex = new LinkedHashMap<>();
			for (String type : field.getValue()) {
				byName.put("key " + type, value(type));
				byIndex.put(byIndex.size() + 1, value(type));
			}
			set(maps, field.getKey() + "Map", byName);
			set(maps, field.getKey() + "Index", byIndex);
			checkRoundTrip(maps, _json, _binary, false);
		}
	}

	protected boolean hasMaps() {
		return true;
	}

	/** Values of subtypes in fields of values of subtypes. */
	public void testRecursive() throws Exception {
		Object c2 = value("C2");
		set(c2, "Children", Arrays.asList(value("R"), value("C2"), value("D")));
		Object d = value("D");
		set(d, "Inner", c2);
		Object holder = create("Holder");
		set(holder, "C1", d);
		set(holder, "R", value("C1"));
		set(holder, "B", value("D"));
		checkRoundTrip(holder);
	}

	/** All fields are assigned, a value without any contents is not lost. */
	public void testEmptyValues() throws Exception {
		Object holder = create("Holder");
		for (Map.Entry<String, List<String>> field : values().entrySet()) {
			List<String> types = field.getValue();
			set(holder, field.getKey(), create(types.get(types.size() - 1)));
			if (hasList(field.getKey())) {
				List<Object> list = new ArrayList<>();
				for (String type : types) {
					list.add(create(type));
				}
				set(holder, field.getKey() + "List", list);
			}
		}
		checkRoundTrip(holder);
	}

	/** The JSON of a whole message has the type only below an abstract root. */
	public void testWholeMessage() throws Exception {
		for (String type : new LinkedHashMap<>(types()).keySet()) {
			Object value = value(type);
			boolean abstractRoot = !type("R").isInstance(value);
			if (_binary) {
				assertEquals(describe(value), describe(readBinary(type, writeBinary(value))));
			}
			if (_xml) {
				assertEquals(describe(value), describe(readXml(type, writeXml(value))));
			}
			if (_json && value instanceof DataObject) {
				StringW out = new StringW();
				((DataObject) value).writeContent(new JsonWriter(out));
				String json = out.toString();
				assertEquals(describe(value), describe(readJson(type, json)));
				assertEquals(abstractRoot ? "[\"" + type + "\"," + json + "]" : json, value.toString());
			}
		}
	}

	private Map<String, String> types() {
		Map<String, String> result = new TreeMap<>();
		for (String field : Arrays.asList("R", "S")) {
			for (String type : values().get(field)) {
				result.put(type, field);
			}
		}
		return result;
	}

	protected final void checkRoundTrip(Object message) throws Exception {
		checkRoundTrip(message, _json, _binary, _xml);
	}

	private void checkRoundTrip(Object message, boolean json, boolean binary, boolean xml) throws Exception {
		String type = message.getClass().getSimpleName().replace("_Impl", "");
		String expected = describe(message);
		if (json) {
			String data = writeJson(message);
			Object copy = readJson(type, data);
			assertEquals(data, expected, describe(copy));
			if (!(copy instanceof SharedGraphNode)) {
				// The nodes of a shared graph keep the IDs of their scope.
				assertEquals(data, writeJson(copy));
			}
		}
		if (binary) {
			byte[] data = writeBinary(message);
			Object copy = readBinary(type, data);
			assertEquals(expected, describe(copy));
			assertEquals(hex(data), hex(writeBinary(copy)));
		}
		if (xml) {
			String data = writeXml(message);
			Object copy = readXml(type, data);
			assertEquals(data, expected, describe(copy));
			assertEquals(data, writeXml(copy));
		}
	}

	/** Creates a message with values in all primitive fields. */
	protected final Object value(String type) throws Exception {
		Object result = create(type);
		int n = 0;
		for (Method method : methods(result)) {
			if (method.getName().startsWith("set") && method.getParameterCount() == 1) {
				Class<?> param = method.getParameterTypes()[0];
				if (param == String.class) {
					method.invoke(result, method.getName().substring(3) + " value " + n++);
				} else if (param == int.class) {
					method.invoke(result, 40 + n++);
				}
			}
		}
		return result;
	}

	protected final Object create(String type) throws Exception {
		return type(type).getMethod("create").invoke(null);
	}

	protected final void set(Object message, String property, Object value) throws Exception {
		for (Method method : message.getClass().getMethods()) {
			if (method.getName().equals("set" + property) && method.getParameterCount() == 1) {
				method.invoke(message, value);
				return;
			}
		}
		fail("No property: " + property);
	}

	protected static Object get(Object message, String property) throws Exception {
		return message.getClass().getMethod("get" + property).invoke(message);
	}

	/** All public methods in a defined order, without the bridge methods of overridden setters. */
	private static List<Method> methods(Object message) {
		Map<String, Method> result = new TreeMap<>();
		for (Method method : message.getClass().getMethods()) {
			if (!method.isBridge() && !Modifier.isStatic(method.getModifiers())) {
				result.put(method.getName() + Arrays.toString(method.getParameterTypes()), method);
			}
		}
		return new ArrayList<>(result.values());
	}

	/** Type and properties of the given value. */
	protected static String describe(Object value) throws Exception {
		if (value instanceof List) {
			List<String> result = new ArrayList<>();
			for (Object element : (List<?>) value) {
				result.add(describe(element));
			}
			return result.toString();
		}
		if (value instanceof Map) {
			Map<Object, String> result = new LinkedHashMap<>();
			for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
				result.put(entry.getKey(), describe(entry.getValue()));
			}
			return result.toString();
		}
		if (value == null || value instanceof String || value instanceof Number) {
			return String.valueOf(value);
		}
		List<String> properties = new ArrayList<>();
		for (Method method : methods(value)) {
			String name = method.getName();
			if (name.startsWith("get") && method.getParameterCount() == 0 && !name.equals("getClass")
				&& !name.equals("getXmlTagName")) {
				properties.add(name.substring(3) + "=" + describe(method.invoke(value)));
			}
		}
		return value.getClass().getSimpleName().replace("_Impl", "") + properties;
	}

	protected static String writeJson(Object message) throws Exception {
		StringW out = new StringW();
		if (message instanceof SharedGraphNode) {
			((SharedGraphNode) message).writeTo(DefaultScope.newServerInstance(), new JsonWriter(out));
		} else {
			((DataObject) message).writeTo(new JsonWriter(out));
		}
		return out.toString();
	}

	protected final Object readJson(String type, String json) throws Exception {
		JsonReader in = new JsonReader(new StringR(json));
		if (SharedGraphNode.class.isAssignableFrom(type(type))) {
			return read(type, new Class<?>[] { Scope.class, JsonReader.class }, DefaultScope.newClientInstance(), in);
		}
		return read(type, new Class<?>[] { JsonReader.class }, in);
	}

	protected static byte[] writeBinary(Object message) throws Exception {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		DataWriter out = new OctetDataWriter(buffer);
		((BinaryDataObject) message).writeTo(out);
		return buffer.toByteArray();
	}

	protected final Object readBinary(String type, byte[] data) throws Exception {
		return read(type, new Class<?>[] { DataReader.class }, new OctetDataReader(new ByteArrayInputStream(data)));
	}

	protected static String writeXml(Object message) throws Exception {
		StringWriter buffer = new StringWriter();
		XMLStreamWriter out = XMLOutputFactory.newDefaultFactory().createXMLStreamWriter(buffer);
		((XmlSerializable) message).writeTo(out);
		out.flush();
		return buffer.toString();
	}

	protected final Object readXml(String type, String xml) throws Exception {
		return read(type, new Class<?>[] { XMLStreamReader.class },
			XMLInputFactory.newDefaultFactory().createXMLStreamReader(new StringReader(xml)));
	}

	private Object read(String type, Class<?>[] signature, Object... args) throws Exception {
		try {
			return type(type).getMethod("read" + type, signature).invoke(null, args);
		} catch (InvocationTargetException ex) {
			if (ex.getCause() instanceof Exception) {
				throw (Exception) ex.getCause();
			}
			throw ex;
		}
	}

	protected static String hex(byte[] data) {
		StringBuilder result = new StringBuilder();
		for (byte b : data) {
			result.append(String.format("%02x", Byte.valueOf(b)));
		}
		return result.toString();
	}

	protected static byte[] bytes(String hex) {
		byte[] result = new byte[hex.length() / 2];
		for (int n = 0; n < result.length; n++) {
			result[n] = (byte) Integer.parseInt(hex.substring(2 * n, 2 * n + 2), 16);
		}
		return result;
	}

}
