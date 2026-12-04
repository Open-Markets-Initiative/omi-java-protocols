package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.enums;

/**
 * RejectReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * Other
     */
    OTHER(0),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(1),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(2),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(3),

    /**
     * MissingTimePeriod
     */
    MISSING_TIME_PERIOD(4),

    /**
     * InvalidTimePeriod
     */
    INVALID_TIME_PERIOD(5),

    /**
     * MissingRiskGroupID
     */
    MISSING_RISK_GROUP_ID(6),

    /**
     * InvalidRiskGroupID
     */
    INVALID_RISK_GROUP_ID(7),

    /**
     * MissingUnderlier
     */
    MISSING_UNDERLIER(8),

    /**
     * InvalidUnderlier
     */
    INVALID_UNDERLIER(9),

    /**
     * MissingEFID
     */
    MISSING_EFID(10),

    /**
     * InvalidEFID
     */
    INVALID_EFID(11),

    /**
     * MissingThreshold
     */
    MISSING_THRESHOLD(12),

    /**
     * InvalidThreshold
     */
    INVALID_THRESHOLD(13),

    /**
     * MissingQuantity
     */
    MISSING_QUANTITY(14),

    /**
     * InvalidQuantity
     */
    INVALID_QUANTITY(15),

    /**
     * MissingBreachID
     */
    MISSING_BREACH_ID(16),

    /**
     * InvalidBreachID
     */
    INVALID_BREACH_ID(17),

    /**
     * MissingVolume
     */
    MISSING_VOLUME(18),

    /**
     * InvalidVolume
     */
    INVALID_VOLUME(19),

    /**
     * MissingPeriodInMilliSeconds
     */
    MISSING_PERIOD_IN_MILLI_SECONDS(20),

    /**
     * InvalidPeriodInMilliSeconds
     */
    INVALID_PERIOD_IN_MILLI_SECONDS(21),

    /**
     * MissingPriceInDollars
     */
    MISSING_PRICE_IN_DOLLARS(22),

    /**
     * InvalidPriceInDollars
     */
    INVALID_PRICE_IN_DOLLARS(23),

    /**
     * MissingTotalExecutions
     */
    MISSING_TOTAL_EXECUTIONS(24),

    /**
     * InvalidTotalExecutions
     */
    INVALID_TOTAL_EXECUTIONS(25),

    /**
     * MissingPercent
     */
    MISSING_PERCENT(26),

    /**
     * InvalidPercent
     */
    INVALID_PERCENT(27),

    /**
     * MissingCount
     */
    MISSING_COUNT(28),

    /**
     * InvalidCount
     */
    INVALID_COUNT(29),

    /**
     * MissingAllowISOOrders
     */
    MISSING_ALLOW_ISO_ORDERS(30),

    /**
     * InvalidAllowISOOrders
     */
    INVALID_ALLOW_ISO_ORDERS(31),

    /**
     * MissingAllowOrders
     */
    MISSING_ALLOW_ORDERS(32),

    /**
     * InvalidAllowOrders
     */
    INVALID_ALLOW_ORDERS(33),

    /**
     * MissingMaxNotionalInDollars
     */
    MISSING_MAX_NOTIONAL_IN_DOLLARS(34),

    /**
     * InvalidMaxNotionalInDollars
     */
    INVALID_MAX_NOTIONAL_IN_DOLLARS(35),

    /**
     * MissingMaxContracts
     */
    MISSING_MAX_CONTRACTS(36),

    /**
     * InvalidMaxContracts
     */
    INVALID_MAX_CONTRACTS(37),

    /**
     * OverConfirm
     */
    OVER_CONFIRM(38),

    /**
     * InvalidRiskCombination
     */
    INVALID_RISK_COMBINATION(39),

    /**
     * UnknownRiskRule
     */
    UNKNOWN_RISK_RULE(40),

    /**
     * MissingMaxDupOrders
     */
    MISSING_MAX_DUP_ORDERS(41),

    /**
     * InvalidMaxDupOrders
     */
    INVALID_MAX_DUP_ORDERS(42),

    /**
     * MissingMaxOrderMsgs
     */
    MISSING_MAX_ORDER_MSGS(43),

    /**
     * InvalidMaxOrderMsgs
     */
    INVALID_MAX_ORDER_MSGS(44),

    /**
     * BreachInProgress
     */
    BREACH_IN_PROGRESS(45),

    /**
     * NumberOfBreachesForbidClearing
     */
    NUMBER_OF_BREACHES_FORBID_CLEARING(46),

    /**
     * NoActiveBreaches
     */
    NO_ACTIVE_BREACHES(47),

    /**
     * MissingAllowMarketOrders
     */
    MISSING_ALLOW_MARKET_ORDERS(48),

    /**
     * InvalidAllowMarketOrders
     */
    INVALID_ALLOW_MARKET_ORDERS(49),

    /**
     * MissingRestricted
     */
    MISSING_RESTRICTED(50),

    /**
     * InvalidRestricted
     */
    INVALID_RESTRICTED(51),

    /**
     * MissingEFIDOrUnderlier
     */
    MISSING_EFID_OR_UNDERLIER(52),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED(100),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final RejectReason[] VALUES = values();

    private final int wire;

    RejectReason(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectReason get(int wire) {
        for (RejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
