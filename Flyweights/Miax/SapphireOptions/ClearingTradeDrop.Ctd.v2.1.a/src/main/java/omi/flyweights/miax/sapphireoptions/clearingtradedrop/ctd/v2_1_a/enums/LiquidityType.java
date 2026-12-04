package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Pertains to this side.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * Fix Order
     */
    FIX_ORDER('F'),

    /**
     * Binary Order
     */
    BINARY_ORDER('B'),

    /**
     * Complex Fix Order
     */
    COMPLEX_FIX_ORDER('C'),

    /**
     * Complex Binary Order
     */
    COMPLEX_BINARY_ORDER('E'),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable) (e.g.: Manual Trade)
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final LiquidityType[] BY_WIRE = new LiquidityType[256];

    static {
        for (LiquidityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityType(char wire) {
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
    public static LiquidityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
