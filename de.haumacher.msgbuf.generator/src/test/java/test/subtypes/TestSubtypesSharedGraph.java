/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

import de.haumacher.msgbuf.graph.DefaultScope;
import de.haumacher.msgbuf.io.StringR;
import de.haumacher.msgbuf.io.StringW;
import de.haumacher.msgbuf.json.JsonReader;
import de.haumacher.msgbuf.json.JsonWriter;
import test.subtypes.sharedgraph.data.C1;
import test.subtypes.sharedgraph.data.Holder;
import test.subtypes.sharedgraph.data.N;

/**
 * Fields with values of subtypes with <code>option SharedGraph</code> (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypesSharedGraph extends AbstractTestSubtypes {

	public TestSubtypesSharedGraph() {
		super("test.subtypes.sharedgraph.data", true, false, false);
	}

	/** An incremental update with values of subtypes in fields of a concrete type. */
	public void testUpdate() throws Exception {
		DefaultScope server = DefaultScope.newServerInstance();
		DefaultScope client = DefaultScope.newClientInstance();

		Holder holder = Holder.create();
		StringW out = new StringW();
		holder.writeTo(server, new JsonWriter(out));
		Holder copy = Holder.readHolder(client, reader(out));

		C1 c1 = C1.create();
		c1.setC(1).setA("a");
		holder.setR(c1);
		holder.addKList(N.create().setN(2));
		holder.addRList(c1);

		StringW patch = new StringW();
		server.createPatch(new JsonWriter(patch));
		client.applyChanges(reader(patch));
		assertEquals(describe(holder), describe(copy));
		assertSame(copy.getR(), copy.getRList().get(0));
	}

	public void testUnknownType() throws Exception {
		DefaultScope scope = DefaultScope.newClientInstance();
		Holder holder = Holder.readHolder(scope, reader("[\"Holder\",1,{\"r\":[\"Other\",3,{\"x\":1}],\"k\":[\"K\",5,{}]}]"));
		assertNull(holder.getR());
		assertNotNull(holder.getK());
	}

	private static JsonReader reader(Object json) {
		return new JsonReader(new StringR(json.toString()));
	}

}
