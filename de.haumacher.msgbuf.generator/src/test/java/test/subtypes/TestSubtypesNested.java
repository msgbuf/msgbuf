/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

import java.io.ByteArrayInputStream;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

import javax.xml.stream.XMLInputFactory;

import de.haumacher.msgbuf.binary.OctetDataReader;
import de.haumacher.msgbuf.io.StringR;
import de.haumacher.msgbuf.json.JsonReader;
import test.nested.recursive.Node;

/**
 * Fields with values of subtypes that are nested definitions (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNested extends AbstractTestSubtypes {

	public TestSubtypesNested() {
		super("test.subtypes.nested.data", true, true, true);
	}

	private static final Map<String, String> NESTED = new HashMap<>();

	static {
		NESTED.put("R", "Outer$R");
		NESTED.put("A", "Outer$R$A");
		NESTED.put("C1", "Outer$R$A$C1");
		NESTED.put("C2", "Outer$R$C2");
		NESTED.put("B", "Outer$B");
		NESTED.put("D", "Outer$B$D");
		NESTED.put("S", "Outer$S");
		NESTED.put("K", "Outer$S$K");
		NESTED.put("L", "Outer$S$K$L");
		NESTED.put("M", "Outer$S$K$M");
		NESTED.put("N", "Outer$S$K$M$N");
	}

	@Override
	protected Class<?> type(String name) throws ClassNotFoundException {
		return super.type(NESTED.getOrDefault(name, name));
	}

	@Override
	protected boolean hasMaps() {
		return false;
	}

	/** A concrete message with a nested specialization of itself and a list of its own type. */
	public void testNode() throws Exception {
		Node.Special special = Node.Special.create().setWeight(4);
		special.setName("special");
		Node node = Node.create().setName("root").addChildren(special).addChildren(Node.create().setName("leaf"));

		assertEquals("{\"name\":\"root\",\"children\":[[\"Special\",{\"name\":\"special\",\"children\":[],\"weight\":4}],"
			+ "{\"name\":\"leaf\",\"children\":[]}]}", node.toString());
		assertEquals(describe(node), describe(Node.readNode(new JsonReader(new StringR(node.toString())))));
		assertEquals(describe(node),
			describe(Node.readNode(new OctetDataReader(new ByteArrayInputStream(writeBinary(node))))));
		assertEquals(describe(node),
			describe(Node.readNode(XMLInputFactory.newDefaultFactory().createXMLStreamReader(new StringReader(writeXml(node))))));
	}

}
