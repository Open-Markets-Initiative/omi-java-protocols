package omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums;

/**
 * CancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * Other
     */
    OTHER((short) 0),

    /**
     * UserRequestedCancel
     */
    USER_REQUESTED_CANCEL((short) 1),

    /**
     * EndOfTrading
     */
    END_OF_TRADING((short) 4),

    /**
     * LimitUpLimitDown
     */
    LIMIT_UP_LIMIT_DOWN((short) 5),

    /**
     * Halted
     */
    HALTED((short) 6),

    /**
     * ExchangeSupervisory
     */
    EXCHANGE_SUPERVISORY((short) 7),

    /**
     * OrderExpired
     */
    ORDER_EXPIRED((short) 8),

    /**
     * LockOrCrossBook
     */
    LOCK_OR_CROSS_BOOK((short) 9),

    /**
     * SelfTradePrevention
     */
    SELF_TRADE_PREVENTION((short) 10),

    /**
     * InsufficientQuotes
     */
    INSUFFICIENT_QUOTES((short) 11),

    /**
     * NonCompliantRegNmsPrice
     */
    NON_COMPLIANT_REG_NMS_PRICE((short) 12),

    /**
     * ParticipantDisconnect
     */
    PARTICIPANT_DISCONNECT((short) 13),

    /**
     * OrderNotBookable
     */
    ORDER_NOT_BOOKABLE((short) 14),

    /**
     * TradeProtectionLimits
     */
    TRADE_PROTECTION_LIMITS((short) 15),

    /**
     * UnableToRoute
     */
    UNABLE_TO_ROUTE((short) 16),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 17),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 18),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 19),

    /**
     * NotionalExposureRiskBreached
     */
    NOTIONAL_EXPOSURE_RISK_BREACHED((short) 20),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 21),

    /**
     * NoContraLiquidity
     */
    NO_CONTRA_LIQUIDITY((short) 22),

    /**
     * OutsideCollarPriceRange
     */
    OUTSIDE_COLLAR_PRICE_RANGE((short) 23),

    /**
     * NonCompliantRegShoPrice
     */
    NON_COMPLIANT_REG_SHO_PRICE((short) 24),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * CancelReason
     */
    NO_VALUE((short) 255);

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelReason(short wire) {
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
    public static CancelReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
