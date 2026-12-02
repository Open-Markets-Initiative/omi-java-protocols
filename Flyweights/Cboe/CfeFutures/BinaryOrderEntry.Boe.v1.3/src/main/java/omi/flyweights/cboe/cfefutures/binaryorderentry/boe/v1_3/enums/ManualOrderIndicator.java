package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums;

/**
 * Defines the ManualOrderIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ManualOrderIndicator {

    /**
     * Manual Order Entry
     */
    MANUAL_ORDER_ENTRY('Y'),

    /**
     * Automated Order Entry
     */
    AUTOMATED_ORDER_ENTRY('N');

    private static final ManualOrderIndicator[] BY_WIRE = new ManualOrderIndicator[256];

    static {
        for (ManualOrderIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ManualOrderIndicator(char wire) {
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
    public static ManualOrderIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
