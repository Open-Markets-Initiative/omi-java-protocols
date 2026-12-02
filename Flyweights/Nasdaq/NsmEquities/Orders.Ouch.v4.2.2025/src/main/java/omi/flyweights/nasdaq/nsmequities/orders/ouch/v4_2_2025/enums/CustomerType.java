package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * Indicates if the order is a retail designated order (optional field)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerType {

    /**
     * Retail designated order
     */
    RETAIL_DESIGNATED('R'),

    /**
     * Not a retail designated order
     */
    NOT_A_RETAIL_DESIGNATED('N'),

    /**
     * use the default configured on the port for your firm
     */
    DEFAULT(' ');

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
