package omi.moex.spectra.orderentry.twime.v9_12_0.dispatch;

import java.util.Optional;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.BusinessMessageRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EmptyBookMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentAckMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionMultilegReportMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionSingleReportMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.FloodRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmissionMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SequenceMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SessionRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SystemEventMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.TerminateMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Message;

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
        if (templateId == 5001L) {
            message = new EstablishmentAckMessage();
        } else if (templateId == 5002L) {
            message = new EstablishmentRejectMessage();
        } else if (templateId == 5003L) {
            message = new TerminateMessage();
        } else if (templateId == 5005L) {
            message = new RetransmissionMessage();
        } else if (templateId == 5006L) {
            message = new SequenceMessage();
        } else if (templateId == 5007L) {
            message = new FloodRejectMessage();
        } else if (templateId == 5008L) {
            message = new SessionRejectMessage();
        } else if (templateId == 5009L) {
            message = new BusinessMessageRejectMessage();
        } else if (templateId == 7015L) {
            message = new NewOrderSingleResponseMessage();
        } else if (templateId == 7016L) {
            message = new NewOrderIcebergResponseMessage();
        } else if (templateId == 7017L) {
            message = new OrderCancelResponseMessage();
        } else if (templateId == 7018L) {
            message = new OrderReplaceResponseMessage();
        } else if (templateId == 7007L) {
            message = new OrderMassCancelResponseMessage();
        } else if (templateId == 7019L) {
            message = new ExecutionSingleReportMessage();
        } else if (templateId == 7020L) {
            message = new ExecutionMultilegReportMessage();
        } else if (templateId == 7010L) {
            message = new EmptyBookMessage();
        } else if (templateId == 7014L) {
            message = new SystemEventMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
