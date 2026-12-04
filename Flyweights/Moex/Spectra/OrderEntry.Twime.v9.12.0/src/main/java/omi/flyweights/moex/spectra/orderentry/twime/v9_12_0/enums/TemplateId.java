package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums;

/**
 * Message ID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(5000),

    /**
     * EstablishmentAckMessage
     */
    ESTABLISHMENT_ACK_MESSAGE(5001),

    /**
     * EstablishmentRejectMessage
     */
    ESTABLISHMENT_REJECT_MESSAGE(5002),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(5003),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(5004),

    /**
     * RetransmissionMessage
     */
    RETRANSMISSION_MESSAGE(5005),

    /**
     * SequenceMessage
     */
    SEQUENCE_MESSAGE(5006),

    /**
     * FloodRejectMessage
     */
    FLOOD_REJECT_MESSAGE(5007),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(5008),

    /**
     * BusinessMessageRejectMessage
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE(5009),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(6000),

    /**
     * NewOrderIcebergMessage
     */
    NEW_ORDER_ICEBERG_MESSAGE(6008),

    /**
     * NewOrderIcebergXMessage
     */
    NEW_ORDER_ICEBERG_X_MESSAGE(6011),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(6006),

    /**
     * OrderIcebergCancelRequestMessage
     */
    ORDER_ICEBERG_CANCEL_REQUEST_MESSAGE(6009),

    /**
     * OrderReplaceRequestMessage
     */
    ORDER_REPLACE_REQUEST_MESSAGE(6007),

    /**
     * OrderIcebergReplaceRequestMessage
     */
    ORDER_ICEBERG_REPLACE_REQUEST_MESSAGE(6010),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(6004),

    /**
     * OrderMassCancelByBFLimitRequestMessage
     */
    ORDER_MASS_CANCEL_BY_BF_LIMIT_REQUEST_MESSAGE(6005),

    /**
     * NewOrderSingleResponseMessage
     */
    NEW_ORDER_SINGLE_RESPONSE_MESSAGE(7015),

    /**
     * NewOrderIcebergResponseMessage
     */
    NEW_ORDER_ICEBERG_RESPONSE_MESSAGE(7016),

    /**
     * OrderCancelResponseMessage
     */
    ORDER_CANCEL_RESPONSE_MESSAGE(7017),

    /**
     * OrderReplaceResponseMessage
     */
    ORDER_REPLACE_RESPONSE_MESSAGE(7018),

    /**
     * OrderMassCancelResponseMessage
     */
    ORDER_MASS_CANCEL_RESPONSE_MESSAGE(7007),

    /**
     * ExecutionSingleReportMessage
     */
    EXECUTION_SINGLE_REPORT_MESSAGE(7019),

    /**
     * ExecutionMultilegReportMessage
     */
    EXECUTION_MULTILEG_REPORT_MESSAGE(7020),

    /**
     * EmptyBookMessage
     */
    EMPTY_BOOK_MESSAGE(7010),

    /**
     * SystemEventMessage
     */
    SYSTEM_EVENT_MESSAGE(7014);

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
