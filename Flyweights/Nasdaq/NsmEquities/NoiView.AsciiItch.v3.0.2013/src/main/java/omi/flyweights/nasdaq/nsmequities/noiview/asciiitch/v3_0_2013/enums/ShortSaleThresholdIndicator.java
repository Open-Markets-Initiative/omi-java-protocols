package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates if a security is subject to mandatory close-out of short sales under SEC Rule 203(b)(3).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleThresholdIndicator {

    /**
     * Issue Is Restricted Under Sec Rule 203 B 3
     */
    ISSUE_IS_RESTRICTED_UNDER_SEC_RULE_203B3('Y'),

    /**
     * Issue Is Not Restricted
     */
    ISSUE_IS_NOT_RESTRICTED('N'),

    /**
     * Threshold Indicator Not Available
     */
    THRESHOLD_INDICATOR_NOT_AVAILABLE(' ');

    private static final ShortSaleThresholdIndicator[] BY_WIRE = new ShortSaleThresholdIndicator[256];

    static {
        for (ShortSaleThresholdIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSaleThresholdIndicator(char wire) {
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
    public static ShortSaleThresholdIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
