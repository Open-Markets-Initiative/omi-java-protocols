package omi.memx.memxoptions.riskcontrol.sbe.v1_7.enums;

import java.util.Optional;

/**
 * RejectReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * Other
     */
    OTHER(0, "Other"),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(1, "MissingClOrdID"),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(2, "InvalidClOrdID"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(3, "DuplicateClOrdID"),

    /**
     * MissingTimePeriod
     */
    MISSING_TIME_PERIOD(4, "MissingTimePeriod"),

    /**
     * InvalidTimePeriod
     */
    INVALID_TIME_PERIOD(5, "InvalidTimePeriod"),

    /**
     * MissingRiskGroupID
     */
    MISSING_RISK_GROUP_ID(6, "MissingRiskGroupID"),

    /**
     * InvalidRiskGroupID
     */
    INVALID_RISK_GROUP_ID(7, "InvalidRiskGroupID"),

    /**
     * MissingUnderlier
     */
    MISSING_UNDERLIER(8, "MissingUnderlier"),

    /**
     * InvalidUnderlier
     */
    INVALID_UNDERLIER(9, "InvalidUnderlier"),

    /**
     * MissingEFID
     */
    MISSING_EFID(10, "MissingEFID"),

    /**
     * InvalidEFID
     */
    INVALID_EFID(11, "InvalidEFID"),

    /**
     * MissingThreshold
     */
    MISSING_THRESHOLD(12, "MissingThreshold"),

    /**
     * InvalidThreshold
     */
    INVALID_THRESHOLD(13, "InvalidThreshold"),

    /**
     * MissingQuantity
     */
    MISSING_QUANTITY(14, "MissingQuantity"),

    /**
     * InvalidQuantity
     */
    INVALID_QUANTITY(15, "InvalidQuantity"),

    /**
     * MissingBreachID
     */
    MISSING_BREACH_ID(16, "MissingBreachID"),

    /**
     * InvalidBreachID
     */
    INVALID_BREACH_ID(17, "InvalidBreachID"),

    /**
     * MissingVolume
     */
    MISSING_VOLUME(18, "MissingVolume"),

    /**
     * InvalidVolume
     */
    INVALID_VOLUME(19, "InvalidVolume"),

    /**
     * MissingPeriodInMilliSeconds
     */
    MISSING_PERIOD_IN_MILLI_SECONDS(20, "MissingPeriodInMilliSeconds"),

    /**
     * InvalidPeriodInMilliSeconds
     */
    INVALID_PERIOD_IN_MILLI_SECONDS(21, "InvalidPeriodInMilliSeconds"),

    /**
     * MissingPriceInDollars
     */
    MISSING_PRICE_IN_DOLLARS(22, "MissingPriceInDollars"),

    /**
     * InvalidPriceInDollars
     */
    INVALID_PRICE_IN_DOLLARS(23, "InvalidPriceInDollars"),

    /**
     * MissingTotalExecutions
     */
    MISSING_TOTAL_EXECUTIONS(24, "MissingTotalExecutions"),

    /**
     * InvalidTotalExecutions
     */
    INVALID_TOTAL_EXECUTIONS(25, "InvalidTotalExecutions"),

    /**
     * MissingPercent
     */
    MISSING_PERCENT(26, "MissingPercent"),

    /**
     * InvalidPercent
     */
    INVALID_PERCENT(27, "InvalidPercent"),

    /**
     * MissingCount
     */
    MISSING_COUNT(28, "MissingCount"),

    /**
     * InvalidCount
     */
    INVALID_COUNT(29, "InvalidCount"),

    /**
     * MissingAllowISOOrders
     */
    MISSING_ALLOW_ISO_ORDERS(30, "MissingAllowISOOrders"),

    /**
     * InvalidAllowISOOrders
     */
    INVALID_ALLOW_ISO_ORDERS(31, "InvalidAllowISOOrders"),

    /**
     * MissingAllowOrders
     */
    MISSING_ALLOW_ORDERS(32, "MissingAllowOrders"),

    /**
     * InvalidAllowOrders
     */
    INVALID_ALLOW_ORDERS(33, "InvalidAllowOrders"),

    /**
     * MissingMaxNotionalInDollars
     */
    MISSING_MAX_NOTIONAL_IN_DOLLARS(34, "MissingMaxNotionalInDollars"),

    /**
     * InvalidMaxNotionalInDollars
     */
    INVALID_MAX_NOTIONAL_IN_DOLLARS(35, "InvalidMaxNotionalInDollars"),

    /**
     * MissingMaxContracts
     */
    MISSING_MAX_CONTRACTS(36, "MissingMaxContracts"),

    /**
     * InvalidMaxContracts
     */
    INVALID_MAX_CONTRACTS(37, "InvalidMaxContracts"),

    /**
     * OverConfirm
     */
    OVER_CONFIRM(38, "OverConfirm"),

    /**
     * InvalidRiskCombination
     */
    INVALID_RISK_COMBINATION(39, "InvalidRiskCombination"),

    /**
     * UnknownRiskRule
     */
    UNKNOWN_RISK_RULE(40, "UnknownRiskRule"),

    /**
     * MissingMaxDupOrders
     */
    MISSING_MAX_DUP_ORDERS(41, "MissingMaxDupOrders"),

    /**
     * InvalidMaxDupOrders
     */
    INVALID_MAX_DUP_ORDERS(42, "InvalidMaxDupOrders"),

    /**
     * MissingMaxOrderMsgs
     */
    MISSING_MAX_ORDER_MSGS(43, "MissingMaxOrderMsgs"),

    /**
     * InvalidMaxOrderMsgs
     */
    INVALID_MAX_ORDER_MSGS(44, "InvalidMaxOrderMsgs"),

    /**
     * BreachInProgress
     */
    BREACH_IN_PROGRESS(45, "BreachInProgress"),

    /**
     * NumberOfBreachesForbidClearing
     */
    NUMBER_OF_BREACHES_FORBID_CLEARING(46, "NumberOfBreachesForbidClearing"),

    /**
     * NoActiveBreaches
     */
    NO_ACTIVE_BREACHES(47, "NoActiveBreaches"),

    /**
     * MissingAllowMarketOrders
     */
    MISSING_ALLOW_MARKET_ORDERS(48, "MissingAllowMarketOrders"),

    /**
     * InvalidAllowMarketOrders
     */
    INVALID_ALLOW_MARKET_ORDERS(49, "InvalidAllowMarketOrders"),

    /**
     * MissingRestricted
     */
    MISSING_RESTRICTED(50, "MissingRestricted"),

    /**
     * InvalidRestricted
     */
    INVALID_RESTRICTED(51, "InvalidRestricted"),

    /**
     * MissingEFIDOrUnderlier
     */
    MISSING_EFID_OR_UNDERLIER(52, "MissingEFIDOrUnderlier"),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED(100, "ExchangeClosed"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    RejectReason(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<RejectReason> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(MISSING_CL_ORD_ID);
            case 2 -> Optional.of(INVALID_CL_ORD_ID);
            case 3 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 4 -> Optional.of(MISSING_TIME_PERIOD);
            case 5 -> Optional.of(INVALID_TIME_PERIOD);
            case 6 -> Optional.of(MISSING_RISK_GROUP_ID);
            case 7 -> Optional.of(INVALID_RISK_GROUP_ID);
            case 8 -> Optional.of(MISSING_UNDERLIER);
            case 9 -> Optional.of(INVALID_UNDERLIER);
            case 10 -> Optional.of(MISSING_EFID);
            case 11 -> Optional.of(INVALID_EFID);
            case 12 -> Optional.of(MISSING_THRESHOLD);
            case 13 -> Optional.of(INVALID_THRESHOLD);
            case 14 -> Optional.of(MISSING_QUANTITY);
            case 15 -> Optional.of(INVALID_QUANTITY);
            case 16 -> Optional.of(MISSING_BREACH_ID);
            case 17 -> Optional.of(INVALID_BREACH_ID);
            case 18 -> Optional.of(MISSING_VOLUME);
            case 19 -> Optional.of(INVALID_VOLUME);
            case 20 -> Optional.of(MISSING_PERIOD_IN_MILLI_SECONDS);
            case 21 -> Optional.of(INVALID_PERIOD_IN_MILLI_SECONDS);
            case 22 -> Optional.of(MISSING_PRICE_IN_DOLLARS);
            case 23 -> Optional.of(INVALID_PRICE_IN_DOLLARS);
            case 24 -> Optional.of(MISSING_TOTAL_EXECUTIONS);
            case 25 -> Optional.of(INVALID_TOTAL_EXECUTIONS);
            case 26 -> Optional.of(MISSING_PERCENT);
            case 27 -> Optional.of(INVALID_PERCENT);
            case 28 -> Optional.of(MISSING_COUNT);
            case 29 -> Optional.of(INVALID_COUNT);
            case 30 -> Optional.of(MISSING_ALLOW_ISO_ORDERS);
            case 31 -> Optional.of(INVALID_ALLOW_ISO_ORDERS);
            case 32 -> Optional.of(MISSING_ALLOW_ORDERS);
            case 33 -> Optional.of(INVALID_ALLOW_ORDERS);
            case 34 -> Optional.of(MISSING_MAX_NOTIONAL_IN_DOLLARS);
            case 35 -> Optional.of(INVALID_MAX_NOTIONAL_IN_DOLLARS);
            case 36 -> Optional.of(MISSING_MAX_CONTRACTS);
            case 37 -> Optional.of(INVALID_MAX_CONTRACTS);
            case 38 -> Optional.of(OVER_CONFIRM);
            case 39 -> Optional.of(INVALID_RISK_COMBINATION);
            case 40 -> Optional.of(UNKNOWN_RISK_RULE);
            case 41 -> Optional.of(MISSING_MAX_DUP_ORDERS);
            case 42 -> Optional.of(INVALID_MAX_DUP_ORDERS);
            case 43 -> Optional.of(MISSING_MAX_ORDER_MSGS);
            case 44 -> Optional.of(INVALID_MAX_ORDER_MSGS);
            case 45 -> Optional.of(BREACH_IN_PROGRESS);
            case 46 -> Optional.of(NUMBER_OF_BREACHES_FORBID_CLEARING);
            case 47 -> Optional.of(NO_ACTIVE_BREACHES);
            case 48 -> Optional.of(MISSING_ALLOW_MARKET_ORDERS);
            case 49 -> Optional.of(INVALID_ALLOW_MARKET_ORDERS);
            case 50 -> Optional.of(MISSING_RESTRICTED);
            case 51 -> Optional.of(INVALID_RESTRICTED);
            case 52 -> Optional.of(MISSING_EFID_OR_UNDERLIER);
            case 100 -> Optional.of(EXCHANGE_CLOSED);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
