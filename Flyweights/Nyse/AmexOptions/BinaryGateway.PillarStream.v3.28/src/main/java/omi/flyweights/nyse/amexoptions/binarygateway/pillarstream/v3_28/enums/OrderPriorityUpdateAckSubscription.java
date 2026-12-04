package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Subscription for unsolicited order priority update and repricing acknowledgements
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderPriorityUpdateAckSubscription {

    /**
     * No unsolicited order priority update or repricing acknowledgements
     */
    NOT_SUBSCRIBED((short) 0),

    /**
     * Receive unsolicited order priority update acknowledgements
     */
    ORDER_PRIORITY_UPDATE_ONLY((short) 1),

    /**
     * Receive unsolicited order priority update and repricing acknowledgements
     */
    ORDER_PRIORITY_UPDATE_AND_REPRICING((short) 2);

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
