package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums;

/**
 * The Exchange(s) the best bid information is relative to (Appendix E).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BestBidExchanges {

    /**
     * Nasdaq Exchange
     */
    NASDAQ((short) 1),

    /**
     * Nasdaq Texas Exchange
     */
    NASDAQ_TEXAS((short) 2),

    /**
     * Nasdaq &amp; Nasdaq Texas Exchanges
     */
    NASDAQ_AND_NASDAQ_TEXAS((short) 3),

    /**
     * Nasdaq PSX Exchange
     */
    NASDAQ_PSX((short) 4),

    /**
     * Nasdaq &amp; Nasdaq PSX Exchanges
     */
    NASDAQ_AND_NASDAQ_PSX((short) 5),

    /**
     * Nasdaq Texas &amp; Nasdaq PSX Exchanges
     */
    NASDAQ_TEXAS_AND_NASDAQ_PSX((short) 6),

    /**
     * Nasdaq, Nasdaq Texas, &amp; Nasdaq PSX Exchanges
     */
    NASDAQ_NASDAQ_TEXAS_AND_NASDAQ_PSX((short) 7);

    private static final BestBidExchanges[] BY_WIRE = new BestBidExchanges[256];

    static {
        for (BestBidExchanges value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BestBidExchanges(short wire) {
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
    public static BestBidExchanges get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
