package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.enums;

/**
 * Sale Condition Modifier Level 1, used for Settlement Type information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalSettlementType {

    /**
     * Regular Settlement
     */
    REGULAR_SETTLEMENT('@'),

    /**
     * Cash Settlement
     */
    CASH_SETTLEMENT('C'),

    /**
     * Next Day Settlement
     */
    NEXT_DAY_SETTLEMENT('N'),

    /**
     * Seller Settlement
     */
    SELLER_SETTLEMENT('R');

    private static final OriginalSettlementType[] BY_WIRE = new OriginalSettlementType[256];

    static {
        for (OriginalSettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalSettlementType(char wire) {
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
    public static OriginalSettlementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
