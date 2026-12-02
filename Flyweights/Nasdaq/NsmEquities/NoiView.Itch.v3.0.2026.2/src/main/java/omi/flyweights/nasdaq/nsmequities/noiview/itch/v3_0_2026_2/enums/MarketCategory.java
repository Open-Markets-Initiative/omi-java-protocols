package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Listing market or listing market tier for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * Nasdaq Global Select Market Sm
     */
    NASDAQ_GLOBAL_SELECT_MARKET_SM('Q'),

    /**
     * Nasdaq Global Market Sm
     */
    NASDAQ_GLOBAL_MARKET_SM('G'),

    /**
     * Nasdaq Capital Market
     */
    NASDAQ_CAPITAL_MARKET('S'),

    /**
     * New York Stock Exchange Nyse
     */
    NEW_YORK_STOCK_EXCHANGE_NYSE('N'),

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * Nyse Texas
     */
    NYSE_TEXAS('M'),

    /**
     * Bats Z Exchange
     */
    BATS_Z_EXCHANGE('Z'),

    /**
     * Investors Exchange Llc
     */
    INVESTORS_EXCHANGE_LLC('V'),

    /**
     * Texas Exchange
     */
    TEXAS_EXCHANGE('F'),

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
