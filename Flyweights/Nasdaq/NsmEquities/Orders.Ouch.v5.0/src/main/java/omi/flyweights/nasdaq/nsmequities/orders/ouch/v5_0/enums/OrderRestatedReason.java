package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * The reason for this order being restated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRestatedReason {

    /**
     * Refresh of display (on an order with reserves)
     */
    REFRESH_OF_DISPLAY('R'),

    /**
     * Update of displayed price
     */
    UPDATE_OF_DISPLAYED_PRICE('P');

    private static final OrderRestatedReason[] BY_WIRE = new OrderRestatedReason[256];

    static {
        for (OrderRestatedReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderRestatedReason(char wire) {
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
    public static OrderRestatedReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
