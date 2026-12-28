/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes without reflection and listeners (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoReflection extends AbstractTestSubtypes {

	public TestSubtypesNoReflection() {
		super("test.subtypes.noreflection.data", true, true, true);
	}

}
