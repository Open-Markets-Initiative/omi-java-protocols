package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRejectReason {

    /**
     * SYSTEM_ERROR
     */
    SYSTEM_ERROR((byte) 0),

    /**
     * INVALID_INSTRUMENT
     */
    INVALID_INSTRUMENT((byte) 1),

    /**
     * INVALID_FIELD
     */
    INVALID_FIELD((byte) 2),

    /**
     * INSUFFICIENT_MARGIN
     */
    INSUFFICIENT_MARGIN((byte) 3),

    /**
     * DUPLICATE_CLIENT_ORDER_ID
     */
    DUPLICATE_CLIENT_ORDER_ID((byte) 4),

    /**
     * INVALID_QUANTITY
     */
    INVALID_QUANTITY((byte) 5),

    /**
     * INVALID_PRICE
     */
    INVALID_PRICE((byte) 6),

    /**
     * NOT_ALLOWED_BY_MARKET_STATE
     */
    NOT_ALLOWED_BY_MARKET_STATE((byte) 7),

    /**
     * POST_ONLY
     */
    POST_ONLY((byte) 8),

    /**
     * exceeded max open orders for instrument/side
     */
    TOO_MANY_OPEN_ORDERS((byte) 9),

    /**
     * PERMISSION_ERROR
     */
    PERMISSION_ERROR((byte) 10),

    /**
     * PORTFOLIO_NOT_FOUND
     */
    PORTFOLIO_NOT_FOUND((byte) 11),

    /**
     * for replaces and eng responses
     */
    ORDER_NOT_FOUND((byte) 12),

    /**
     * MMP_NOT_CONFIGURED
     */
    MMP_NOT_CONFIGURED((byte) 13),

    /**
     * MMP_MAX_QUOTE_QTY_EXCEEDED
     */
    MMP_MAX_QUOTE_QTY_EXCEEDED((byte) 14),

    /**
     * MMP_GROUP_FROZEN
     */
    MMP_GROUP_FROZEN((byte) 15),

    /**
     * INVALID_MARGIN_MODE
     */
    INVALID_MARGIN_MODE((byte) 16),

    /**
     * Portfolio is in liquidation
     */
    IN_LIQUIDATION((byte) 17),

    /**
     * RISK_CHECK_TIMED_OUT
     */
    RISK_CHECK_TIMED_OUT((byte) 18),

    /**
     * TOO_MANY_PENDING_REPLACES
     */
    TOO_MANY_PENDING_REPLACES((byte) 19),

    /**
     * ICEBERG_NOT_ALLOWED
     */
    ICEBERG_NOT_ALLOWED((byte) 20),

    /**
     * Block trade error
     */
    INVALID_ALLOCATIONS((byte) 21),

    /**
     * price exceeds upper price band limit
     */
    PRICE_TOO_HIGH((byte) 22),

    /**
     * price exceeds lower price band limit
     */
    PRICE_TOO_LOW((byte) 23),

    /**
     * no price band or mark price available
     */
    PRICE_BAND_UNAVAILABLE((byte) 24),

    /**
     * gateway rate limit exceeded
     */
    RATE_LIMIT((byte) 25),

    /**
     * Portfolio is locked
     */
    PORTFOLIO_LOCKED((byte) 26),

    /**
     * future or options position size limit exceeded
     */
    POSITION_LIMIT_EXCEEDED((byte) 27),

    /**
     * open order aggregate size limit exceeded
     */
    ORDER_SIZE_LIMIT_EXCEEDED((byte) 28),

    /**
     * member has too many live speed-bumped orders
     */
    MEMBER_SPEED_BUMP_LIMIT_EXCEEDED((byte) 29),

    /**
     * MMP minimum freeze duration not yet elapsed
     */
    MMP_MIN_FREEZE_TIME_NOT_ELAPSED((byte) 30),

    /**
     * only cancel-only orders can be submitted
     */
    CANCEL_ONLY((byte) 31),

    /**
     * instrument not in portfolio whitelist
     */
    PORTFOLIO_INSTRUMENT_NOT_ALLOWED((byte) 32),

    /**
     * portfolio is MMP-only; only MMP orders and mass quotes are accepted
     */
    MMP_REQUIRED((byte) 33),

    /**
     * order or quote is in the speed bump queue and cannot be amended
     */
    SPEED_BUMPED((byte) 34);

    private static final OrderRejectReason[] BY_WIRE = new OrderRejectReason[256];

    static {
        for (OrderRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrderRejectReason(byte wire) {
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
    public static OrderRejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
