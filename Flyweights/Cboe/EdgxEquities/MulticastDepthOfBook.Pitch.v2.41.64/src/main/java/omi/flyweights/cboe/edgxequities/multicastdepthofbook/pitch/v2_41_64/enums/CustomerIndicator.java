package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.enums;

/**
 * Customer Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerIndicator {

    /**
     * Non Customer
     */
    NON_CUSTOMER('N'),

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Retail Priority Order
     */
    RETAIL_PRIORITY_ORDER('R');

    private static final CustomerIndicator[] BY_WIRE = new CustomerIndicator[256];

    static {
        for (CustomerIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerIndicator(char wire) {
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
    public static CustomerIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
