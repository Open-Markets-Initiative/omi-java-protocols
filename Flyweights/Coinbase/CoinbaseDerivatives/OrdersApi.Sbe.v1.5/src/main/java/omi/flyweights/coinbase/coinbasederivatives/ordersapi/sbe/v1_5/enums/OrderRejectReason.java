package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.enums;

/**
 * rejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * Error occurred during submit.
     */
    ERROR((short) 1),

    /**
     * InstrumentId is unknown.
     */
    INVALID_INSTRUMENT((short) 2),

    /**
     * ClientOrderId is already in use for another order.
     */
    CL_ORD_ID_IN_USE((short) 3),

    /**
     * Some sort of validation failure.
     */
    VALIDATION_FAILURE((short) 8),

    /**
     * Unknown order.
     */
    UNKNOWN_ORDER((short) 9);

    private static final OrderRejectReason[] BY_WIRE = new OrderRejectReason[256];

    static {
        for (OrderRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderRejectReason(short wire) {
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
    public static OrderRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
