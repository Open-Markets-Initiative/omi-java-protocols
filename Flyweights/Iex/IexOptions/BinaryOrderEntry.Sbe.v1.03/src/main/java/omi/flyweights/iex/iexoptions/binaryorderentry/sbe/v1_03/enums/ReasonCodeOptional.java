package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * reasonCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCodeOptional {

    /**
     * UnknownInstrumentIdentifier
     */
    UNKNOWN_INSTRUMENT_IDENTIFIER((short) 1),

    /**
     * InvalidOrdType
     */
    INVALID_ORD_TYPE((short) 2),

    /**
     * InvalidSide
     */
    INVALID_SIDE((short) 3),

    /**
     * InvalidTimeInForce
     */
    INVALID_TIME_IN_FORCE((short) 4),

    /**
     * InvalidOpenClose
     */
    INVALID_OPEN_CLOSE((short) 5),

    /**
     * InvalidCustomerOrFirm
     */
    INVALID_CUSTOMER_OR_FIRM((short) 6),

    /**
     * InvalidDisplayInst
     */
    INVALID_DISPLAY_INST((short) 7),

    /**
     * InvalidAttributedQuote
     */
    INVALID_ATTRIBUTED_QUOTE((short) 8),

    /**
     * InvalidExecInst
     */
    INVALID_EXEC_INST((short) 9),

    /**
     * InvalidCancelInsteadOfSlide
     */
    INVALID_CANCEL_INSTEAD_OF_SLIDE((short) 10),

    /**
     * InvalidOrderQty
     */
    INVALID_ORDER_QTY((short) 11),

    /**
     * ClosingOnly
     */
    CLOSING_ONLY((short) 12),

    /**
     * NotAppointed
     */
    NOT_APPOINTED((short) 13),

    /**
     * InvalidPrice
     */
    INVALID_PRICE((short) 14),

    /**
     * InvalidTagCombinationForMarketOrder
     */
    INVALID_TAG_COMBINATION_FOR_MARKET_ORDER((short) 15),

    /**
     * InvalidTagCombinationForIOC
     */
    INVALID_TAG_COMBINATION_FOR_IOC((short) 16),

    /**
     * InvalidAIQ
     */
    INVALID_AIQ((short) 17),

    /**
     * AIQCancelNewest
     */
    AIQ_CANCEL_NEWEST((short) 18),

    /**
     * AIQCancelOldest
     */
    AIQ_CANCEL_OLDEST((short) 19),

    /**
     * AIQCancelSmallest
     */
    AIQ_CANCEL_SMALLEST((short) 20),

    /**
     * AIQCancelBoth
     */
    AIQ_CANCEL_BOTH((short) 21),

    /**
     * NoOrderFound
     */
    NO_ORDER_FOUND((short) 22),

    /**
     * OrderInPendingState
     */
    ORDER_IN_PENDING_STATE((short) 23),

    /**
     * OrderTerminal
     */
    ORDER_TERMINAL((short) 24),

    /**
     * NoBid
     */
    NO_BID((short) 25),

    /**
     * NoOffer
     */
    NO_OFFER((short) 26),

    /**
     * OrderNotMarketable
     */
    ORDER_NOT_MARKETABLE((short) 27),

    /**
     * OrderWouldLockCross
     */
    ORDER_WOULD_LOCK_CROSS((short) 28),

    /**
     * InvalidQuoteCount
     */
    INVALID_QUOTE_COUNT((short) 29),

    /**
     * InconsistentUnderlying
     */
    INCONSISTENT_UNDERLYING((short) 30),

    /**
     * DuplicateQuote
     */
    DUPLICATE_QUOTE((short) 31),

    /**
     * InvalidQuoteType
     */
    INVALID_QUOTE_TYPE((short) 32),

    /**
     * InvalidBulkAction
     */
    INVALID_BULK_ACTION((short) 33),

    /**
     * InvalidBulkActionParameters
     */
    INVALID_BULK_ACTION_PARAMETERS((short) 34),

    /**
     * InvalidCustomGroupId
     */
    INVALID_CUSTOM_GROUP_ID((short) 35),

    /**
     * BlockedUnderlyingId
     */
    BLOCKED_UNDERLYING_ID((short) 36),

    /**
     * OrderWillBeCanceled
     */
    ORDER_WILL_BE_CANCELED((short) 37),

    /**
     * InvalidAckStyle
     */
    INVALID_ACK_STYLE((short) 38),

    /**
     * InvalidMPIDFilter
     */
    INVALID_MPID_FILTER((short) 39),

    /**
     * InvalidBlock
     */
    INVALID_BLOCK((short) 40),

    /**
     * InvalidRiskControl
     */
    INVALID_RISK_CONTROL((short) 41),

    /**
     * InvalidRiskActionType
     */
    INVALID_RISK_ACTION_TYPE((short) 42),

    /**
     * InvalidUnblockParameters
     */
    INVALID_UNBLOCK_PARAMETERS((short) 43),

    /**
     * InvalidClOrdId
     */
    INVALID_CL_ORD_ID((short) 44),

    /**
     * InvalidMarketParticipantId
     */
    INVALID_MARKET_PARTICIPANT_ID((short) 45),

    /**
     * InvalidNbboWidth
     */
    INVALID_NBBO_WIDTH((short) 46),

    /**
     * MissingClearingAccount
     */
    MISSING_CLEARING_ACCOUNT((short) 47),

    /**
     * InvalidClearingAccount
     */
    INVALID_CLEARING_ACCOUNT((short) 48),

    /**
     * InvalidAccount
     */
    INVALID_ACCOUNT((short) 49),

    /**
     * QuoteNotMarketable
     */
    QUOTE_NOT_MARKETABLE((short) 50),

    /**
     * ConstrainedByDrillThroughProtection
     */
    CONSTRAINED_BY_DRILL_THROUGH_PROTECTION((short) 51),

    /**
     * InvalidOptionalData
     */
    INVALID_OPTIONAL_DATA((short) 52),

    /**
     * DrillThroughProtectionCancel
     */
    DRILL_THROUGH_PROTECTION_CANCEL((short) 53),

    /**
     * RiskBreach
     */
    RISK_BREACH((short) 54),

    /**
     * InternalError
     */
    INTERNAL_ERROR((short) 55),

    /**
     * BlockedCustomGroupId
     */
    BLOCKED_CUSTOM_GROUP_ID((short) 56),

    /**
     * OrpReject
     */
    ORP_REJECT((short) 57),

    /**
     * QuoteNotFound
     */
    QUOTE_NOT_FOUND((short) 58),

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL((short) 59),

    /**
     * InvalidOrpRepriceCheck
     */
    INVALID_ORP_REPRICE_CHECK((short) 60),

    /**
     * ContraMMInterest
     */
    CONTRA_MM_INTEREST((short) 61),

    /**
     * MarketClosed
     */
    MARKET_CLOSED((short) 62),

    /**
     * MarketSuspended
     */
    MARKET_SUSPENDED((short) 63),

    /**
     * InvalidIOCForNonContinuous
     */
    INVALID_IOC_FOR_NON_CONTINUOUS((short) 64),

    /**
     * LimitUpLimitDown
     */
    LIMIT_UP_LIMIT_DOWN((short) 65),

    /**
     * InvalidRiskControlStatus
     */
    INVALID_RISK_CONTROL_STATUS((short) 66),

    /**
     * InvalidTimeLimit
     */
    INVALID_TIME_LIMIT((short) 67),

    /**
     * InvalidPercentageLimit
     */
    INVALID_PERCENTAGE_LIMIT((short) 68),

    /**
     * InvalidCountLimit
     */
    INVALID_COUNT_LIMIT((short) 69),

    /**
     * InvalidIOCAttribution
     */
    INVALID_IOC_ATTRIBUTION((short) 70),

    /**
     * CancelRemainingIOC
     */
    CANCEL_REMAINING_IOC((short) 71),

    /**
     * NoMarketForMarketOrder
     */
    NO_MARKET_FOR_MARKET_ORDER((short) 72),

    /**
     * GrmpBlock
     */
    GRMP_BLOCK((short) 73),

    /**
     * FullyFilled
     */
    FULLY_FILLED((short) 74),

    /**
     * InvalidAuctionId
     */
    INVALID_AUCTION_ID((short) 75),

    /**
     * InvalidResponseOrderQty
     */
    INVALID_RESPONSE_ORDER_QTY((short) 76),

    /**
     * SUMComplete
     */
    SUM_COMPLETE((short) 77),

    /**
     * LimitOrderPriceProtectionBreach
     */
    LIMIT_ORDER_PRICE_PROTECTION_BREACH((short) 78),

    /**
     * IntrinsicValueBreach
     */
    INTRINSIC_VALUE_BREACH((short) 79),

    /**
     * InvalidUnderlyingId
     */
    INVALID_UNDERLYING_ID((short) 80),

    /**
     * MarketHalt
     */
    MARKET_HALT((short) 81),

    /**
     * MarketOrderMaxNotionalBreach
     */
    MARKET_ORDER_MAX_NOTIONAL_BREACH((short) 82),

    /**
     * InvalidTargetPartyId
     */
    INVALID_TARGET_PARTY_ID((short) 83),

    /**
     * InvalidRoutingFirmId
     */
    INVALID_ROUTING_FIRM_ID((short) 84),

    /**
     * OpeningProcessCancel
     */
    OPENING_PROCESS_CANCEL((short) 85),

    /**
     * QuoteWouldLockCross
     */
    QUOTE_WOULD_LOCK_CROSS((short) 86),

    /**
     * InvalidClearingFirm
     */
    INVALID_CLEARING_FIRM((short) 87),

    /**
     * DuplicateClOrdId
     */
    DUPLICATE_CL_ORD_ID((short) 88),

    /**
     * InvalidOrigClOrdId
     */
    INVALID_ORIG_CL_ORD_ID((short) 89),

    /**
     * UnknownOrigClOrdId
     */
    UNKNOWN_ORIG_CL_ORD_ID((short) 90),

    /**
     * InvalidOnBehalfOfCompId
     */
    INVALID_ON_BEHALF_OF_COMP_ID((short) 91),

    /**
     * DisallowedMarketOrders
     */
    DISALLOWED_MARKET_ORDERS((short) 92),

    /**
     * DisallowedIsoIocOrders
     */
    DISALLOWED_ISO_IOC_ORDERS((short) 93),

    /**
     * DisallowedIsoDayOrders
     */
    DISALLOWED_ISO_DAY_ORDERS((short) 94),

    /**
     * RestrictedSymbol
     */
    RESTRICTED_SYMBOL((short) 95),

    /**
     * CancelOnDisconnect
     */
    CANCEL_ON_DISCONNECT((short) 96),

    /**
     * InvalidSendTime
     */
    INVALID_SEND_TIME((short) 97),

    /**
     * InvalidCustCapacityWeight
     */
    INVALID_CUST_CAPACITY_WEIGHT((short) 98),

    /**
     * MaxDuplicative
     */
    MAX_DUPLICATIVE((short) 99),

    /**
     * MPIDBlocked
     */
    MPID_BLOCKED((short) 100),

    /**
     * QuoteCanceled
     */
    QUOTE_CANCELED((short) 101),

    /**
     * InvalidCustomGroupIdCount
     */
    INVALID_CUSTOM_GROUP_ID_COUNT((short) 102),

    /**
     * GrmpTrip
     */
    GRMP_TRIP((short) 103),

    /**
     * MaxQtyExceeded
     */
    MAX_QTY_EXCEEDED((short) 104),

    /**
     * MaxNotionalExceeded
     */
    MAX_NOTIONAL_EXCEEDED((short) 105),

    /**
     * OccIdentifierNotConfigured
     */
    OCC_IDENTIFIER_NOT_CONFIGURED((short) 106),

    /**
     * ArbitrageBreach
     */
    ARBITRAGE_BREACH((short) 107),

    /**
     * ABRCBreach
     */
    ABRC_BREACH((short) 108),

    /**
     * AdminCancel
     */
    ADMIN_CANCEL((short) 109),

    /**
     * InvalidReserved
     */
    INVALID_RESERVED((short) 110),

    /**
     * NBBOFade
     */
    NBBO_FADE((short) 111),

    /**
     * LockedOrCrossedByAway
     */
    LOCKED_OR_CROSSED_BY_AWAY((short) 112),

    /**
     * SUMTimeout
     */
    SUM_TIMEOUT((short) 113),

    /**
     * PortalCancelExternal
     */
    PORTAL_CANCEL_EXTERNAL((short) 114),

    /**
     * PortalCancelInternal
     */
    PORTAL_CANCEL_INTERNAL((short) 115),

    /**
     * reasonCode
     */
    NO_VALUE((short) 255);

    private static final ReasonCodeOptional[] BY_WIRE = new ReasonCodeOptional[256];

    static {
        for (ReasonCodeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReasonCodeOptional(short wire) {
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
    public static ReasonCodeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
