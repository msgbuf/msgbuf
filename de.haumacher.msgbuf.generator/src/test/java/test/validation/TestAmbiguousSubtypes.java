/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.validation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.haumacher.msgbuf.generator.Generator;
import de.haumacher.msgbuf.generator.GeneratorException;
import de.haumacher.msgbuf.generator.GeneratorPlugin;
import de.haumacher.msgbuf.generator.parser.ParseException;
import de.haumacher.msgbuf.generator.plugins.XmlStreamingPlugin;
import junit.framework.TestCase;

/**
 * Test case for rejecting fields of a concrete type, if a value of a subtype cannot be distinguished
 * from a property of the type in XML format (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestAmbiguousSubtypes extends TestCase {

	private static final File FIXTURES = new File("src/test/resources/reject/subtypes");

	public void testSingleField() throws IOException, ParseException {
		String file = "reject/subtypes/ambiguous/ambiguous.proto";
		assertEquals(Arrays.asList(
			file + ": Field 'reject.subtypes.ambiguous.Single.first' of type 'reject.subtypes.ambiguous.Value' cannot be read in"
				+ " XML format: Element 'special-value' is the field 'text' of 'reject.subtypes.ambiguous.Value', and a value of"
				+ " its subtype 'reject.subtypes.ambiguous.SpecialValue' of '" + file + "'. Give the field or the subtype a"
				+ " distinct name with @XmlName, or add 'option NoXml;'."),
			reject("ambiguous.proto", new XmlStreamingPlugin()));
	}

	/** The formats JSON and binary are not ambiguous. */
	public void testWithoutXml() throws IOException, ParseException {
		assertEquals(Collections.emptyList(), reject("ambiguous.proto", GeneratorPlugin.none()));
	}

	public void testList() throws IOException, ParseException {
		assertEquals(Collections.emptyList(), reject("list.proto", new XmlStreamingPlugin()));
	}

	private List<String> reject(String proto, GeneratorPlugin plugin) throws IOException, ParseException {
		File out = Files.createTempDirectory(new File("target").toPath(), "subtypes").toFile();
		out.deleteOnExit();
		Generator generator = new Generator();
		generator.setOut(out);
		generator.load(new File(FIXTURES, proto));
		try {
			generator.generate(plugin);
		} catch (GeneratorException ex) {
			return ex.getErrors();
		}
		return Collections.emptyList();
	}

}
