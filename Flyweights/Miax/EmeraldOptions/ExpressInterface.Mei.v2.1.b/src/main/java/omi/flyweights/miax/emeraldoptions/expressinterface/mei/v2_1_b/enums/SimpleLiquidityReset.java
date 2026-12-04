package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

/**
 * Request to reset simple liquidities protection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleLiquidityReset {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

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
