package omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums;

/**
 * Capacity of the order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustIndicator {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Non Customer
     */
    NON_CUSTOMER('N'),

    /**
     * Derived For Future Use
     */
    DERIVED_FOR_FUTURE_USE('D');

    private static final CustIndicator[] BY_WIRE = new CustIndicator[256];

    static {
        for (CustIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustIndicator(char wire) {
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
    public static CustIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
