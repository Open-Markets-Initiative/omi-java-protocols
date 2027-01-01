package omi.moex.asts.orderentry.twime.v1_2.dispatch;

import java.util.Optional;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.NewOrderSingleMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderCancelRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderReplaceRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.RetransmitRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.SequenceMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.TerminateMessage;
import omi.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Template Id.
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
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
        } else if (templateId == 2L) {
            message = new RetransmitRequestMessage();
        } else if (templateId == 4L) {
            message = new TerminateMessage();
        } else if (templateId == 6L) {
            message = new EstablishMessage();
        } else if (templateId == 9L) {
            message = new ChangePasswordMessage();
        } else if (templateId == 13L) {
            message = new NewOrderSingleMessage();
        } else if (templateId == 14L) {
            message = new OrderCancelRequestMessage();
        } else if (templateId == 15L) {
            message = new OrderMassCancelRequestMessage();
        } else if (templateId == 16L) {
            message = new OrderReplaceRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
