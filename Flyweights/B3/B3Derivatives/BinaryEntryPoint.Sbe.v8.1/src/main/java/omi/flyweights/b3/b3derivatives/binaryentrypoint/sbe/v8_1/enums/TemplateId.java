package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * NegotiateMessage
     */
    NEGOTIATE_MESSAGE(1),

    /**
     * NegotiateResponseMessage
     */
    NEGOTIATE_RESPONSE_MESSAGE(2),

    /**
     * NegotiateRejectMessage
     */
    NEGOTIATE_REJECT_MESSAGE(3),

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(4),

    /**
     * EstablishAckMessage
     */
    ESTABLISH_ACK_MESSAGE(5),

    /**
     * EstablishRejectMessage
     */
    ESTABLISH_REJECT_MESSAGE(6),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(7),

    /**
     * NotAppliedMessage
     */
    NOT_APPLIED_MESSAGE(8),

    /**
     * SequenceMessage
     */
    SEQUENCE_MESSAGE(9),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(12),

    /**
     * RetransmissionMessage
     */
    RETRANSMISSION_MESSAGE(13),

    /**
     * RetransmitRejectMessage
     */
    RETRANSMIT_REJECT_MESSAGE(14),

    /**
     * SimpleNewOrderMessage
     */
    SIMPLE_NEW_ORDER_MESSAGE(100),

    /**
     * SimpleModifyOrderMessage
     */
    SIMPLE_MODIFY_ORDER_MESSAGE(101),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(102),

    /**
     * OrderCancelReplaceRequestMessage
     */
    ORDER_CANCEL_REPLACE_REQUEST_MESSAGE(104),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(105),

    /**
     * NewOrderCrossMessage
     */
    NEW_ORDER_CROSS_MESSAGE(106),

    /**
     * ExecutionReport_NewMessage
     */
    EXECUTION_REPORT_NEW_MESSAGE(200),

    /**
     * ExecutionReport_ModifyMessage
     */
    EXECUTION_REPORT_MODIFY_MESSAGE(201),

    /**
     * ExecutionReport_CancelMessage
     */
    EXECUTION_REPORT_CANCEL_MESSAGE(202),

    /**
     * ExecutionReport_TradeMessage
     */
    EXECUTION_REPORT_TRADE_MESSAGE(203),

    /**
     * ExecutionReport_RejectMessage
     */
    EXECUTION_REPORT_REJECT_MESSAGE(204),

    /**
     * ExecutionReport_ForwardMessage
     */
    EXECUTION_REPORT_FORWARD_MESSAGE(205),

    /**
     * BusinessMessageRejectMessage
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE(206),

    /**
     * SecurityDefinitionRequestMessage
     */
    SECURITY_DEFINITION_REQUEST_MESSAGE(300),

    /**
     * SecurityDefinitionResponseMessage
     */
    SECURITY_DEFINITION_RESPONSE_MESSAGE(301),

    /**
     * QuoteRequestMessage
     */
    QUOTE_REQUEST_MESSAGE(401),

    /**
     * QuoteStatusReportMessage
     */
    QUOTE_STATUS_REPORT_MESSAGE(402),

    /**
     * QuoteMessage
     */
    QUOTE_MESSAGE(403),

    /**
     * QuoteCancelMessage
     */
    QUOTE_CANCEL_MESSAGE(404),

    /**
     * QuoteRequestRejectMessage
     */
    QUOTE_REQUEST_REJECT_MESSAGE(405),

    /**
     * PositionMaintenanceCancelRequestMessage
     */
    POSITION_MAINTENANCE_CANCEL_REQUEST_MESSAGE(501),

    /**
     * PositionMaintenanceRequestMessage
     */
    POSITION_MAINTENANCE_REQUEST_MESSAGE(502),

    /**
     * PositionMaintenanceReportMessage
     */
    POSITION_MAINTENANCE_REPORT_MESSAGE(503),

    /**
     * AllocationInstructionMessage
     */
    ALLOCATION_INSTRUCTION_MESSAGE(601),

    /**
     * AllocationReportMessage
     */
    ALLOCATION_REPORT_MESSAGE(602),

    /**
     * OrderMassActionRequestMessage
     */
    ORDER_MASS_ACTION_REQUEST_MESSAGE(701),

    /**
     * OrderMassActionReportMessage
     */
    ORDER_MASS_ACTION_REPORT_MESSAGE(702);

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
