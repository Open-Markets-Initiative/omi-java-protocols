package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * Message ID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * SequenceMessage
     */
    SEQUENCE_MESSAGE(1),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(2),

    /**
     * RetransmissionMessage
     */
    RETRANSMISSION_MESSAGE(3),

    /**
     * TerminateMessage
     */
    TERMINATE_MESSAGE(4),

    /**
     * SessionRejectMessage
     */
    SESSION_REJECT_MESSAGE(5),

    /**
     * EstablishMessage
     */
    ESTABLISH_MESSAGE(6),

    /**
     * EstablishmentAckMessage
     */
    ESTABLISHMENT_ACK_MESSAGE(7),

    /**
     * EstablishmentRejectMessage
     */
    ESTABLISHMENT_REJECT_MESSAGE(8),

    /**
     * ChangePasswordMessage
     */
    CHANGE_PASSWORD_MESSAGE(9),

    /**
     * ChangePasswordAckMessage
     */
    CHANGE_PASSWORD_ACK_MESSAGE(10),

    /**
     * ChangePasswordRejectMessage
     */
    CHANGE_PASSWORD_REJECT_MESSAGE(11),

    /**
     * BusinessMessageRejectMessage
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE(12),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(13),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(14),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(15),

    /**
     * OrderReplaceRequestMessage
     */
    ORDER_REPLACE_REQUEST_MESSAGE(16),

    /**
     * ExecutionReportMessage
     */
    EXECUTION_REPORT_MESSAGE(17),

    /**
     * OrderMassCancelReportMessage
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE(18);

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
