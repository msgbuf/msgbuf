/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import test.subtypes.openworld.ext.ExtHolder;

/**
 * Fields with values of subtypes that are defined in another file (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesOpenWorld extends AbstractTestSubtypes {

	public TestSubtypesOpenWorld() {
		super("test.subtypes.openworld.base", true, false, true);
	}

	private static final Map<String, List<String>> OPEN = new LinkedHashMap<>();

	static {
		OPEN.put("R", Arrays.asList("R", "C1", "D", "C2", "ExtR", "ExtA", "ExtD"));
		OPEN.put("A", Arrays.asList("C1", "D", "ExtA"));
		OPEN.put("C1", Arrays.asList("C1", "D"));
		OPEN.put("B", Arrays.asList("D"));
		OPEN.put("D", Arrays.asList("D"));
		OPEN.put("S", Arrays.asList("K", "L", "N", "ExtK"));
		OPEN.put("K", Arrays.asList("K", "L", "N", "ExtK"));
		OPEN.put("L", Arrays.asList("L"));
		OPEN.put("M", Arrays.asList("N"));
		OPEN.put("Lone", Arrays.asList("Lone", "ExtLone"));
	}

	@Override
	protected Map<String, List<String>> values() {
		return OPEN;
	}

	@Override
	protected Class<?> type(String name) throws ClassNotFoundException {
		return name.startsWith("Ext") ? Class.forName("test.subtypes.openworld.ext." + name) : super.type(name);
	}

	/** Fields of the extending file, which has no option OpenWorld itself. */
	public void testExtensionHolder() throws Exception {
		for (String type : Arrays.asList("R", "C1", "ExtR", "ExtD")) {
			ExtHolder holder = ExtHolder.create();
			set(holder, "R", value(type));
			checkRoundTrip(holder);
		}
		ExtHolder holder = ExtHolder.create();
		set(holder, "ExtR", value("ExtD"));
		set(holder, "ExtB", value("ExtD"));
		set(holder, "Lone", value("ExtLone"));
		set(holder, "ExtRList", Arrays.asList(value("ExtR"), value("ExtD")));
		checkRoundTrip(holder);
	}

	/** The registry contains types that are not assignable to the type of the field. */
	public void testOtherSubtree() throws Exception {
		assertEquals("Holder", type("Holder").getSimpleName());
		assertNull(get(readJson("Holder", "{\"c1\":[\"ExtR\",{\"x\":1}]}"), "C1"));
		assertNull(get(readJson("Holder", "{\"r\":[\"Other\",{\"x\":1}]}"), "R"));
		assertNull(get(readXml("Holder", "<holder><first><ext-r x=\"1\"/></first></holder>"), "C1"));
		assertNull(get(readXml("Holder", "<holder><r><other x=\"1\"/></r></holder>"), "R"));
	}

}
