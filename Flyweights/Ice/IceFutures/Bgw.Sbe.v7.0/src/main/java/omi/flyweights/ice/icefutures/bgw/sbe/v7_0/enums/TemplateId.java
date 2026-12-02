package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * SimpleOpenFramingHeaderMessage
     */
    SIMPLE_OPEN_FRAMING_HEADER_MESSAGE(0),

    /**
     * LogonRequestMessage
     */
    LOGON_REQUEST_MESSAGE(1),

    /**
     * LogonReportMessage
     */
    LOGON_REPORT_MESSAGE(101),

    /**
     * LogoutRequestMessage
     */
    LOGOUT_REQUEST_MESSAGE(13),

    /**
     * LogoutReportMessage
     */
    LOGOUT_REPORT_MESSAGE(113),

    /**
     * HeartBeatMessage
     */
    HEART_BEAT_MESSAGE(51),

    /**
     * ErrorMessage
     */
    ERROR_MESSAGE(114),

    /**
     * NewsMessage
     */
    NEWS_MESSAGE(116),

    /**
     * SecurityDefinitionReport_StrategyMessage
     */
    SECURITY_DEFINITION_REPORT_STRATEGY_MESSAGE(112),

    /**
     * SecurityDefinitionReportMessage
     */
    SECURITY_DEFINITION_REPORT_MESSAGE(115),

    /**
     * SecurityDefinitionRejectMessage
     */
    SECURITY_DEFINITION_REJECT_MESSAGE(155),

    /**
     * SecurityDefinitionRequestMessage
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE(15),

    /**
     * SecurityDefinitionReport_ProductMessage
     */
    SECURITY_DEFINITION_REPORT_PRODUCT_MESSAGE(154),

    /**
     * IPRequestMessage
     */
    IP_REQUEST_MESSAGE(2001),

    /**
     * IPReportMessage
     */
    IP_REPORT_MESSAGE(2002),

    /**
     * TraderLogonRequestMessage
     */
    TRADER_LOGON_REQUEST_MESSAGE(2),

    /**
     * TraderLogonReportMessage
     */
    TRADER_LOGON_REPORT_MESSAGE(102),

    /**
     * TraderLogoutRequestMessage
     */
    TRADER_LOGOUT_REQUEST_MESSAGE(3),

    /**
     * TraderLogoutReportMessage
     */
    TRADER_LOGOUT_REPORT_MESSAGE(103),

    /**
     * NewOrderRequestMessage
     */
    NEW_ORDER_REQUEST_MESSAGE(4),

    /**
     * CancelReplaceRequestMessage
     */
    CANCEL_REPLACE_REQUEST_MESSAGE(5),

    /**
     * CancelRequestMessage
     */
    CANCEL_REQUEST_MESSAGE(6),

    /**
     * QuoteRequestMessage
     */
    QUOTE_REQUEST_MESSAGE(7),

    /**
     * NewOrderCrossRequestMessage
     */
    NEW_ORDER_CROSS_REQUEST_MESSAGE(8),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(9),

    /**
     * MassQuoteRequestMessage
     */
    MASS_QUOTE_REQUEST_MESSAGE(10),

    /**
     * QuoteCancelRequestMessage
     */
    QUOTE_CANCEL_REQUEST_MESSAGE(11),

    /**
     * SecurityDefinitionRequest_CreateStrategyMessage
     */
    SECURITY_DEFINITION_REQUEST_CREATE_STRATEGY_MESSAGE(12),

    /**
     * SecurityDefinitionRequest_CreateFlexMessage
     */
    SECURITY_DEFINITION_REQUEST_CREATE_FLEX_MESSAGE(14),

    /**
     * ExecutionReport_NewMessage
     */
    EXECUTION_REPORT_NEW_MESSAGE(104),

    /**
     * ExecutionReport_ModifyMessage
     */
    EXECUTION_REPORT_MODIFY_MESSAGE(105),

    /**
     * ExecutionReport_CancelMessage
     */
    EXECUTION_REPORT_CANCEL_MESSAGE(106),

    /**
     * ExecutionReport_RejectMessage
     */
    EXECUTION_REPORT_REJECT_MESSAGE(151),

    /**
     * ExecutionReport_SnapshotMessage
     */
    EXECUTION_REPORT_SNAPSHOT_MESSAGE(152),

    /**
     * ExecutionReport_TradeMessage
     */
    EXECUTION_REPORT_TRADE_MESSAGE(153),

    /**
     * QuoteReportMessage
     */
    QUOTE_REPORT_MESSAGE(107),

    /**
     * NewOrderCrossReportMessage
     */
    NEW_ORDER_CROSS_REPORT_MESSAGE(108),

    /**
     * OrderMassCancelReportMessage
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE(109),

    /**
     * MassQuoteReportMessage
     */
    MASS_QUOTE_REPORT_MESSAGE(110),

    /**
     * ResendRequestMessage
     */
    RESEND_REQUEST_MESSAGE(16),

    /**
     * ResendReportMessage
     */
    RESEND_REPORT_MESSAGE(117),

    /**
     * SequenceResetMessage
     */
    SEQUENCE_RESET_MESSAGE(111);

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
