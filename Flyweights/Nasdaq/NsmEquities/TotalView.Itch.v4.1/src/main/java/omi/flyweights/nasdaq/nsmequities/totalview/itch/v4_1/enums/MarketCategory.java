package omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.enums;

/**
 * Indicates Listing market or listing market tier for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCategory {

    /**
     * New York Stock Exchange
     */
    NYSE('N'),

    /**
     * New York Stock Exchange Amex
     */
    AMEX('A'),

    /**
     * New York Stock Exchange Arca
     */
    ARCA('P'),

    /**
     * Nasdaq Global Select Market
     */
    NASDAQ_GSM('Q'),

    /**
     * Nasdaq Global Market
     */
    NASDAQ_GM('G'),

    /**
     * Nasdaq Capital Market
     */
    NASDAQ_CM('S'),

    /**
     * BATS BZX Exchange
     */
    BATS('Z');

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
