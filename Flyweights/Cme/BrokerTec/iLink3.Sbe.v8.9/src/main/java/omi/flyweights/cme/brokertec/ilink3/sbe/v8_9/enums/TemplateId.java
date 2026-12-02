package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Defines the TemplateId values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Negotiate
     */
    NEGOTIATE(500),

    /**
     * NegotiationResponse
     */
    NEGOTIATION_RESPONSE(501),

    /**
     * NegotiationReject
     */
    NEGOTIATION_REJECT(502),

    /**
     * Establish
     */
    ESTABLISH(503),

    /**
     * EstablishmentAck
     */
    ESTABLISHMENT_ACK(504),

    /**
     * EstablishmentReject
     */
    ESTABLISHMENT_REJECT(505),

    /**
     * Sequence
     */
    SEQUENCE(506),

    /**
     * Terminate
     */
    TERMINATE(507),

    /**
     * RetransmitRequest
     */
    RETRANSMIT_REQUEST(508),

    /**
     * Retransmission
     */
    RETRANSMISSION(509),

    /**
     * RetransmitReject
     */
    RETRANSMIT_REJECT(510),

    /**
     * NotApplied
     */
    NOT_APPLIED(513),

    /**
     * NewOrderSingle
     */
    NEW_ORDER_SINGLE(514),

    /**
     * OrderCancelReplaceRequest
     */
    ORDER_CANCEL_REPLACE_REQUEST(515),

    /**
     * OrderCancelRequest
     */
    ORDER_CANCEL_REQUEST(516),

    /**
     * MassQuote
     */
    MASS_QUOTE(517),

    /**
     * PartyDetailsDefinitionRequest
     */
    PARTY_DETAILS_DEFINITION_REQUEST(518),

    /**
     * PartyDetailsDefinitionRequestAck
     */
    PARTY_DETAILS_DEFINITION_REQUEST_ACK(519),

    /**
     * BusinessReject
     */
    BUSINESS_REJECT(521),

    /**
     * ExecutionReportNew
     */
    EXECUTION_REPORT_NEW(522),

    /**
     * ExecutionReportReject
     */
    EXECUTION_REPORT_REJECT(523),

    /**
     * ExecutionReportElimination
     */
    EXECUTION_REPORT_ELIMINATION(524),

    /**
     * ExecutionReportTradeOutright
     */
    EXECUTION_REPORT_TRADE_OUTRIGHT(525),

    /**
     * ExecutionReportTradeSpread
     */
    EXECUTION_REPORT_TRADE_SPREAD(526),

    /**
     * ExecutionReportTradeSpreadLeg
     */
    EXECUTION_REPORT_TRADE_SPREAD_LEG(527),

    /**
     * QuoteCancel
     */
    QUOTE_CANCEL(528),

    /**
     * OrderMassActionRequest
     */
    ORDER_MASS_ACTION_REQUEST(529),

    /**
     * OrderMassStatusRequest
     */
    ORDER_MASS_STATUS_REQUEST(530),

    /**
     * ExecutionReportModify
     */
    EXECUTION_REPORT_MODIFY(531),

    /**
     * ExecutionReportStatus
     */
    EXECUTION_REPORT_STATUS(532),

    /**
     * OrderStatusRequest
     */
    ORDER_STATUS_REQUEST(533),

    /**
     * ExecutionReportCancel
     */
    EXECUTION_REPORT_CANCEL(534),

    /**
     * OrderCancelReject
     */
    ORDER_CANCEL_REJECT(535),

    /**
     * OrderCancelReplaceReject
     */
    ORDER_CANCEL_REPLACE_REJECT(536),

    /**
     * PartyDetailsListRequest
     */
    PARTY_DETAILS_LIST_REQUEST(537),

    /**
     * PartyDetailsListReport
     */
    PARTY_DETAILS_LIST_REPORT(538),

    /**
     * ExecutionAck
     */
    EXECUTION_ACK(539),

    /**
     * RequestForQuote
     */
    REQUEST_FOR_QUOTE(543),

    /**
     * NewOrderCross
     */
    NEW_ORDER_CROSS(544),

    /**
     * MassQuoteAck
     */
    MASS_QUOTE_ACK(545),

    /**
     * RequestForQuoteAck
     */
    REQUEST_FOR_QUOTE_ACK(546),

    /**
     * ExecutionReportTradeAddendumOutright
     */
    EXECUTION_REPORT_TRADE_ADDENDUM_OUTRIGHT(548),

    /**
     * ExecutionReportTradeAddendumSpread
     */
    EXECUTION_REPORT_TRADE_ADDENDUM_SPREAD(549),

    /**
     * ExecutionReportTradeAddendumSpreadLeg
     */
    EXECUTION_REPORT_TRADE_ADDENDUM_SPREAD_LEG(550),

    /**
     * SecurityDefinitionRequest
     */
    SECURITY_DEFINITION_REQUEST(560),

    /**
     * SecurityDefinitionResponse
     */
    SECURITY_DEFINITION_RESPONSE(561),

    /**
     * OrderMassActionReport
     */
    ORDER_MASS_ACTION_REPORT(562),

    /**
     * QuoteCancelAck
     */
    QUOTE_CANCEL_ACK(563),

    /**
     * ExecutionReportPendingCancel
     */
    EXECUTION_REPORT_PENDING_CANCEL(564),

    /**
     * ExecutionReportPendingReplace
     */
    EXECUTION_REPORT_PENDING_REPLACE(565),

    /**
     * RequestForCross
     */
    REQUEST_FOR_CROSS(566),

    /**
     * MassQuoteRequest
     */
    MASS_QUOTE_REQUEST(567),

    /**
     * QuoteCancelBySet
     */
    QUOTE_CANCEL_BY_SET(568),

    /**
     * QuoteCancelByGroup
     */
    QUOTE_CANCEL_BY_GROUP(569),

    /**
     * QuoteCancelByInstrument
     */
    QUOTE_CANCEL_BY_INSTRUMENT(570),

    /**
     * MassQuoteResponse
     */
    MASS_QUOTE_RESPONSE(571);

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
