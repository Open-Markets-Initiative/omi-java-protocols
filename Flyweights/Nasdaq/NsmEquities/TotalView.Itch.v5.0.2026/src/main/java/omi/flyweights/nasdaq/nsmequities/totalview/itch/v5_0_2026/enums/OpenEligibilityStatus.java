package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.enums;

/**
 * Indicates if the security is eligible to be released for trading
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenEligibilityStatus {

    /**
     * Not Eligible
     */
    NOT_ELIGIBLE('N'),

    /**
     * Eligible
     */
    ELIGIBLE('Y');

    private static final OpenEligibilityStatus[] BY_WIRE = new OpenEligibilityStatus[256];

    static {
        for (OpenEligibilityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenEligibilityStatus(char wire) {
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
    public static OpenEligibilityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
