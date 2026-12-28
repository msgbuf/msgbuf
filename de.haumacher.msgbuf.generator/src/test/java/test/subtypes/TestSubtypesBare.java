/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes in plain classes without any additional features (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesBare extends AbstractTestSubtypes {

	public TestSubtypesBare() {
		super("test.subtypes.bare.data", true, true, true);
	}

}
