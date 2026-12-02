package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Order state
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderState {

    /**
     * Order is currently on the order book.
     */
    ON_BOOK((short) 1),

    /**
     * Order is not currently on the order book.
     */
    NOT_ON_BOOK((short) 2);

    private static final OrderState[] BY_WIRE = new OrderState[256];

    static {
        for (OrderState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderState(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
