package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Indicates what kind of stop price is being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StopPxType {

    /**
     * Fixed Limit Price
     */
    FIXED_LIMIT_PRICE('L'),

    /**
     * Complex orders only
     */
    FIXED_UNDERLYING_BID_PRICE_OR_INDEX_LEVEL('B'),

    /**
     * Complex orders only
     */
    FIXED_UNDERLYING_ASK_PRICE_OR_INDEX_LEVEL('A');

    private static final StopPxType[] BY_WIRE = new StopPxType[256];

    static {
        for (StopPxType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StopPxType(char wire) {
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
    public static StopPxType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
