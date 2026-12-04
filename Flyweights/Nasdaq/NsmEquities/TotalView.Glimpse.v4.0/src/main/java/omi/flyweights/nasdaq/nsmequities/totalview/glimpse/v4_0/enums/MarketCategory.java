package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_0.enums;

/**
 * Indicates Listing market or listing market tier for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * CQS Equities including New York Stock Exchange (NYSE), NYSE Amex and NYSE Arca
     */
    CQS_EQUITIES('T'),

    /**
     * NASDAQ Global Select Market
     */
    NASDAQ_GLOBAL_SELECT_MARKET('Q'),

    /**
     * NASDAQ Global Market
     */
    NASDAQ_GLOBAL_MARKET('G'),

    /**
     * NASDAQ Capital Market
     */
    NASDAQ_CAPITAL_MARKET('S');

    private static final MarketCategory[] BY_WIRE = new MarketCategory[256];

    static {
        for (MarketCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCategory(char wire) {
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
    public static MarketCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
