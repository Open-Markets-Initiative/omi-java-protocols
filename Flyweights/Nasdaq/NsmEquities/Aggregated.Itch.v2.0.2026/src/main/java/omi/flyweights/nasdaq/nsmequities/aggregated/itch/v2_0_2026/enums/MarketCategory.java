package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.enums;

/**
 * Indicates Listing market or listing market tier for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * Nasdaq-Listed Instrument
     */
    NASDAQ_GLOBAL_SELECT_MARKET('Q'),

    /**
     * Nasdaq-Listed Instrument
     */
    NASDAQ_GLOBAL_MARKET('G'),

    /**
     * Nasdaq-Listed Instrument
     */
    NASDAQ_CAPITAL_MARKET('S'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    NEW_YORK_STOCK_EXCHANGE('N'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    NYSE_AMERICAN('A'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    NYSE_ARCA('P'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    NYSE_TEXAS('M'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    BATS_Z_EXCHANGE('Z'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    INVESTORS_EXCHANGE_LLC('V'),

    /**
     * Non-Nasdaq-Listed Instrument
     */
    TEXAS_EXCHANGE('F'),

    /**
     * Not available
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
