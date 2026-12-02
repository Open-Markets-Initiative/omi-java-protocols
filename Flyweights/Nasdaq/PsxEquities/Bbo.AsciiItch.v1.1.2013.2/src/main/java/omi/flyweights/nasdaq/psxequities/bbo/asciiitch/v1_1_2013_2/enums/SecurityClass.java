package omi.flyweights.nasdaq.psxequities.bbo.asciiitch.v1_1_2013_2.enums;

/**
 * Indicates the primary listing market for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityClass {

    /**
     * NASDAQ Listed Issue
     */
    NASDAQ_LISTED_ISSUE('Q'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE Amex
     */
    NYSE_AMEX('A'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * BATS
     */
    BATS('Z');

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
