package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Indicates the current status of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderStatus {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Filled
     */
    FILLED('F'),

    /**
     * Cancelled
     */
    CANCELLED('C'),

    /**
     * Re-notification
     */
    RENOTIFICATION('R');

    private static final OrderStatus[] BY_WIRE = new OrderStatus[256];

    static {
        for (OrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderStatus(char wire) {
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
    public static OrderStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
