/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes without binary format (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoBinary extends AbstractTestSubtypes {

	public TestSubtypesNoBinary() {
		super("test.subtypes.nobinary.data", true, false, true);
	}

}
