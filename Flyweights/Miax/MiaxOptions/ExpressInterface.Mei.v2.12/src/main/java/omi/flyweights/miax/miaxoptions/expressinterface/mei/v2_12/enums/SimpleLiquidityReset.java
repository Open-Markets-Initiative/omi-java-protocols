package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Request to reset simple liquidities protection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleLiquidityReset {

    /**
     * Standard Hybrid Mass Cancel Reset
     */
    STANDARD_HYBRID_MASS_CANCEL_RESET('Y'),

    /**
     * No
     */
    NO('N'),

    /**
     * SLAP reset. When used, Complex Liquidity Reset must be N.
     */
    SLAP_RESET('S');

    private static final SimpleLiquidityReset[] BY_WIRE = new SimpleLiquidityReset[256];

    static {
        for (SimpleLiquidityReset value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleLiquidityReset(char wire) {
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
    public static SimpleLiquidityReset get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
