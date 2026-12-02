package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * The type of event affecting an order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderEventType {

    /**
     * The type of event affecting an order
     */
    NO_VALUE((short) 255),

    /**
     * Partially Filled
     */
    PARTIALLY_FILLED((short) 4),

    /**
     * Filled
     */
    FILLED((short) 5);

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
