package test.subtypes.openworld.ext;

/**
 * Registration of extension types for the OpenWorld protocol.
 */
public class ExtTypes implements de.haumacher.msgbuf.data.TypeRegistration {

	@Override
	public void register() {
		test.subtypes.openworld.base.R.register(test.subtypes.openworld.ext.ExtR.EXT_R__TYPE, test.subtypes.openworld.ext.ExtR::create);
		test.subtypes.openworld.base.R.registerXml(test.subtypes.openworld.ext.impl.ExtR_Impl.EXT_R__XML_ELEMENT, test.subtypes.openworld.ext.ExtR::create);
		test.subtypes.openworld.base.R.register(test.subtypes.openworld.ext.ExtA.EXT_A__TYPE, test.subtypes.openworld.ext.ExtA::create);
		test.subtypes.openworld.base.R.registerXml(test.subtypes.openworld.ext.impl.ExtA_Impl.EXT_A__XML_ELEMENT, test.subtypes.openworld.ext.ExtA::create);
		test.subtypes.openworld.base.R.register(test.subtypes.openworld.ext.ExtD.EXT_D__TYPE, test.subtypes.openworld.ext.ExtD::create);
		test.subtypes.openworld.base.R.registerXml(test.subtypes.openworld.ext.impl.ExtD_Impl.EXT_D__XML_ELEMENT, test.subtypes.openworld.ext.ExtD::create);
		test.subtypes.openworld.base.S.register(test.subtypes.openworld.ext.ExtK.EXT_K__TYPE, test.subtypes.openworld.ext.ExtK::create);
		test.subtypes.openworld.base.S.registerXml(test.subtypes.openworld.ext.impl.ExtK_Impl.EXT_K__XML_ELEMENT, test.subtypes.openworld.ext.ExtK::create);
		test.subtypes.openworld.base.Lone.register(test.subtypes.openworld.ext.ExtLone.EXT_LONE__TYPE, test.subtypes.openworld.ext.ExtLone::create);
		test.subtypes.openworld.base.Lone.registerXml(test.subtypes.openworld.ext.impl.ExtLone_Impl.EXT_LONE__XML_ELEMENT, test.subtypes.openworld.ext.ExtLone::create);
	}

	/**
	 * Explicit initialization for GWT or manual use.
	 */
	public static void init() {
		new ExtTypes().register();
	}
}
