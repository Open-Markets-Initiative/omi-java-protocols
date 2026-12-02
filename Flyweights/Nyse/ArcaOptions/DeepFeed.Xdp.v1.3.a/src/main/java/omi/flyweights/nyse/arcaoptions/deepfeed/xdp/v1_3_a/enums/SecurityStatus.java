package omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.enums;

/**
 * SecurityStatus value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Light up a dark series
     */
    LIGHT_UP_A_DARK_SERIES('L'),

    /**
     * Open a dark series
     */
    OPEN_A_DARK_SERIES('N'),

    /**
     * Open indication
     */
    OPEN('O'),

    /**
     * Close indication
     */
    CLOSE('X'),

    /**
     * Halt
     */
    HALT('S'),

    /**
     * Unhalt
     */
    UNHALT('U'),

    /**
     * Unhalt a dark series
     */
    UNHALT_A_DARK_SERIES('T'),

    /**
     * End of RFQ auction
     */
    END_OF_RFQ_AUCTION('Q');

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatus(char wire) {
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
    public static SecurityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
