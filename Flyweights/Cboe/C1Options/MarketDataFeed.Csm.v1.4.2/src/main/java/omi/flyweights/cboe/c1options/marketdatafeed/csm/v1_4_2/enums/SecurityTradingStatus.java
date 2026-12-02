package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * Defines the SecurityTradingStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Market Halted
     */
    HALTED((short) 2),

    /**
     * Market Open
     */
    OPEN((short) 17),

    /**
     * Market Closed
     */
    CLOSED((short) 18),

    /**
     * Pre Open
     */
    PRE_OPEN((short) 21),

    /**
     * Market in Opening Rotation
     */
    OPENING_ROTATION((short) 22),

    /**
     * Fast Market
     */
    FAST_MARKET((short) 23),

    /**
     * Strategy Market in Opening Rotation
     */
    STRATEGY_MARKET_IN_OPENING_ROTATION((short) 24),

    /**
     * Strategy Market Quotes Non-Firm
     */
    STRATEGY_MARKET_QUOTES_NON_FIRM((short) 25),

    /**
     * Market Suspended (Quotes are not firm)
     */
    SUSPENDED((short) 26);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
