package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Reason code for order cancellation.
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
     * ExecutionPriceCollar
     */
    EXECUTION_PRICE_COLLAR((short) 5, "ExecutionPriceCollar"),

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
     * MatchTradePrevention
     */
    MATCH_TRADE_PREVENTION((short) 10, "MatchTradePrevention"),

    /**
     * ParticipantDisconnect
     */
    PARTICIPANT_DISCONNECT((short) 13, "ParticipantDisconnect"),

    /**
     * OrderNotBookable
     */
    ORDER_NOT_BOOKABLE((short) 14, "OrderNotBookable"),

    /**
     * UnableToRoute
     */
    UNABLE_TO_ROUTE((short) 16, "UnableToRoute"),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 17, "FirmDisabled"),

    /**
     * EFIDDisabled
     */
    EFID_DISABLED((short) 18, "EFIDDisabled"),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 19, "AccountDisabled"),

    /**
     * QuoteUpdateRejectedOrigQuoteCanceled
     */
    QUOTE_UPDATE_REJECTED_ORIG_QUOTE_CANCELED((short) 22, "QuoteUpdateRejectedOrigQuoteCanceled"),

    /**
     * ActiveRiskBreach
     */
    ACTIVE_RISK_BREACH((short) 23, "ActiveRiskBreach"),

    /**
     * ManualRiskBreach
     */
    MANUAL_RISK_BREACH((short) 24, "ManualRiskBreach"),

    /**
     * NumContractsExecutedExceedsThreshold
     */
    NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD((short) 25, "NumContractsExecutedExceedsThreshold"),

    /**
     * NotionalValueOfExecutionsExceedsThreshold
     */
    NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD((short) 26, "NotionalValueOfExecutionsExceedsThreshold"),

    /**
     * CountOfExecutionsExceedsThreshold
     */
    COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD((short) 27, "CountOfExecutionsExceedsThreshold"),

    /**
     * OutstandingPercentageThresholdExceeded
     */
    OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED((short) 28, "OutstandingPercentageThresholdExceeded"),

    /**
     * TripsThresholdExceeded
     */
    TRIPS_THRESHOLD_EXCEEDED((short) 29, "TripsThresholdExceeded"),

    /**
     * GrossNotionalValueExceedsThreshold
     */
    GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 30, "GrossNotionalValueExceedsThreshold"),

    /**
     * NetNotionalValueExceedsThreshold
     */
    NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 31, "NetNotionalValueExceedsThreshold"),

    /**
     * DuplicateOrderThresholdExceeded
     */
    DUPLICATE_ORDER_THRESHOLD_EXCEEDED((short) 32, "DuplicateOrderThresholdExceeded"),

    /**
     * OrderRateThresholdExceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED((short) 33, "OrderRateThresholdExceeded"),

    /**
     * MarketOrderGrossNotionalValueExceedsThreshold
     */
    MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 34, "MarketOrderGrossNotionalValueExceedsThreshold"),

    /**
     * MarketOrderNetNotionalValueExceedsThreshold
     */
    MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 35, "MarketOrderNetNotionalValueExceedsThreshold"),

    /**
     * MarketOrderNBBOWidthExceeded
     */
    MARKET_ORDER_NBBO_WIDTH_EXCEEDED((short) 36, "MarketOrderNBBOWidthExceeded"),

    /**
     * MarketOrderNoNationalBestBid
     */
    MARKET_ORDER_NO_NATIONAL_BEST_BID((short) 37, "MarketOrderNoNationalBestBid"),

    /**
     * MarketOrderNoNationalBestOffer
     */
    MARKET_ORDER_NO_NATIONAL_BEST_OFFER((short) 38, "MarketOrderNoNationalBestOffer"),

    /**
     * DrillThroughPriceExceeded
     */
    DRILL_THROUGH_PRICE_EXCEEDED((short) 39, "DrillThroughPriceExceeded"),

    /**
     * OrderWouldLockOrCross
     */
    ORDER_WOULD_LOCK_OR_CROSS((short) 40, "OrderWouldLockOrCross"),

    /**
     * MassCancelRequest
     */
    MASS_CANCEL_REQUEST((short) 41, "MassCancelRequest"),

    /**
     * LockedOrCrossedMarket
     */
    LOCKED_OR_CROSSED_MARKET((short) 42, "LockedOrCrossedMarket"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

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
            case 5 -> Optional.of(EXECUTION_PRICE_COLLAR);
            case 6 -> Optional.of(HALTED);
            case 7 -> Optional.of(EXCHANGE_SUPERVISORY);
            case 8 -> Optional.of(ORDER_EXPIRED);
            case 10 -> Optional.of(MATCH_TRADE_PREVENTION);
            case 13 -> Optional.of(PARTICIPANT_DISCONNECT);
            case 14 -> Optional.of(ORDER_NOT_BOOKABLE);
            case 16 -> Optional.of(UNABLE_TO_ROUTE);
            case 17 -> Optional.of(FIRM_DISABLED);
            case 18 -> Optional.of(EFID_DISABLED);
            case 19 -> Optional.of(ACCOUNT_DISABLED);
            case 22 -> Optional.of(QUOTE_UPDATE_REJECTED_ORIG_QUOTE_CANCELED);
            case 23 -> Optional.of(ACTIVE_RISK_BREACH);
            case 24 -> Optional.of(MANUAL_RISK_BREACH);
            case 25 -> Optional.of(NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD);
            case 26 -> Optional.of(NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD);
            case 27 -> Optional.of(COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD);
            case 28 -> Optional.of(OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED);
            case 29 -> Optional.of(TRIPS_THRESHOLD_EXCEEDED);
            case 30 -> Optional.of(GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 31 -> Optional.of(NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 32 -> Optional.of(DUPLICATE_ORDER_THRESHOLD_EXCEEDED);
            case 33 -> Optional.of(ORDER_RATE_THRESHOLD_EXCEEDED);
            case 34 -> Optional.of(MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 35 -> Optional.of(MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD);
            case 36 -> Optional.of(MARKET_ORDER_NBBO_WIDTH_EXCEEDED);
            case 37 -> Optional.of(MARKET_ORDER_NO_NATIONAL_BEST_BID);
            case 38 -> Optional.of(MARKET_ORDER_NO_NATIONAL_BEST_OFFER);
            case 39 -> Optional.of(DRILL_THROUGH_PRICE_EXCEEDED);
            case 40 -> Optional.of(ORDER_WOULD_LOCK_OR_CROSS);
            case 41 -> Optional.of(MASS_CANCEL_REQUEST);
            case 42 -> Optional.of(LOCKED_OR_CROSSED_MARKET);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
