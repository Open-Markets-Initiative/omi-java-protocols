package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Order update action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderUpdateAction {

    /**
     * New order in an order book
     */
    NEW('N'),

    /**
     * Existing order in a book: price or working quantity is updated
     */
    UPDATE('U'),

    /**
     * Existing order is removed from a book due to cancel or fill
     */
    DELETE('D');

    private static final OrderUpdateAction[] BY_WIRE = new OrderUpdateAction[256];

    static {
        for (OrderUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderUpdateAction(char wire) {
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
    public static OrderUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
