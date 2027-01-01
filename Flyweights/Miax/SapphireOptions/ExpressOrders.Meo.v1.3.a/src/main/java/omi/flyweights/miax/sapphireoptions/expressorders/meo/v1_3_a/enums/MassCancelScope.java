package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Cancel all open Simple Binary Orders (AR and Standard Binary DAY) and block all subsequent Simple and Complex Binary Orders (including immediate orders)
     */
    STANDARD_MASS_CANCEL('A'),

    /**
     * Cancel all open Simple Binary Orders. All subsequent Simple Binary Orders will be blocked, however immediate orders (Standard and Complex Binary) will not be blocked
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
