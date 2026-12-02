package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the ApplUsageQuotes values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ApplUsageQuotes {

    /**
     * Automated
     */
    AUTOMATED('A'),

    /**
     * Manual
     */
    MANUAL('M'),

    /**
     * Both (Automated and Manual)
     */
    AUTO_SELECT('B'),

    /**
     * None
     */
    NONE('N');

    private static final ApplUsageQuotes[] BY_WIRE = new ApplUsageQuotes[256];

    static {
        for (ApplUsageQuotes value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ApplUsageQuotes(char wire) {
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
    public static ApplUsageQuotes get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
