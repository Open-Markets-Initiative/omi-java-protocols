package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.enums;

/**
 * Indicates if a security is subject to mandatory close-out of short sales under SEC Rule 203(b)(3).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleThresholdIndicator {

    /**
     * Issue is restricted under SEC Rule 203(b)(3)
     */
    RESTRICTED('Y'),

    /**
     * Issue is not restricted
     */
    NOT_RESTRICTED('N'),

    /**
     * Threshold Indicator not available
     */
    NOT_AVAILABLE(' ');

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
