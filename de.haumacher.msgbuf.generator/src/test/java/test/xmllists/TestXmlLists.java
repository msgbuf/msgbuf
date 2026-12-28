/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.xmllists;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import de.haumacher.msgbuf.xml.XmlSerializable;
import junit.framework.TestCase;
import test.xmllists.data.Base;
import test.xmllists.data.Derived;
import test.xmllists.data.Mode;

/**
 * Test case for lists of strings, JSON values and enum constants in XML format (issue #49).
 */
@SuppressWarnings("javadoc")
public class TestXmlLists extends TestCase {

	/** Lists that always survived keep their attribute form. */
	public void testAttributeForm() throws Exception {
		assertEquals("names=\"\"", checkNames());
		assertEquals("names=\"a\"", checkNames("a"));
		assertEquals("names=\"a, b c\"", checkNames("a", "b c"));
		assertEquals("names=\"a, , b\"", checkNames("a", "", "b"));
		assertEquals("names=\" a\"", checkNames(" a"));
		assertEquals("names=\"C:\\x, \\\"", checkNames("C:\\x", "\\"));
	}

	public void testElementForm() throws Exception {
		assertEquals("<names><value>Doe, John</value><value>x</value></names>", checkNames("Doe, John", "x"));
		assertEquals("<names><value></value></names>", checkNames(""));
		assertEquals("<names><value></value><value></value></names>", checkNames("", ""));
		assertEquals("<names><value>a</value><value></value></names>", checkNames("a", ""));
		assertEquals("<names><value> a </value><value>b </value></names>", checkNames(" a ", "b "));
		assertEquals("<names><value>a\nb</value></names>", checkNames("a\nb"));
		assertEquals("<names><value>\ta</value><value>\n</value></names>", checkNames("\ta", "\n"));
		assertEquals("<names><value>,</value></names>", checkNames(","));
		assertEquals("<names><value>&lt;value&gt;,&amp;</value></names>", checkNames("<value>,&"));
	}

	public void testJsonValues() throws Exception {
		Base base = Base.create().setValues(Arrays.asList(
			Arrays.asList(1L, 2L), Collections.singletonMap("k", "a, b"), "x, y", 3L, null, true));
		assertEquals(base.toString(), read(toXml(base)).toString());

		Base simple = Base.create().setValues(Arrays.asList(1L, "x", null));
		assertTrue(toXml(simple), toXml(simple).contains("values=\"1, &quot;x&quot;, null\""));
		assertEquals(simple.toString(), read(toXml(simple)).toString());
	}

	public void testEnum() throws Exception {
		Base switched = Base.create().setModes(Arrays.asList(Mode.SWITCHED, Mode.PLAIN));
		assertTrue(toXml(switched), toXml(switched).contains("<modes><value>on, off</value><value>PLAIN</value></modes>"));
		assertEquals(switched.getModes(), read(toXml(switched)).getModes());

		Base plain = Base.create().setModes(Arrays.asList(Mode.PLAIN, Mode.PLAIN));
		assertTrue(toXml(plain), toXml(plain).contains("modes=\"PLAIN, PLAIN\""));
		assertEquals(plain.getModes(), read(toXml(plain)).getModes());
	}

	public void testXmlNameAndNullable() throws Exception {
		Base unset = read(toXml(Base.create()));
		assertEquals(Collections.emptyList(), unset.getOptional());

		Base base = Base.create().setOptional(Arrays.asList("")).setRenamed(Arrays.asList("a,b"));
		String xml = toXml(base);
		assertFalse(xml, xml.contains("optional="));
		assertTrue(xml, xml.contains("<other><value>a,b</value></other>"));
		assertEquals(base.toString(), read(xml).toString());
	}

	public void testInherited() throws Exception {
		Derived child = Derived.create().setId("c").setTags(Arrays.asList("t,1"));
		child.setNames(Arrays.asList("n,1", "n2"));
		Derived derived = Derived.create().setId("d").setTags(Arrays.asList("t", "")).addChildren(child);
		derived.setNames(Arrays.asList("x", "y"));

		Derived result = Derived.readDerived(reader(toXml(derived)));
		assertEquals(derived.toString(), result.toString());
	}

	/** A single string with a line break in a sub-message, inherited by another one (issue #56). */
	public void testInheritedLineBreak() throws Exception {
		Derived derived = Derived.create().setId("d\ne").addChildren(Derived.create().setId("\tc"));
		derived.setLabel("x\n");
		String xml = toXml(derived);
		assertTrue(xml, xml.contains("<caption>x\n</caption>"));
		assertEquals(derived.toString(), Derived.readDerived(reader(xml)).toString());
	}

	public void testNoInterfaces() throws Exception {
		test.xmllists.nointerfaces.data.Derived derived = test.xmllists.nointerfaces.data.Derived.create().setTags(Arrays.asList("t,1"));
		derived.setNames(Arrays.asList("Doe, John", ""));
		assertEquals(derived.toString(),
			test.xmllists.nointerfaces.data.Derived.readDerived(reader(toXml(derived))).toString());
	}

	/** A <code>null</code> entry is written as text, as before. */
	public void testNullEntry() throws Exception {
		Base base = Base.create().setNames(Arrays.asList("a", null));
		assertEquals(Arrays.asList("a", "null"), read(toXml(base)).getNames());
		base.setNames(Arrays.asList("a,b", null));
		assertEquals(Arrays.asList("a,b", "null"), read(toXml(base)).getNames());
	}

	/** All forms of a list are understood. */
	public void testRead() throws Exception {
		assertEquals(Arrays.asList("a", "b"), read("<base names='a, b'/>").getNames());
		assertEquals(Arrays.asList("a", "b"), read("<base names='a ,b'/>").getNames());
		assertEquals(Arrays.asList("a", "b"), read("<base><names>a, b</names></base>").getNames());
		assertEquals(Arrays.asList("a", "b"), read("<base><names>a<!-- c -->, <![CDATA[b]]></names></base>").getNames());
		assertEquals(Collections.emptyList(), read("<base><names/></base>").getNames());
		assertEquals(Arrays.asList("a, b", "", " c "),
			read("<base>\n <names>\n  <value>a, b</value>\n  <!-- c -->\n  <value/>\n  <value> <![CDATA[c]]> </value>\n </names>\n <numbers>1,2</numbers></base>").getNames());
		assertEquals(Arrays.asList(1, 2), read("<base><names><value>x</value></names><numbers>1,2</numbers></base>").getNumbers());
	}

	/** Writes and reads the given names and returns their XML form. */
	private static String checkNames(String... names) throws Exception {
		List<String> list = Arrays.asList(names);
		String xml = toXml(Base.create().setNames(list));
		assertEquals(xml, list, read(xml).getNames());

		int element = xml.indexOf("<names>");
		if (element >= 0) {
			assertFalse(xml, xml.contains("names="));
			String end = "</names>";
			return xml.substring(element, xml.indexOf(end) + end.length());
		}
		int attribute = xml.indexOf("names=\"");
		return xml.substring(attribute, xml.indexOf('"', attribute + "names=\"".length()) + 1);
	}

	private static Base read(String xml) throws XMLStreamException {
		return Base.readBase(reader(xml));
	}

	private static String toXml(XmlSerializable value) throws XMLStreamException {
		StringWriter buffer = new StringWriter();
		value.writeTo(XMLOutputFactory.newDefaultFactory().createXMLStreamWriter(buffer));
		return buffer.toString();
	}

	private static XMLStreamReader reader(String xml) throws XMLStreamException {
		return XMLInputFactory.newFactory().createXMLStreamReader(new StringReader(xml));
	}

}
