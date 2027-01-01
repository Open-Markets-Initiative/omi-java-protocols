package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Short Sale Threshold Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleThresholdIndicator {

    /**
     * Issue is restricted
     */
    ISSUE_IS_RESTRICTED('Y'),

    /**
     * Issue is not restricted
     */
    ISSUE_IS_NOT_RESTRICTED('N'),

    /**
     * not available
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
