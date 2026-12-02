package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v2_0_2013.enums;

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
     * NYSE Listed Issue
     */
    NYSE('N'),

    /**
     * NYSE MKT-Listed Issue
     */
    NYSE_MKT('A'),

    /**
     * NYSE Arca-Listed Issue
     */
    NYSE_ARCA('P'),

    /**
     * BATS-Listed Issue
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
