package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums;

/**
 * Defines the MatchType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchType {

    /**
     * Manual Trade Entry
     */
    CONFIRMED_TRADE_REPORT((short) 3),

    /**
     * Trade from Uncrossing
     */
    CROSS_AUCTION((short) 5),

    /**
     * Trade from Auction
     */
    CALL_AUCTION((short) 7),

    /**
     * Trade from Liquidity Improvement Cross
     */
    LIQUIDITY_IMPROVEMENT_CROSS((short) 13),

    /**
     * Price Without Turnover in Continuous Auction
     */
    CONTINUOUS_AUCTION((short) 14),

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
