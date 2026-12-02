package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * LoginRequestMessage
     */
    LOGIN_REQUEST_MESSAGE(1),

    /**
     * LoginResponseMessage
     */
    LOGIN_RESPONSE_MESSAGE(2),

    /**
     * GatewayHeartbeatMessage
     */
    GATEWAY_HEARTBEAT_MESSAGE(3),

    /**
     * ClientHeartbeatMessage
     */
    CLIENT_HEARTBEAT_MESSAGE(4),

    /**
     * LogoutRequestMessage
     */
    LOGOUT_REQUEST_MESSAGE(5),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(6),

    /**
     * SequencedMessageHeaderMessage
     */
    SEQUENCED_MESSAGE_HEADER_MESSAGE(7),

    /**
     * SubsessionJoinMessage
     */
    SUBSESSION_JOIN_MESSAGE(8),

    /**
     * SubsessionJoinResponseMessage
     */
    SUBSESSION_JOIN_RESPONSE_MESSAGE(9),

    /**
     * SubsessionLeaveMessage
     */
    SUBSESSION_LEAVE_MESSAGE(10),

    /**
     * SubsessionLeaveResponseMessage
     */
    SUBSESSION_LEAVE_RESPONSE_MESSAGE(11),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(1),

    /**
     * OrderCancelReplaceRequestMessage
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE(2),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(3),

    /**
     * NewBulkQuoteMessage
     */
    NEW_BULK_QUOTE_MESSAGE(4),

    /**
     * MassCancelRequestMessage
     */
    MASS_CANCEL_REQUEST_MESSAGE(5),

    /**
     * PurgeRequestMessage
     */
    PURGE_REQUEST_MESSAGE(6),

    /**
     * OrderAckMessage
     */
    ORDER_ACK_MESSAGE(101),

    /**
     * UnsolicitedModifyAckMessage
     */
    UNSOLICITED_MODIFY_ACK_MESSAGE(102),

    /**
     * OrderCancelAckMessage
     */
    ORDER_CANCEL_ACK_MESSAGE(103),

    /**
     * MassCancelAckMessage
     */
    MASS_CANCEL_ACK_MESSAGE(104),

    /**
     * BulkQuoteAckMessage
     */
    BULK_QUOTE_ACK_MESSAGE(105),

    /**
     * NewIocQuoteAckMessage
     */
    NEW_IOC_QUOTE_ACK_MESSAGE(106),

    /**
     * QuoteRestatedMessage
     */
    QUOTE_RESTATED_MESSAGE(107),

    /**
     * QuoteCanceledMessage
     */
    QUOTE_CANCELED_MESSAGE(108),

    /**
     * PurgeAckMessage
     */
    PURGE_ACK_MESSAGE(109),

    /**
     * ExecutionReportMessage
     */
    EXECUTION_REPORT_MESSAGE(110),

    /**
     * TradeBustCorrectMessage
     */
    TRADE_BUST_CORRECT_MESSAGE(111),

    /**
     * ApplicationLayerRejectMessage
     */
    APPLICATION_LAYER_REJECT_MESSAGE(112),

    /**
     * RiskLimitUpdateRequestMessage
     */
    RISK_LIMIT_UPDATE_REQUEST_MESSAGE(51),

    /**
     * RiskActionRequestMessage
     */
    RISK_ACTION_REQUEST_MESSAGE(52),

    /**
     * UnderlyingRefDataMessage
     */
    UNDERLYING_REF_DATA_MESSAGE(151),

    /**
     * InstrumentRefDataMessage
     */
    INSTRUMENT_REF_DATA_MESSAGE(152),

    /**
     * MPIDConfigurationAcknowledgementMessage
     */
    MPID_CONFIGURATION_ACKNOWLEDGEMENT_MESSAGE(153),

    /**
     * MarketMakerSymbolAppointmentMessage
     */
    MARKET_MAKER_SYMBOL_APPOINTMENT_MESSAGE(154),

    /**
     * SessionConfigurationAcknowledgementMessage
     */
    SESSION_CONFIGURATION_ACKNOWLEDGEMENT_MESSAGE(155),

    /**
     * RiskControlAcknowledgmentMessage
     */
    RISK_CONTROL_ACKNOWLEDGMENT_MESSAGE(156),

    /**
     * RiskControlAlertMessage
     */
    RISK_CONTROL_ALERT_MESSAGE(157);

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
