package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Reason code for order cancellation.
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
     * ExecutionPriceCollar
     */
    EXECUTION_PRICE_COLLAR((short) 5),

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
     * MatchTradePrevention
     */
    MATCH_TRADE_PREVENTION((short) 10),

    /**
     * ParticipantDisconnect
     */
    PARTICIPANT_DISCONNECT((short) 13),

    /**
     * OrderNotBookable
     */
    ORDER_NOT_BOOKABLE((short) 14),

    /**
     * UnableToRoute
     */
    UNABLE_TO_ROUTE((short) 16),

    /**
     * FirmDisabled
     */
    FIRM_DISABLED((short) 17),

    /**
     * EFIDDisabled
     */
    EFID_DISABLED((short) 18),

    /**
     * AccountDisabled
     */
    ACCOUNT_DISABLED((short) 19),

    /**
     * QuoteUpdateRejectedOrigQuoteCanceled
     */
    QUOTE_UPDATE_REJECTED_ORIG_QUOTE_CANCELED((short) 22),

    /**
     * ActiveRiskBreach
     */
    ACTIVE_RISK_BREACH((short) 23),

    /**
     * ManualRiskBreach
     */
    MANUAL_RISK_BREACH((short) 24),

    /**
     * NumContractsExecutedExceedsThreshold
     */
    NUM_CONTRACTS_EXECUTED_EXCEEDS_THRESHOLD((short) 25),

    /**
     * NotionalValueOfExecutionsExceedsThreshold
     */
    NOTIONAL_VALUE_OF_EXECUTIONS_EXCEEDS_THRESHOLD((short) 26),

    /**
     * CountOfExecutionsExceedsThreshold
     */
    COUNT_OF_EXECUTIONS_EXCEEDS_THRESHOLD((short) 27),

    /**
     * OutstandingPercentageThresholdExceeded
     */
    OUTSTANDING_PERCENTAGE_THRESHOLD_EXCEEDED((short) 28),

    /**
     * TripsThresholdExceeded
     */
    TRIPS_THRESHOLD_EXCEEDED((short) 29),

    /**
     * GrossNotionalValueExceedsThreshold
     */
    GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 30),

    /**
     * NetNotionalValueExceedsThreshold
     */
    NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 31),

    /**
     * DuplicateOrderThresholdExceeded
     */
    DUPLICATE_ORDER_THRESHOLD_EXCEEDED((short) 32),

    /**
     * OrderRateThresholdExceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED((short) 33),

    /**
     * MarketOrderGrossNotionalValueExceedsThreshold
     */
    MARKET_ORDER_GROSS_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 34),

    /**
     * MarketOrderNetNotionalValueExceedsThreshold
     */
    MARKET_ORDER_NET_NOTIONAL_VALUE_EXCEEDS_THRESHOLD((short) 35),

    /**
     * MarketOrderNBBOWidthExceeded
     */
    MARKET_ORDER_NBBO_WIDTH_EXCEEDED((short) 36),

    /**
     * MarketOrderNoNationalBestBid
     */
    MARKET_ORDER_NO_NATIONAL_BEST_BID((short) 37),

    /**
     * MarketOrderNoNationalBestOffer
     */
    MARKET_ORDER_NO_NATIONAL_BEST_OFFER((short) 38),

    /**
     * DrillThroughPriceExceeded
     */
    DRILL_THROUGH_PRICE_EXCEEDED((short) 39),

    /**
     * OrderWouldLockOrCross
     */
    ORDER_WOULD_LOCK_OR_CROSS((short) 40),

    /**
     * MassCancelRequest
     */
    MASS_CANCEL_REQUEST((short) 41),

    /**
     * LockedOrCrossedMarket
     */
    LOCKED_OR_CROSSED_MARKET((short) 42),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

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
