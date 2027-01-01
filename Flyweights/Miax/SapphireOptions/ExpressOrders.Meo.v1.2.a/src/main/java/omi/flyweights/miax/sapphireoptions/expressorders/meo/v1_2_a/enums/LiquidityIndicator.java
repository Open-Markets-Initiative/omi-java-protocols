package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Order Traded as specified in this billing field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityIndicator {

    /**
     * Maker
     */
    MAKER('M'),

    /**
     * Taker
     */
    TAKER('T'),

    /**
     * Not applicable; e.g.: Opening
     */
    NA(' '),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final LiquidityIndicator[] BY_WIRE = new LiquidityIndicator[256];

    static {
        for (LiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityIndicator(char wire) {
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
    public static LiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
