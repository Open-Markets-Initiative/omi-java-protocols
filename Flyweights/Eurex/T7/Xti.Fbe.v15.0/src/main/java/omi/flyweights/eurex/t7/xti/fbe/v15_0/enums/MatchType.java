package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the MatchType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchType {

    /**
     * Confirmed Trade Report (reporting from recognized markets)
     */
    CONFIRMED_TRADE_REPORT((short) 3),

    /**
     * Auto-match incoming order
     */
    AUTO_MATCH_INCOMING((short) 4),

    /**
     * Cross Auction
     */
    CROSS_AUCTION((short) 5),

    /**
     * Call Auction
     */
    CALL_AUCTION((short) 7),

    /**
     * Auto match resting order
     */
    AUTO_MATCH_RESTING((short) 11),

    /**
     * Auto match at midpoint
     */
    AUTO_MATCH_AT_MID_POINT((short) 12),

    /**
     * Continuous Aution
     */
    CONTINUOUS_AUCTION((short) 14),

    /**
     * Retail
     */
    RETAIL((short) 15),

    /**
     * Broker Internalized Auction Volume Discovery
     */
    AVD_BROKER_INTERNALIZATION((short) 16),

    /**
     * Auction Volume Discovery
     */
    AVD((short) 17),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MatchType[] BY_WIRE = new MatchType[256];

    static {
        for (MatchType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MatchType(short wire) {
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
    public static MatchType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
