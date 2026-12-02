package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * OrderPriorityUpdateAckSubscription enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderPriorityUpdateAckSubscription {

    /**
     * Not subscribed to receive the unsolicited Order Priority Update Ack message on the Session
     */
    NOT_SUBSCRIBED((short) 0),

    /**
     * Receive unsolicited Order Priority Update Ack message on the Session
     */
    RECEIVE_UNSOLICITED_ACK((short) 1);

    private static final OrderPriorityUpdateAckSubscription[] BY_WIRE = new OrderPriorityUpdateAckSubscription[256];

    static {
        for (OrderPriorityUpdateAckSubscription value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderPriorityUpdateAckSubscription(short wire) {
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
    public static OrderPriorityUpdateAckSubscription get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
