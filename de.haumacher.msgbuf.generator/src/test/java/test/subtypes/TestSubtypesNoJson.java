/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes without JSON format (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoJson extends AbstractTestSubtypes {

	public TestSubtypesNoJson() {
		super("test.subtypes.nojson.data", false, true, true);
	}

}
