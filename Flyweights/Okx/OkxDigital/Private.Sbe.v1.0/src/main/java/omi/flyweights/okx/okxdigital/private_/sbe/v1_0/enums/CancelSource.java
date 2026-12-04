package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * cancelSource
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CancelSource {

    /**
     * SYSTEM
     */
    SYSTEM((byte) 0),

    /**
     * USER
     */
    USER((byte) 1),

    /**
     * PRE_REDUCE_MARGIN
     */
    PRE_REDUCE_MARGIN((byte) 2),

    /**
     * RISK_CONTROL
     */
    RISK_CONTROL((byte) 3),

    /**
     * BORROW_CAP
     */
    BORROW_CAP((byte) 4),

    /**
     * ADL
     */
    ADL((byte) 6),

    /**
     * FUTURES_EXPIRY
     */
    FUTURES_EXPIRY((byte) 7),

    /**
     * FUNDING_FEE_BALANCE
     */
    FUNDING_FEE_BALANCE((byte) 9),

    /**
     * OPTION_EXPIRY
     */
    OPTION_EXPIRY((byte) 10),

    /**
     * FOK_INCOMPLETE
     */
    FOK_INCOMPLETE((byte) 13),

    /**
     * IOC_REMAINDER
     */
    IOC_REMAINDER((byte) 14),

    /**
     * PRICE_LIMIT
     */
    PRICE_LIMIT((byte) 15),

    /**
     * POSITION_MARKET_CLOSED
     */
    POSITION_MARKET_CLOSED((byte) 17),

    /**
     * CANCEL_ALL_AFTER
     */
    CANCEL_ALL_AFTER((byte) 20),

    /**
     * POSITION_FULLY_CLOSED
     */
    POSITION_FULLY_CLOSED((byte) 21),

    /**
     * BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY
     */
    BETTER_SAME_SIDE_CURRENT_REDUCE_ONLY((byte) 22),

    /**
     * BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY
     */
    BETTER_SAME_SIDE_EXISTING_REDUCE_ONLY((byte) 23),

    /**
     * SLIPPAGE_PROTECTION
     */
    SLIPPAGE_PROTECTION((byte) 27),

    /**
     * POST_ONLY_WOULD_TAKE
     */
    POST_ONLY_WOULD_TAKE((byte) 31),

    /**
     * STP
     */
    STP((byte) 32),

    /**
     * TAKER_MATCH_COUNT_LIMIT
     */
    TAKER_MATCH_COUNT_LIMIT((byte) 33),

    /**
     * LINKED_STOP_LOSS_TRIGGERED
     */
    LINKED_STOP_LOSS_TRIGGERED((byte) 36),

    /**
     * LINKED_STOP_LOSS_CANCELED
     */
    LINKED_STOP_LOSS_CANCELED((byte) 37),

    /**
     * MMP_CANCELED_BY_USER
     */
    MMP_CANCELED_BY_USER((byte) 38),

    /**
     * MMP_TRIGGERED
     */
    MMP_TRIGGERED((byte) 39),

    /**
     * CHASE_DISTANCE
     */
    CHASE_DISTANCE((byte) 42),

    /**
     * INDEX_PRICE_VALIDATION
     */
    INDEX_PRICE_VALIDATION((byte) 43),

    /**
     * AUTO_CONVERSION_BALANCE
     */
    AUTO_CONVERSION_BALANCE((byte) 44),

    /**
     * ELP_PRICE_VALIDATION
     */
    ELP_PRICE_VALIDATION((byte) 45),

    /**
     * DELTA_REDUCTION
     */
    DELTA_REDUCTION((byte) 46),

    /**
     * cancelSource
     */
    NO_VALUE((byte) -128);

    private static final CancelSource[] BY_WIRE = new CancelSource[256];

    static {
        for (CancelSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CancelSource(byte wire) {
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
    public static CancelSource get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
