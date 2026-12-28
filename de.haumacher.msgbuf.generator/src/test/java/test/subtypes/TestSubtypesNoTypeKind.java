/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes without type kinds and visitors (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoTypeKind extends AbstractTestSubtypes {

	public TestSubtypesNoTypeKind() {
		super("test.subtypes.notypekind.data", true, true, true);
	}

}
