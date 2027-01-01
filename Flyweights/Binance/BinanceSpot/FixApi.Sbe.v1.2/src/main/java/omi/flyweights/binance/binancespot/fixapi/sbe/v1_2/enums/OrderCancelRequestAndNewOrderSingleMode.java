package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * OrderCancelRequestAndNewOrderSingleMode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCancelRequestAndNewOrderSingleMode {

    /**
     * StopOnFailure
     */
    STOP_ON_FAILURE((short) 1),

    /**
     * AllowFailure
     */
    ALLOW_FAILURE((short) 2),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254);

    private static final OrderCancelRequestAndNewOrderSingleMode[] BY_WIRE = new OrderCancelRequestAndNewOrderSingleMode[256];

    static {
        for (OrderCancelRequestAndNewOrderSingleMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCancelRequestAndNewOrderSingleMode(short wire) {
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
    public static OrderCancelRequestAndNewOrderSingleMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
