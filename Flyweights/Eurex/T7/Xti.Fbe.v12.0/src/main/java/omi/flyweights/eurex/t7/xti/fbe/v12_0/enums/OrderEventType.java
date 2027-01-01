package omi.flyweights.eurex.t7.xti.fbe.v12_0.enums;

/**
 * Defines the OrderEventType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderEventType {

    /**
     * Final order status after locked stock - Pending requests discarded
     */
    PENDING_REQUESTS_DISCARDED((short) 100),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final OrderEventType[] BY_WIRE = new OrderEventType[256];

    static {
        for (OrderEventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderEventType(short wire) {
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
    public static OrderEventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
