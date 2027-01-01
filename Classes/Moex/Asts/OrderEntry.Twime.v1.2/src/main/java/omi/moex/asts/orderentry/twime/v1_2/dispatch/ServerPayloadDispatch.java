package omi.moex.asts.orderentry.twime.v1_2.dispatch;

import java.util.Optional;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.BusinessMessageRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordAckMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentAckMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ExecutionReportMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.RetransmissionMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.SequenceMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.SessionRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.TerminateMessage;
import omi.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Template Id.
 */
public final class ServerPayloadDispatch {

    private ServerPayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 1L) {
            message = new SequenceMessage();
        } else if (templateId == 3L) {
            message = new RetransmissionMessage();
        } else if (templateId == 4L) {
            message = new TerminateMessage();
        } else if (templateId == 5L) {
            message = new SessionRejectMessage();
        } else if (templateId == 7L) {
            message = new EstablishmentAckMessage();
        } else if (templateId == 8L) {
            message = new EstablishmentRejectMessage();
        } else if (templateId == 10L) {
            message = new ChangePasswordAckMessage();
        } else if (templateId == 11L) {
            message = new ChangePasswordRejectMessage();
        } else if (templateId == 12L) {
            message = new BusinessMessageRejectMessage();
        } else if (templateId == 17L) {
            message = new ExecutionReportMessage();
        } else if (templateId == 18L) {
            message = new OrderMassCancelReportMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
