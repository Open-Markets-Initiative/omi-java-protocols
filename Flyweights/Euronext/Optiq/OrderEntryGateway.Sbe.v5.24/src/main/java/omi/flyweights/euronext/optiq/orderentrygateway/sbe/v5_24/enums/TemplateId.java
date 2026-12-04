package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NewOrderMessage
     */
    NEW_ORDER_MESSAGE(1),

    /**
     * AckMessage
     */
    ACK_MESSAGE(3),

    /**
     * FillMessage
     */
    FILL_MESSAGE(4),

    /**
     * KillMessage
     */
    KILL_MESSAGE(5),

    /**
     * CancelReplaceMessage
     */
    CANCEL_REPLACE_MESSAGE(6),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(7),

    /**
     * QuotesMessage
     */
    QUOTES_MESSAGE(8),

    /**
     * QuoteAckMessage
     */
    QUOTE_ACK_MESSAGE(9),

    /**
     * QuoteRequestMessage
     */
    QUOTE_REQUEST_MESSAGE(10),

    /**
     * CancelRequestMessage
     */
    CANCEL_REQUEST_MESSAGE(12),

    /**
     * MassCancelMessage
     */
    MASS_CANCEL_MESSAGE(13),

    /**
     * MassCancelAckMessage
     */
    MASS_CANCEL_ACK_MESSAGE(14),

    /**
     * OpenOrderRequestMessage
     */
    OPEN_ORDER_REQUEST_MESSAGE(15),

    /**
     * OwnershipRequestAckMessage
     */
    OWNERSHIP_REQUEST_ACK_MESSAGE(17),

    /**
     * OwnershipRequestMessage
     */
    OWNERSHIP_REQUEST_MESSAGE(18),

    /**
     * TradeBustNotificationMessage
     */
    TRADE_BUST_NOTIFICATION_MESSAGE(19),

    /**
     * CollarBreachConfirmationMessage
     */
    COLLAR_BREACH_CONFIRMATION_MESSAGE(20),

    /**
     * PriceInputMessage
     */
    PRICE_INPUT_MESSAGE(28),

    /**
     * LiquidityProviderCommandMessage
     */
    LIQUIDITY_PROVIDER_COMMAND_MESSAGE(32),

    /**
     * AskForQuoteMessage
     */
    ASK_FOR_QUOTE_MESSAGE(33),

    /**
     * RequestForExecutionMessage
     */
    REQUEST_FOR_EXECUTION_MESSAGE(34),

    /**
     * RFQNotificationMessage
     */
    RFQ_NOTIFICATION_MESSAGE(35),

    /**
     * RFQMatchingStatusMessage
     */
    RFQ_MATCHING_STATUS_MESSAGE(36),

    /**
     * RFQLPMatchingStatusMessage
     */
    RFQLP_MATCHING_STATUS_MESSAGE(37),

    /**
     * UserNotificationMessage
     */
    USER_NOTIFICATION_MESSAGE(39),

    /**
     * MMSignInMessage
     */
    MM_SIGN_IN_MESSAGE(47),

    /**
     * MMSignInAckMessage
     */
    MM_SIGN_IN_ACK_MESSAGE(48),

    /**
     * InstrumentSynchronizationListMessage
     */
    INSTRUMENT_SYNCHRONIZATION_LIST_MESSAGE(50),

    /**
     * SynchronizationTimeMessage
     */
    SYNCHRONIZATION_TIME_MESSAGE(51),

    /**
     * SecurityDefinitionRequestMessage
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE(60),

    /**
     * SecurityDefinitionAckMessage
     */
    SECURITY_DEFINITION_ACK_MESSAGE(61),

    /**
     * MMProtectionRequestMessage
     */
    MM_PROTECTION_REQUEST_MESSAGE(62),

    /**
     * MMProtectionAckMessage
     */
    MM_PROTECTION_ACK_MESSAGE(63),

    /**
     * NewWholesaleOrderMessage
     */
    NEW_WHOLESALE_ORDER_MESSAGE(64),

    /**
     * WholesaleOrderAckMessage
     */
    WHOLESALE_ORDER_ACK_MESSAGE(65),

    /**
     * RequestForImpliedExecutionMessage
     */
    REQUEST_FOR_IMPLIED_EXECUTION_MESSAGE(66),

    /**
     * CrossOrderMessage
     */
    CROSS_ORDER_MESSAGE(67),

    /**
     * RFQAuditMessage
     */
    RFQ_AUDIT_MESSAGE(72),

    /**
     * WaveForLiquidityMessage
     */
    WAVE_FOR_LIQUIDITY_MESSAGE(73),

    /**
     * WaveForLiquidityNotificationMessage
     */
    WAVE_FOR_LIQUIDITY_NOTIFICATION_MESSAGE(74),

    /**
     * ClearBookMessage
     */
    CLEAR_BOOK_MESSAGE(75),

    /**
     * LogonMessage
     */
    LOGON_MESSAGE(100),

    /**
     * LogonAckMessage
     */
    LOGON_ACK_MESSAGE(101),

    /**
     * LogonRejectMessage
     */
    LOGON_REJECT_MESSAGE(102),

    /**
     * LogoutMessage
     */
    LOGOUT_MESSAGE(103),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(106),

    /**
     * TestRequestMessage
     */
    TEST_REQUEST_MESSAGE(107),

    /**
     * TechnicalRejectMessage
     */
    TECHNICAL_REJECT_MESSAGE(108),

    /**
     * DeclarationEntryMessage
     */
    DECLARATION_ENTRY_MESSAGE(40),

    /**
     * DeclarationEntryAckMessage
     */
    DECLARATION_ENTRY_ACK_MESSAGE(41),

    /**
     * DeclarationNoticeMessage
     */
    DECLARATION_NOTICE_MESSAGE(42),

    /**
     * DeclarationCancelAndRefusalMessage
     */
    DECLARATION_CANCEL_AND_REFUSAL_MESSAGE(43),

    /**
     * FundPriceInputMessage
     */
    FUND_PRICE_INPUT_MESSAGE(44),

    /**
     * FundPriceInputAckMessage
     */
    FUND_PRICE_INPUT_ACK_MESSAGE(45),

    /**
     * DeclarationEntryRejectMessage
     */
    DECLARATION_ENTRY_REJECT_MESSAGE(46);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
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
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
