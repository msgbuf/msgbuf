/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes without XML format (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoXml extends AbstractTestSubtypes {

	public TestSubtypesNoXml() {
		super("test.subtypes.noxml.data", true, true, false);
	}

}
