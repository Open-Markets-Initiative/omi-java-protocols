package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * Message ID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(5000, "EstablishMessage"),

    /**
     * EstablishmentAckMessage
     */
    ESTABLISHMENT_ACK_MESSAGE(5001, "EstablishmentAckMessage"),

    /**
     * EstablishmentRejectMessage
     */
    ESTABLISHMENT_REJECT_MESSAGE(5002, "EstablishmentRejectMessage"),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(5003, "TerminateMessage"),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(5004, "RetransmitRequestMessage"),

    /**
     * RetransmissionMessage
     */
    RETRANSMISSION_MESSAGE(5005, "RetransmissionMessage"),

    /**
     * SequenceMessage
     */
    SEQUENCE_MESSAGE(5006, "SequenceMessage"),

    /**
     * FloodRejectMessage
     */
    FLOOD_REJECT_MESSAGE(5007, "FloodRejectMessage"),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(5008, "SessionRejectMessage"),

    /**
     * BusinessMessageRejectMessage
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE(5009, "BusinessMessageRejectMessage"),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(6000, "NewOrderSingleMessage"),

    /**
     * NewOrderIcebergMessage
     */
    NEW_ORDER_ICEBERG_MESSAGE(6008, "NewOrderIcebergMessage"),

    /**
     * NewOrderIcebergXMessage
     */
    NEW_ORDER_ICEBERG_X_MESSAGE(6011, "NewOrderIcebergXMessage"),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(6006, "OrderCancelRequestMessage"),

    /**
     * OrderIcebergCancelRequestMessage
     */
    ORDER_ICEBERG_CANCEL_REQUEST_MESSAGE(6009, "OrderIcebergCancelRequestMessage"),

    /**
     * OrderReplaceRequestMessage
     */
    ORDER_REPLACE_REQUEST_MESSAGE(6007, "OrderReplaceRequestMessage"),

    /**
     * OrderIcebergReplaceRequestMessage
     */
    ORDER_ICEBERG_REPLACE_REQUEST_MESSAGE(6010, "OrderIcebergReplaceRequestMessage"),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(6004, "OrderMassCancelRequestMessage"),

    /**
     * OrderMassCancelByBFLimitRequestMessage
     */
    ORDER_MASS_CANCEL_BY_BF_LIMIT_REQUEST_MESSAGE(6005, "OrderMassCancelByBFLimitRequestMessage"),

    /**
     * NewOrderSingleResponseMessage
     */
    NEW_ORDER_SINGLE_RESPONSE_MESSAGE(7015, "NewOrderSingleResponseMessage"),

    /**
     * NewOrderIcebergResponseMessage
     */
    NEW_ORDER_ICEBERG_RESPONSE_MESSAGE(7016, "NewOrderIcebergResponseMessage"),

    /**
     * OrderCancelResponseMessage
     */
    ORDER_CANCEL_RESPONSE_MESSAGE(7017, "OrderCancelResponseMessage"),

    /**
     * OrderReplaceResponseMessage
     */
    ORDER_REPLACE_RESPONSE_MESSAGE(7018, "OrderReplaceResponseMessage"),

    /**
     * OrderMassCancelResponseMessage
     */
    ORDER_MASS_CANCEL_RESPONSE_MESSAGE(7007, "OrderMassCancelResponseMessage"),

    /**
     * ExecutionSingleReportMessage
     */
    EXECUTION_SINGLE_REPORT_MESSAGE(7019, "ExecutionSingleReportMessage"),

    /**
     * ExecutionMultilegReportMessage
     */
    EXECUTION_MULTILEG_REPORT_MESSAGE(7020, "ExecutionMultilegReportMessage"),

    /**
     * EmptyBookMessage
     */
    EMPTY_BOOK_MESSAGE(7010, "EmptyBookMessage"),

    /**
     * SystemEventMessage
     */
    SYSTEM_EVENT_MESSAGE(7014, "SystemEventMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 5000 -> Optional.of(ESTABLISH_MESSAGE);
            case 5001 -> Optional.of(ESTABLISHMENT_ACK_MESSAGE);
            case 5002 -> Optional.of(ESTABLISHMENT_REJECT_MESSAGE);
            case 5003 -> Optional.of(TERMINATE_MESSAGE);
            case 5004 -> Optional.of(RETRANSMIT_REQUEST_MESSAGE);
            case 5005 -> Optional.of(RETRANSMISSION_MESSAGE);
            case 5006 -> Optional.of(SEQUENCE_MESSAGE);
            case 5007 -> Optional.of(FLOOD_REJECT_MESSAGE);
            case 5008 -> Optional.of(SESSION_REJECT_MESSAGE);
            case 5009 -> Optional.of(BUSINESS_MESSAGE_REJECT_MESSAGE);
            case 6000 -> Optional.of(NEW_ORDER_SINGLE_MESSAGE);
            case 6008 -> Optional.of(NEW_ORDER_ICEBERG_MESSAGE);
            case 6011 -> Optional.of(NEW_ORDER_ICEBERG_X_MESSAGE);
            case 6006 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 6009 -> Optional.of(ORDER_ICEBERG_CANCEL_REQUEST_MESSAGE);
            case 6007 -> Optional.of(ORDER_REPLACE_REQUEST_MESSAGE);
            case 6010 -> Optional.of(ORDER_ICEBERG_REPLACE_REQUEST_MESSAGE);
            case 6004 -> Optional.of(ORDER_MASS_CANCEL_REQUEST_MESSAGE);
            case 6005 -> Optional.of(ORDER_MASS_CANCEL_BY_BF_LIMIT_REQUEST_MESSAGE);
            case 7015 -> Optional.of(NEW_ORDER_SINGLE_RESPONSE_MESSAGE);
            case 7016 -> Optional.of(NEW_ORDER_ICEBERG_RESPONSE_MESSAGE);
            case 7017 -> Optional.of(ORDER_CANCEL_RESPONSE_MESSAGE);
            case 7018 -> Optional.of(ORDER_REPLACE_RESPONSE_MESSAGE);
            case 7007 -> Optional.of(ORDER_MASS_CANCEL_RESPONSE_MESSAGE);
            case 7019 -> Optional.of(EXECUTION_SINGLE_REPORT_MESSAGE);
            case 7020 -> Optional.of(EXECUTION_MULTILEG_REPORT_MESSAGE);
            case 7010 -> Optional.of(EMPTY_BOOK_MESSAGE);
            case 7014 -> Optional.of(SYSTEM_EVENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
