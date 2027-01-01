package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the MatchSubType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchSubType {

    /**
     * Opening auction
     */
    OPENING_AUCTION((short) 1),

    /**
     * Closing auction
     */
    CLOSING_AUCTION((short) 2),

    /**
     * Intraday auction
     */
    INTRADAY_AUCTION((short) 3),

    /**
     * Circuit Breaker auction
     */
    CIRCUIT_BREAKER_AUCTION((short) 4),

    /**
     * Trade-at-Close
     */
    TRADE_AT_CLOSE((short) 5),

    /**
     * Retail Auction
     */
    RETAIL_AUCTION((short) 7),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MatchSubType[] BY_WIRE = new MatchSubType[256];

    static {
        for (MatchSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MatchSubType(short wire) {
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
    public static MatchSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
