package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates Listing market or listing market tier for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * Nasdaq Global Select Market
     */
    NASDAQ_GLOBAL_SELECT_MARKET('Q'),

    /**
     * Nasdaq Global Market
     */
    NASDAQ_GLOBAL_MARKET('G'),

    /**
     * Nasdaq Capital Market
     */
    NASDAQ_CAPITAL_MARKET('S'),

    /**
     * New York Stock Exchange Nyse
     */
    NEW_YORK_STOCK_EXCHANGE_NYSE('N'),

    /**
     * Nyse Mkt
     */
    NYSE_MKT('A'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * Bats Z Exchange
     */
    BATS_Z_EXCHANGE('Z'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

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
