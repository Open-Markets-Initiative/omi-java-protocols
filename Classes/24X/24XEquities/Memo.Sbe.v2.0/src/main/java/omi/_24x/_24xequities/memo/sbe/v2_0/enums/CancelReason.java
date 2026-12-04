package omi._24x._24xequities.memo.sbe.v2_0.enums;

import java.util.Optional;

/**
 * CancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * Other
     */
    OTHER((short) 0, "Other"),

    /**
     * UserRequestedCancel
     */
    USER_REQUESTED_CANCEL((short) 1, "UserRequestedCancel"),

    /**
     * EndOfTrading
     */
    END_OF_TRADING((short) 4, "EndOfTrading"),

    /**
     * LimitUpLimitDown
     */
    LIMIT_UP_LIMIT_DOWN((short) 5, "LimitUpLimitDown"),

    /**
     * Halted
     */
    HALTED((short) 6, "Halted"),

    /**
     * ExchangeSupervisory
     */
    EXCHANGE_SUPERVISORY((short) 7, "ExchangeSupervisory"),

    /**
     * OrderExpired
     */
    ORDER_EXPIRED((short) 8, "OrderExpired"),

    /**
     * LockOrCrossBook
     */
    LOCK_OR_CROSS_BOOK((short) 9, "LockOrCrossBook"),

    /**
     * SelfTradePrevention
     */
    SELF_TRADE_PREVENTION((short) 10, "SelfTradePrevention"),

    /**
     * InsufficientQuotes
     */
    INSUFFICIENT_QUOTES((short) 11, "InsufficientQuotes"),

    /**
     * NonCompliantRegNmsPrice
     */
    NON_COMPLIANT_REG_NMS_PRICE((short) 12, "NonCompliantRegNmsPrice"),

    /**
     * ParticipantDisconnect
     */
    PARTICIPANT_DISCONNECT((short) 13, "ParticipantDisconnect"),

    /**
     * OrderNotBookable
     */
    ORDER_NOT_BOOKABLE((short) 14, "OrderNotBookable"),

    /**
     * TradeProtectionLimits
     */
    TRADE_PROTECTION_LIMITS((short) 15, "TradeProtectionLimits"),

    /**
     * UnableToRoute
     */
    UNABLE_TO_ROUTE((short) 16, "UnableToRoute"),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 17, "FirmDisabled"),

    /**
     * MPIDDisabled
     */
    MPID_DISABLED((short) 18, "MPIDDisabled"),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 19, "AccountDisabled"),

    /**
     * NotionalExposureRiskBreached
     */
    NOTIONAL_EXPOSURE_RISK_BREACHED((short) 20, "NotionalExposureRiskBreached"),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 21, "InvalidClOrdId"),

    /**
     * NoContraLiquidity
     */
    NO_CONTRA_LIQUIDITY((short) 22, "NoContraLiquidity"),

    /**
     * OutsideCollarPriceRange
     */
    OUTSIDE_COLLAR_PRICE_RANGE((short) 23, "OutsideCollarPriceRange"),

    /**
     * NonCompliantRegShoPrice
     */
    NON_COMPLIANT_REG_SHO_PRICE((short) 24, "NonCompliantRegShoPrice"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * CancelReason
     */
    NO_VALUE((short) 255, "CancelReason");

    private final short wire;

    private final String description;

    CancelReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<CancelReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(USER_REQUESTED_CANCEL);
            case 4 -> Optional.of(END_OF_TRADING);
            case 5 -> Optional.of(LIMIT_UP_LIMIT_DOWN);
            case 6 -> Optional.of(HALTED);
            case 7 -> Optional.of(EXCHANGE_SUPERVISORY);
            case 8 -> Optional.of(ORDER_EXPIRED);
            case 9 -> Optional.of(LOCK_OR_CROSS_BOOK);
            case 10 -> Optional.of(SELF_TRADE_PREVENTION);
            case 11 -> Optional.of(INSUFFICIENT_QUOTES);
            case 12 -> Optional.of(NON_COMPLIANT_REG_NMS_PRICE);
            case 13 -> Optional.of(PARTICIPANT_DISCONNECT);
            case 14 -> Optional.of(ORDER_NOT_BOOKABLE);
            case 15 -> Optional.of(TRADE_PROTECTION_LIMITS);
            case 16 -> Optional.of(UNABLE_TO_ROUTE);
            case 17 -> Optional.of(FIRM_DISABLED);
            case 18 -> Optional.of(MPID_DISABLED);
            case 19 -> Optional.of(ACCOUNT_DISABLED);
            case 20 -> Optional.of(NOTIONAL_EXPOSURE_RISK_BREACHED);
            case 21 -> Optional.of(INVALID_CL_ORD_ID);
            case 22 -> Optional.of(NO_CONTRA_LIQUIDITY);
            case 23 -> Optional.of(OUTSIDE_COLLAR_PRICE_RANGE);
            case 24 -> Optional.of(NON_COMPLIANT_REG_SHO_PRICE);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
