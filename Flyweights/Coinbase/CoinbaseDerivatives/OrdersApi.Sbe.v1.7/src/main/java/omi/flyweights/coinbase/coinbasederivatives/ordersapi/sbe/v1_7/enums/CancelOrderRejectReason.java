package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums;

/**
 * rejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOrderRejectReason {

    /**
     * Error occurred during cancel request.
     */
    ERROR((short) 1),

    /**
     * Unknown order.
     */
    UNKNOWN_ORDER((short) 2),

    /**
     * Order already filled
     */
    ORDER_FILLED((short) 3);

    private static final CancelOrderRejectReason[] BY_WIRE = new CancelOrderRejectReason[256];

    static {
        for (CancelOrderRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelOrderRejectReason(short wire) {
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
    public static CancelOrderRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
