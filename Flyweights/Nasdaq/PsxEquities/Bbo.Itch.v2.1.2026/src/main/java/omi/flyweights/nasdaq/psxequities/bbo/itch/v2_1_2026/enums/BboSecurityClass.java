package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2026.enums;

/**
 * Indicates the primary listing market for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboSecurityClass {

    /**
     * Nasdaq-Listed Issue
     */
    NASDAQ_LISTED_ISSUE('Q'),

    /**
     * New York Stock Exchange
     */
    NYSE('N'),

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * New York Stock Exchange Arca
     */
    NYSE_ARCA('P'),

    /**
     * NYSE Texas
     */
    NYSE_TEXAS('M'),

    /**
     * BATS Exchange
     */
    BATS('Z'),

    /**
     * Investors' Exchange, LLC
     */
    INVESTORS_EXCHANGE_LLC('V');

    private static final BboSecurityClass[] BY_WIRE = new BboSecurityClass[256];

    static {
        for (BboSecurityClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboSecurityClass(char wire) {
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
    public static BboSecurityClass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
