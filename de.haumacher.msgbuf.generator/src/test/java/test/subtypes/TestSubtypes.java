/*
 * Copyright (c) 2026 Bernhard Haumacher et al. All Rights Reserved.
 */
package test.subtypes;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;

import de.haumacher.msgbuf.binary.DataWriter;
import de.haumacher.msgbuf.binary.OctetDataWriter;
import test.subtypes.data.C1;
import test.subtypes.data.C2;
import test.subtypes.data.Holder;
import test.subtypes.data.K;
import test.subtypes.data.L;
import test.subtypes.data.Maps;
import test.subtypes.data.N;
import test.subtypes.data.R;

/**
 * Fields with values of subtypes in the formats JSON, binary and XML (issue #47).
 */
@SuppressWarnings("javadoc")
public class TestSubtypes extends AbstractTestSubtypes {

	public TestSubtypes() {
		super("test.subtypes.data", true, true, true);
	}

	/** Documents written by version 1.3.1 with values of exactly the declared type. */
	private static final String EXACT_JSON =
		"{\"r\":{\"a\":\"r\"},\"c1\":{\"a\":\"a\",\"b\":\"b\",\"c\":3},\"s\":[\"L\",{\"s\":\"s\",\"k\":\"k\","
		+ "\"l\":\"l\"}],\"k\":{\"s\":\"s\",\"k\":\"k\"},\"l\":{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"},\"m\":[\"N"
		+ "\",{\"s\":\"s\",\"n\":5}],\"renamed\":{\"a\":\"r\"},\"rList\":[{\"a\":\"r\"},{\"a\":\"r\"}],\"aList\""
		+ ":[],\"c1List\":[{\"a\":\"a\",\"b\":\"b\",\"c\":3}],\"bList\":[],\"sList\":[[\"K\",{\"s\":\"s\",\"k\""
		+ ":\"k\"}],[\"L\",{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"}],[\"N\",{\"s\":\"s\",\"n\":5}]],\"kList\":[{\""
		+ "s\":\"s\",\"k\":\"k\"}],\"mList\":[[\"N\",{\"s\":\"s\",\"n\":5}]]}";

	private static final String EXACT_BINARY =
		"0c0e0972051c0e09611609621803053400070e097316096b1e096c053c00010e097316096b054400070e097316096b1e096c"
		+ "054c00020e0973180505540e0972055e150e0972050e09720566056e0d0e096116096218030576057e1d00010e097316096b"
		+ "0500070e097316096b1e096c0500020e097318050586010d00010e097316096b058e010d00020e097318050505";

	private static final String EXACT_XML =
		"<holder><r a=\"r\"></r><first a=\"a\" b=\"b\" c=\"3\"></first><s><l s=\"s\" k=\"k\" l=\"l\"></l></s>"
		+ "<k s=\"s\" k=\"k\"></k><l s=\"s\" k=\"k\" l=\"l\"></l><m><n s=\"s\" n=\"5\"></n></m><c-1 a=\"r\"></c"
		+ "-1><r-list><r a=\"r\"></r><r a=\"r\"></r></r-list><a-list></a-list><c-1-list><c-1 a=\"a\" b=\"b\" c="
		+ "\"3\"></c-1></c-1-list><b-list></b-list><s-list><k s=\"s\" k=\"k\"></k><l s=\"s\" k=\"k\" l=\"l\"></"
		+ "l><n s=\"s\" n=\"5\"></n></s-list><k-list><k s=\"s\" k=\"k\"></k></k-list><m-list><n s=\"s\" n=\"5\""
		+ "></n></m-list></holder>";

	private static final String MAPS_JSON =
		"{\"rMap\":{\"x\":{\"a\":\"r\"}},\"aMap\":{},\"c1Map\":{\"x\":{\"a\":\"a\",\"b\":\"b\",\"c\":3}},\"bM"
		+ "ap\":{},\"sMap\":{\"x\":[\"L\",{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"}]},\"kMap\":{\"x\":{\"s\":\"s\","
		+ "\"k\":\"k\"}},\"mMap\":{},\"rIndex\":[{\"key\":1,\"value\":{\"a\":\"r\"}}],\"aIndex\":[],\"c1Index\""
		+ ":[],\"bIndex\":[],\"sIndex\":[{\"key\":2,\"value\":[\"L\",{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"}]}],\""
		+ "kIndex\":[{\"key\":3,\"value\":{\"s\":\"s\",\"k\":\"k\"}}],\"mIndex\":[]}";

	private static final String MAPS_BINARY =
		"0e0d0e0978140e0972050516051e0d0e0978140e09611609621803050526052e0d0e09781400070e097316096b1e096c0505"
		+ "360d0e09781400010e097316096b05053e05460d0801140e097205054e0556055e05660d08021400070e097316096b1e096c"
		+ "05056e0d08031400010e097316096b0505760505";

	/** Documents written by version 1.3.1 with values of subtypes, whose type is lost in fields of a concrete type. */
	private static final String LOSSY_JSON =
		"{\"r\":{\"a\":\"a\",\"b\":\"b\",\"c\":3},\"c1\":{\"a\":\"a\",\"b\":\"b\",\"c\":3},\"k\":{\"s\":\"s\""
		+ ",\"k\":\"k\",\"l\":\"l\"},\"rList\":[{\"a\":\"c2\",\"children\":[{\"a\":\"r\"}]}],\"aList\":[],\"c1L"
		+ "ist\":[],\"bList\":[],\"sList\":[],\"kList\":[{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"}],\"mList\":[]}";

	private static final String LOSSY_BINARY =
		"0c0e09611609621803051c0e09611609621803053c00070e097316096b1e096c055e0d0e116332160d0e0972050566056e05"
		+ "76057e0586010d00070e097316096b1e096c058e010505";

	private static final String LOSSY_XML =
		"<holder><r a=\"a\" b=\"b\" c=\"3\"></r><first a=\"a\" b=\"b\" c=\"3\"></first><k s=\"s\" k=\"k\" l=\""
		+ "l\"></k><r-list><c-2 a=\"c2\"><children><r a=\"r\"></r></children></c-2></r-list><a-list></a-list><c"
		+ "-1-list></c-1-list><b-list></b-list><s-list></s-list><k-list><l s=\"s\" k=\"k\" l=\"l\"></l></k-list"
		+ "><m-list></m-list></holder>";

	private static R r() {
		return R.create().setA("r");
	}

	private static C1 c1() {
		C1 result = C1.create();
		result.setC(3).setB("b").setA("a");
		return result;
	}

	private static K k() {
		K result = K.create().setK("k");
		result.setS("s");
		return result;
	}

	private static L l() {
		L result = L.create().setL("l");
		result.setK("k").setS("s");
		return result;
	}

	private static N n() {
		N result = N.create().setN(5);
		result.setS("s");
		return result;
	}

	private static Holder exact() {
		return Holder.create()
			.setR(r()).setC1(c1()).setS(l()).setK(k()).setL(l()).setM(n()).setRenamed(r())
			.addRList(r()).addRList(r()).addC1List(c1()).addSList(k()).addSList(l()).addSList(n()).addKList(k())
			.addMList(n());
	}

	private static Maps maps() {
		Maps result = Maps.create();
		result.putRMap("x", r());
		result.putC1Map("x", c1());
		result.putSMap("x", l());
		result.putKMap("x", k());
		result.putRIndex(1, r());
		result.putSIndex(2, l());
		result.putKIndex(3, k());
		return result;
	}

	/** Values of exactly the declared type are written as by version 1.3.1. */
	public void testExactTypeUnchanged() throws Exception {
		assertEquals(EXACT_JSON, exact().toString());
		assertEquals(EXACT_BINARY, hex(writeBinary(exact())));
		assertEquals(EXACT_XML, writeXml(exact()));
		assertEquals(MAPS_JSON, maps().toString());
		assertEquals(MAPS_BINARY, hex(writeBinary(maps())));
	}

	public void testReadOldDocuments() throws Exception {
		assertEquals(describe(exact()), describe(readJson("Holder", EXACT_JSON)));
		assertEquals(describe(exact()), describe(readBinary("Holder", bytes(EXACT_BINARY))));
		assertEquals(describe(exact()), describe(readXml("Holder", EXACT_XML)));
		assertEquals(describe(maps()), describe(readJson("Maps", MAPS_JSON)));
		assertEquals(describe(maps()), describe(readBinary("Maps", bytes(MAPS_BINARY))));
	}

	/** Old documents without the type of a value are read as value of the declared type, as before. */
	public void testReadOldDocumentsWithoutType() throws Exception {
		C1 c1 = c1();
		Holder expected = Holder.create().setR(R.create().setA("a")).setC1(c1).setK(k())
			.addRList(R.create().setA("c2")).addKList(k());
		assertEquals(describe(expected), describe(readJson("Holder", LOSSY_JSON)));

		// Below an abstract root, the type was always written in binary format, but not read.
		expected.setK(l()).setKList(Arrays.asList(l()));
		assertEquals(describe(expected), describe(readBinary("Holder", bytes(LOSSY_BINARY))));

		// The names of list elements are the types of the values.
		C2 c2 = C2.create();
		c2.addChildren(r()).setA("c2");
		expected.setK(k()).setRList(Arrays.asList(c2));
		assertEquals(describe(expected), describe(readXml("Holder", LOSSY_XML)));
	}

	public void testSubtypeFormat() throws Exception {
		Holder holder = Holder.create().setR(c1()).setA(c1()).setK(l()).addRList(c1()).addKList(n());
		assertEquals("{\"r\":[\"C1\",{\"a\":\"a\",\"b\":\"b\",\"c\":3}],\"a\":[\"C1\",{\"a\":\"a\",\"b\":\"b\",\"c\":3}],"
			+ "\"k\":[\"L\",{\"s\":\"s\",\"k\":\"k\",\"l\":\"l\"}],\"rList\":[[\"C1\",{\"a\":\"a\",\"b\":\"b\",\"c\":3}]],"
			+ "\"aList\":[],\"c1List\":[],\"bList\":[],\"sList\":[],\"kList\":[[\"N\",{\"s\":\"s\",\"n\":5}]],\"mList\":[]}",
			holder.toString());
		assertEquals("<holder><r><c-1 a=\"a\" b=\"b\" c=\"3\"></c-1></r><a><c-1 a=\"a\" b=\"b\" c=\"3\"></c-1></a>"
			+ "<k><l s=\"s\" k=\"k\" l=\"l\"></l></k><r-list><c-1 a=\"a\" b=\"b\" c=\"3\"></c-1></r-list><a-list></a-list>"
			+ "<c-1-list></c-1-list><b-list></b-list><s-list></s-list><k-list><n s=\"s\" n=\"5\"></n></k-list><m-list></m-list>"
			+ "</holder>", writeXml(holder));

		// The type ID is the field 0 of the value: R has the ID 1, C1 the ID 2.
		String c1 = hex(writeBinary(c1()));
		assertEquals("0002" + "0e0961" + "160962" + "1803" + "05", c1);
		assertTrue(hex(writeBinary(holder)).startsWith("0c" + c1 + "14" + c1));
		assertEquals("0e0972" + "05", hex(writeBinary(r())));
	}

	/** An unknown type is skipped, the rest of the message is read. */
	public void testUnknownType() throws Exception {
		checkUnknown(readJson("Holder",
			"{\"r\":[\"Other\",{\"a\":[1,{}],\"b\":\"x\"}],\"a\":[\"C2\",{\"a\":\"x\"}],\"s\":[\"Other\",{\"s\":[1]}],\"k\":[\"Other\",{}],\"l\":{\"l\":\"l\"}}"));
		checkUnknown(readXml("Holder",
			"<holder><r><other a=\"1\"><r/></other></r><a><c-2 a=\"x\"/></a><s><other s=\"s\"><s/></other></s><k><other/></k><l l=\"l\"/></holder>"));

		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		DataWriter out = new OctetDataWriter(buffer);
		out.beginObject();
		for (int field : new int[] { Holder.R__ID, Holder.A__ID, Holder.S__ID, Holder.K__ID }) {
			out.name(field);
			out.beginObject();
			out.name(0);
			out.value(99);
			out.name(1);
			out.value("text");
			out.name(2);
			out.beginObject();
			out.name(1);
			out.value(17);
			out.endObject();
			out.endObject();
		}
		out.name(Holder.L__ID);
		L.create().setL("l").writeTo(out);
		out.endObject();
		checkUnknown(readBinary("Holder", buffer.toByteArray()));
	}

	private static void checkUnknown(Object message) {
		Holder holder = (Holder) message;
		assertNull(holder.getR());
		assertNull(holder.getA());
		assertNull(holder.getS());
		assertNull(holder.getK());
		assertEquals("l", holder.getL().getL());
	}

	public void testUnknownTypeInList() throws Exception {
		checkUnknownInList(readJson("Holder", "{\"rList\":[{\"a\":\"r\"},[\"Other\",{\"x\":1}],[\"C1\",{\"c\":3}]]}"));
		checkUnknownInList(readXml("Holder", "<holder><r-list><r a=\"r\"/><other><x/></other><c-1 c=\"3\"/></r-list></holder>"));
	}

	private static void checkUnknownInList(Object message) {
		List<R> list = ((Holder) message).getRList();
		assertEquals(3, list.size());
		assertEquals("r", list.get(0).getA());
		assertNull(list.get(1));
		assertEquals(3, ((C1) list.get(2)).getC());
	}

	/** An unknown property of a value is no unknown type. */
	public void testUnknownProperty() throws Exception {
		assertEquals("r", ((Holder) readJson("Holder", "{\"r\":{\"x\":[1],\"a\":\"r\"}}")).getR().getA());
		assertEquals("r", ((Holder) readXml("Holder", "<holder><r a=\"r\"><x><c-1/></x></r></holder>")).getR().getA());
		assertEquals("r", ((Holder) readXml("Holder", "<holder><r><a>r</a><x/></r></holder>")).getR().getA());
		assertEquals("r", ((Holder) readXml("Holder", "<holder><r><x><a>x</a></x><a>r</a></r></holder>")).getR().getA());
		assertEquals("R", ((Holder) readXml("Holder", "<holder><r/></holder>")).getR().jsonType());

		// The attributes are properties of an R.
		R r = ((Holder) readXml("Holder", "<holder><r a=\"r\"><c-1 a=\"c1\"/></r></holder>")).getR();
		assertEquals("R", r.jsonType());
		assertEquals("r", r.getA());
	}

}
