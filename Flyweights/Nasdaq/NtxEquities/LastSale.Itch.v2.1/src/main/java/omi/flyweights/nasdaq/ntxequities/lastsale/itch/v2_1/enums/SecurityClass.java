package omi.flyweights.nasdaq.ntxequities.lastsale.itch.v2_1.enums;

/**
 * Indicates the primary listing market for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityClass {

    /**
     * NASDAQ-Listed Issue
     */
    NASDAQ('Q'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE Amex
     */
    NYSE_AMERICAN('A'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * BATS
     */
    BATS('Z'),

    /**
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('V'),

    /**
     * BX-listed securities (Pending SEC approval of listing exchange)
     */
    BX_LISTED_SECURITIES('B');

    private static final SecurityClass[] BY_WIRE = new SecurityClass[256];

    static {
        for (SecurityClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityClass(char wire) {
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
    public static SecurityClass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
