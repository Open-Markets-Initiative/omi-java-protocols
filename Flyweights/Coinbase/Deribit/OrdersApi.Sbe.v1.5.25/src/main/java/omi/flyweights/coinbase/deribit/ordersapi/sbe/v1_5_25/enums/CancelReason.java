package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * cancelReason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * UNKNOWN
     */
    UNKNOWN((byte) 0),

    /**
     * SELF_MATCH_PREVENTION
     */
    SELF_MATCH_PREVENTION((byte) 1),

    /**
     * TIME_IN_FORCE
     */
    TIME_IN_FORCE((byte) 2),

    /**
     * ADMIN
     */
    ADMIN((byte) 3),

    /**
     * MM_PROTECTION
     */
    MM_PROTECTION((byte) 4),

    /**
     * LIQUIDATION
     */
    LIQUIDATION((byte) 5),

    /**
     * MARKET_STATE_TRANSITION
     */
    MARKET_STATE_TRANSITION((byte) 6),

    /**
     * CLIENT_DISCONNECT
     */
    CLIENT_DISCONNECT((byte) 7),

    /**
     * REDUCE_ONLY
     */
    REDUCE_ONLY((byte) 8),

    /**
     * Instrument status changed to DELIVERED
     */
    DELIVERED((byte) 9),

    /**
     * Instrument entered settlement
     */
    SETTLEMENT((byte) 10),

    /**
     * Instrument status changed to INACTIVE
     */
    BOOK_DEACTIVATED((byte) 11),

    /**
     * BY_REQUEST
     */
    BY_REQUEST((byte) 12),

    /**
     * RISK_CHECK_TIMED_OUT
     */
    RISK_CHECK_TIMED_OUT((byte) 13),

    /**
     * MMP_GROUP_DELETED
     */
    MMP_GROUP_DELETED((byte) 14),

    /**
     * PORTFOLIO_LOCKED
     */
    PORTFOLIO_LOCKED((byte) 15),

    /**
     * post-only order would have crossed
     */
    POST_ONLY((byte) 16),

    /**
     * instrument qtyTickSize changed and this order's quantity is not exactly representable under the new tick
     */
    QTY_TICK_SIZE_RESCALE((byte) 17),

    /**
     * Cancel reason null sentinel (SBE int8 INT8_MIN)
     */
    NO_VALUE((byte) -128);

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CancelReason(byte wire) {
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
    public static CancelReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
