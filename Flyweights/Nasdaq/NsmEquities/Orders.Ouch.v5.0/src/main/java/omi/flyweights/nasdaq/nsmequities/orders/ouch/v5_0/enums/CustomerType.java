package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * CustomerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerType {

    /**
     * use port default
     */
    USE_PORT_DEFAULT(' '),

    /**
     * Retail Designated Order
     */
    RETAIL_DESIGNATED_ORDER('R'),

    /**
     * Not Retail Designated (default)
     */
    NOT_RETAIL_DESIGNATED('N');

    private static final CustomerType[] BY_WIRE = new CustomerType[256];

    static {
        for (CustomerType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerType(char wire) {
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
    public static CustomerType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
