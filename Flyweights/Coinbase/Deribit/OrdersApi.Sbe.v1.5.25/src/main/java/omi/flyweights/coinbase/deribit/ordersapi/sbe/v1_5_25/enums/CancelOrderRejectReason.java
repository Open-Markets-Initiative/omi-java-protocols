package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOrderRejectReason {

    /**
     * ERROR
     */
    ERROR((byte) 0),

    /**
     * UNKNOWN_ORDER
     */
    UNKNOWN_ORDER((byte) 1),

    /**
     * CLIENT_PERMISSION_ERROR
     */
    CLIENT_PERMISSION_ERROR((byte) 2),

    /**
     * NOT_ALLOWED_BY_MARKET_STATE
     */
    NOT_ALLOWED_BY_MARKET_STATE((byte) 3),

    /**
     * CANCEL_PENDING
     */
    CANCEL_PENDING((byte) 4),

    /**
     * IN_LIQUIDATION
     */
    IN_LIQUIDATION((byte) 5),

    /**
     * INVALID_INSTRUMENT
     */
    INVALID_INSTRUMENT((byte) 6),

    /**
     * TIME_IN_FORCE
     */
    TIME_IN_FORCE((byte) 7),

    /**
     * SPEED_BUMP_CONVERTED_TO_IOC
     */
    SPEED_BUMP_CONVERTED_TO_IOC((byte) 8);

    private static final CancelOrderRejectReason[] BY_WIRE = new CancelOrderRejectReason[256];

    static {
        for (CancelOrderRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CancelOrderRejectReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelOrderRejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
