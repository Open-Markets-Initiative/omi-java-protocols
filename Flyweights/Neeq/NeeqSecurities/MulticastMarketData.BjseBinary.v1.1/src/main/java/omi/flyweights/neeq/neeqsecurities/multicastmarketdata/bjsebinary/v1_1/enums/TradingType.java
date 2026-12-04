package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Trading type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingType {

    /**
     * Matching Trade
     */
    MATCHING_TRADE((short) 1),

    /**
     * Click Trade
     */
    CLICK_TRADE((short) 2),

    /**
     * Negotiated Trade
     */
    NEGOTIATED_TRADE((short) 3),

    /**
     * Inquiry Trade
     */
    INQUIRY_TRADE((short) 4),

    /**
     * Bidding Trade
     */
    BIDDING_TRADE((short) 5);

    private static final TradingType[] BY_WIRE = new TradingType[256];

    static {
        for (TradingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
