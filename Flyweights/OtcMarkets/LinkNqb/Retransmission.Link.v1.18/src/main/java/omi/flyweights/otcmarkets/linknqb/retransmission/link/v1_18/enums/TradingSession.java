package omi.flyweights.otcmarkets.linknqb.retransmission.link.v1_18.enums;

/**
 * Trading session indicator.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSession {

    /**
     * Order Acceptance (6 AM).
     */
    ORDER_ACCEPTANCE((short) 1),

    /**
     * Pre-Market Open (8 AM). Extended Day orders become active for publication and trading.
     */
    PRE_MARKET_OPEN((short) 2),

    /**
     * Market Open (9:30 AM). Regular Day orders become active for publication and trading.
     */
    MARKET_OPEN((short) 3),

    /**
     * After Hours (4 PM). Regular Day orders expire, Extended Day orders continue to be active.
     */
    AFTER_HOURS((short) 4),

    /**
     * Market Close (5 PM). Extended Day orders expire.
     */
    MARKET_CLOSE((short) 5);

    private static final TradingSession[] BY_WIRE = new TradingSession[256];

    static {
        for (TradingSession value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSession(short wire) {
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
    public static TradingSession get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
