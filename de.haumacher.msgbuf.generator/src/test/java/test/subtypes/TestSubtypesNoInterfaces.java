/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

/**
 * Fields with values of subtypes with <code>option NoInterfaces</code> (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesNoInterfaces extends AbstractTestSubtypes {

	public TestSubtypesNoInterfaces() {
		super("test.subtypes.nointerfaces.data", true, true, true);
	}

}
