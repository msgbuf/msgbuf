package test.subtypes.noxml.data.impl;

/**
 * Implementation of {@link test.subtypes.noxml.data.M}.
 */
public abstract class M_Impl extends test.subtypes.noxml.data.impl.K_Impl implements test.subtypes.noxml.data.M {

	/**
	 * Creates a {@link M_Impl} instance.
	 */
	public M_Impl() {
		super();
	}

	@Override
	public test.subtypes.noxml.data.M setK(String value) {
		internalSetK(value);
		return this;
	}

	@Override
	public test.subtypes.noxml.data.M setS(String value) {
		internalSetS(value);
		return this;
	}

	@Override
	public final <R,A,E extends Throwable> R visit(test.subtypes.noxml.data.S.Visitor<R,A,E> v, A arg) throws E {
		return visit((test.subtypes.noxml.data.M.Visitor<R,A,E>) v, arg);
	}

}
