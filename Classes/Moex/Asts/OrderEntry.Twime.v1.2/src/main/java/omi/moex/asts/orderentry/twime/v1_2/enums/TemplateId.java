package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * Message ID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * SequenceMessage
     */
    SEQUENCE_MESSAGE(1, "SequenceMessage"),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(2, "RetransmitRequestMessage"),

    /**
     * RetransmissionMessage
     */
    RETRANSMISSION_MESSAGE(3, "RetransmissionMessage"),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(4, "TerminateMessage"),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(5, "SessionRejectMessage"),

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(6, "EstablishMessage"),

    /**
     * EstablishmentAckMessage
     */
    ESTABLISHMENT_ACK_MESSAGE(7, "EstablishmentAckMessage"),

    /**
     * EstablishmentRejectMessage
     */
    ESTABLISHMENT_REJECT_MESSAGE(8, "EstablishmentRejectMessage"),

    /**
     * ChangePasswordMessage
     */
    CHANGE_PASSWORD_MESSAGE(9, "ChangePasswordMessage"),

    /**
     * ChangePasswordAckMessage
     */
    CHANGE_PASSWORD_ACK_MESSAGE(10, "ChangePasswordAckMessage"),

    /**
     * ChangePasswordRejectMessage
     */
    CHANGE_PASSWORD_REJECT_MESSAGE(11, "ChangePasswordRejectMessage"),

    /**
     * BusinessMessageRejectMessage
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE(12, "BusinessMessageRejectMessage"),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(13, "NewOrderSingleMessage"),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(14, "OrderCancelRequestMessage"),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(15, "OrderMassCancelRequestMessage"),

    /**
     * OrderReplaceRequestMessage
     */
    ORDER_REPLACE_REQUEST_MESSAGE(16, "OrderReplaceRequestMessage"),

    /**
     * ExecutionReportMessage
     */
    EXECUTION_REPORT_MESSAGE(17, "ExecutionReportMessage"),

    /**
     * OrderMassCancelReportMessage
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE(18, "OrderMassCancelReportMessage");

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
            case 1 -> Optional.of(SEQUENCE_MESSAGE);
            case 2 -> Optional.of(RETRANSMIT_REQUEST_MESSAGE);
            case 3 -> Optional.of(RETRANSMISSION_MESSAGE);
            case 4 -> Optional.of(TERMINATE_MESSAGE);
            case 5 -> Optional.of(SESSION_REJECT_MESSAGE);
            case 6 -> Optional.of(ESTABLISH_MESSAGE);
            case 7 -> Optional.of(ESTABLISHMENT_ACK_MESSAGE);
            case 8 -> Optional.of(ESTABLISHMENT_REJECT_MESSAGE);
            case 9 -> Optional.of(CHANGE_PASSWORD_MESSAGE);
            case 10 -> Optional.of(CHANGE_PASSWORD_ACK_MESSAGE);
            case 11 -> Optional.of(CHANGE_PASSWORD_REJECT_MESSAGE);
            case 12 -> Optional.of(BUSINESS_MESSAGE_REJECT_MESSAGE);
            case 13 -> Optional.of(NEW_ORDER_SINGLE_MESSAGE);
            case 14 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 15 -> Optional.of(ORDER_MASS_CANCEL_REQUEST_MESSAGE);
            case 16 -> Optional.of(ORDER_REPLACE_REQUEST_MESSAGE);
            case 17 -> Optional.of(EXECUTION_REPORT_MESSAGE);
            case 18 -> Optional.of(ORDER_MASS_CANCEL_REPORT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
