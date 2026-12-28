/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.dart;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import de.haumacher.msgbuf.generator.Generator;
import de.haumacher.msgbuf.generator.GeneratorPlugin;
import junit.framework.TestCase;

/**
 * Compares the generated Dart library with the expected output.
 *
 * <p>
 * The expected file is updated with <code>-Dmsgbuf.dart.update=true</code>. This passes by
 * construction, the difference must be reviewed.
 * </p>
 */
@SuppressWarnings("javadoc")
public class TestDartGenerator extends TestCase {

	private static final File RESOURCES = new File("src/test/resources/dart");

	/** Fields with values of subtypes (issue #47). */
	public void testSubtypes() throws Exception {
		File out = Files.createTempDirectory(new File("target").toPath(), "dart").toFile();
		Generator generator = new Generator();
		generator.setOut(out);
		generator.load(new File(RESOURCES, "proto/subtypes.proto"));
		generator.generate(GeneratorPlugin.none());

		String actual = read(new File(out, "subtypes.dart"));
		File expected = new File(RESOURCES, "expected/subtypes.dart");
		if (Boolean.getBoolean("msgbuf.dart.update")) {
			Files.write(expected.toPath(), actual.getBytes(StandardCharsets.UTF_8));
		}
		assertEquals(read(expected), actual);
	}

	private static String read(File file) throws Exception {
		return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8).replace("\r\n", "\n");
	}

}
