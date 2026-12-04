package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums;

/**
 * Type/Kind of book event
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderBookEventType {

    /**
     * Clear order book
     */
    CLEAR((short) 1),

    /**
     * Order book resend start (resend will begin shortly)
     */
    RESEND_START((short) 2),

    /**
     * Order book resend end (resend is done)
     */
    RESEND_END((short) 3);

    private static final OrderBookEventType[] BY_WIRE = new OrderBookEventType[256];

    static {
        for (OrderBookEventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderBookEventType(short wire) {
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
    public static OrderBookEventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
