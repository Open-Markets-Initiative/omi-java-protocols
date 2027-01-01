package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Cancel all open Binary Orders and block all subsequent Binary Orders (including immediate orders)
     */
    STANDARD_MASS_CANCEL('A'),

    /**
     * Cancel all open Binary Orders. All subsequent Binary Orders will be blocked except immediate orders
     */
    HYBRID_MASS_CANCEL('D'),

    /**
     * Selective Liquidity Auto Purge Slap
     */
    SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP('S');

    private static final MassCancelScope[] BY_WIRE = new MassCancelScope[256];

    static {
        for (MassCancelScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelScope(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MassCancelScope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
