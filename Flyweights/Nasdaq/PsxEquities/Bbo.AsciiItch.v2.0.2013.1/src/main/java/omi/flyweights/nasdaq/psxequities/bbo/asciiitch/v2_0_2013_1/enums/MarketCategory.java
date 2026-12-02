package omi.flyweights.nasdaq.psxequities.bbo.asciiitch.v2_0_2013_1.enums;

/**
 * Indicates Listing market or listing market tier for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * NASDAQ-Listed Instruments: NASDAQ Global Select Market
     */
    NASDAQ_GLOBAL_SELECT_MARKET('Q'),

    /**
     * NASDAQ-Listed Instruments: NASDAQ Global Market
     */
    NASDAQ_GLOBAL_MARKET('G'),

    /**
     * NASDAQ-Listed Instruments: NASDAQ Capital Market
     */
    NASDAQ_CAPITAL_MARKET('S'),

    /**
     * Non-NASDAQ-Listed Instruments: New York Stock Exchange (NYSE)
     */
    NYSE('N'),

    /**
     * Non-NASDAQ-Listed Instruments: NYSE MKT
     */
    NYSE_MKT('A'),

    /**
     * Non-NASDAQ-Listed Instruments: NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * Non-NASDAQ-Listed Instruments: BATS Z Exchange
     */
    BATS_Z_EXCHANGE('Z'),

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
