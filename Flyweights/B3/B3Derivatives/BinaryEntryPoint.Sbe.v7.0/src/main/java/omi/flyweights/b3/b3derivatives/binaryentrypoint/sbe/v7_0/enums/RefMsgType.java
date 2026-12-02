package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * refMsgType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RefMsgType {

    /**
     * Negotiate
     */
    NEGOTIATE((short) 0),

    /**
     * NegotiateResponse
     */
    NEGOTIATE_RESPONSE((short) 1),

    /**
     * NegotiateReject
     */
    NEGOTIATE_REJECT((short) 2),

    /**
     * Establish
     */
    ESTABLISH((short) 3),

    /**
     * EstablishAck
     */
    ESTABLISH_ACK((short) 4),

    /**
     * EstablishReject
     */
    ESTABLISH_REJECT((short) 5),

    /**
     * Terminate
     */
    TERMINATE((short) 6),

    /**
     * NotApplied
     */
    NOT_APPLIED((short) 9),

    /**
     * RetransmitRequest
     */
    RETRANSMIT_REQUEST((short) 10),

    /**
     * Retransmission
     */
    RETRANSMISSION((short) 11),

    /**
     * RetransmitReject
     */
    RETRANSMIT_REJECT((short) 12),

    /**
     * Sequence
     */
    SEQUENCE((short) 13),

    /**
     * BusinessMessageReject
     */
    BUSINESS_MESSAGE_REJECT((short) 14),

    /**
     * SimpleNewOrder
     */
    SIMPLE_NEW_ORDER((short) 15),

    /**
     * SimpleModifyOrder
     */
    SIMPLE_MODIFY_ORDER((short) 16),

    /**
     * NewOrderSingle
     */
    NEW_ORDER_SINGLE((short) 17),

    /**
     * OrderCancelReplaceRequest
     */
    ORDER_CANCEL_REPLACE_REQUEST((short) 18),

    /**
     * OrderCancelRequest
     */
    ORDER_CANCEL_REQUEST((short) 19),

    /**
     * NewOrderCross
     */
    NEW_ORDER_CROSS((short) 20),

    /**
     * ExecutionReport_New
     */
    EXECUTION_REPORT_NEW((short) 21),

    /**
     * ExecutionReport_Modify
     */
    EXECUTION_REPORT_MODIFY((short) 22),

    /**
     * ExecutionReport_Cancel
     */
    EXECUTION_REPORT_CANCEL((short) 23),

    /**
     * ExecutionReport_Trade
     */
    EXECUTION_REPORT_TRADE((short) 24),

    /**
     * ExecutionReport_Reject
     */
    EXECUTION_REPORT_REJECT((short) 25),

    /**
     * ExecutionReport_Forward
     */
    EXECUTION_REPORT_FORWARD((short) 26),

    /**
     * SecurityDefinitionRequest
     */
    SECURITY_DEFINITION_REQUEST((short) 27),

    /**
     * SecurityDefinitionResponse
     */
    SECURITY_DEFINITION_RESPONSE((short) 28),

    /**
     * OrderMassActionRequest
     */
    ORDER_MASS_ACTION_REQUEST((short) 29),

    /**
     * OrderMassActionReport
     */
    ORDER_MASS_ACTION_REPORT((short) 30),

    /**
     * QuoteRequest
     */
    QUOTE_REQUEST((short) 31),

    /**
     * QuoteStatusReport
     */
    QUOTE_STATUS_REPORT((short) 32),

    /**
     * Quote
     */
    QUOTE((short) 33),

    /**
     * QuoteCancel
     */
    QUOTE_CANCEL((short) 34),

    /**
     * QuoteRequestReject
     */
    QUOTE_REQUEST_REJECT((short) 35),

    /**
     * PositionMaintenanceCancelRequest
     */
    POSITION_MAINTENANCE_CANCEL_REQUEST((short) 36),

    /**
     * PositionMaintenanceRequest
     */
    POSITION_MAINTENANCE_REQUEST((short) 37),

    /**
     * PositionMaintenanceReport
     */
    POSITION_MAINTENANCE_REPORT((short) 38),

    /**
     * AllocationInstruction
     */
    ALLOCATION_INSTRUCTION((short) 39),

    /**
     * AllocationReport
     */
    ALLOCATION_REPORT((short) 40);

    private static final RefMsgType[] BY_WIRE = new RefMsgType[256];

    static {
        for (RefMsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RefMsgType(short wire) {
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
    public static RefMsgType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
