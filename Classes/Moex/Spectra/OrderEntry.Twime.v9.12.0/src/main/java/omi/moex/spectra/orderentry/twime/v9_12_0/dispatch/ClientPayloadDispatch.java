package omi.moex.spectra.orderentry.twime.v9_12_0.dispatch;

import java.util.Optional;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergXMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergReplaceRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelByBfLimitRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmitRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SequenceMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.TerminateMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Message;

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
        if (templateId == 5000L) {
            message = new EstablishMessage();
        } else if (templateId == 5003L) {
            message = new TerminateMessage();
        } else if (templateId == 5004L) {
            message = new RetransmitRequestMessage();
        } else if (templateId == 5006L) {
            message = new SequenceMessage();
        } else if (templateId == 6000L) {
            message = new NewOrderSingleMessage();
        } else if (templateId == 6008L) {
            message = new NewOrderIcebergMessage();
        } else if (templateId == 6011L) {
            message = new NewOrderIcebergXMessage();
        } else if (templateId == 6006L) {
            message = new OrderCancelRequestMessage();
        } else if (templateId == 6009L) {
            message = new OrderIcebergCancelRequestMessage();
        } else if (templateId == 6007L) {
            message = new OrderReplaceRequestMessage();
        } else if (templateId == 6010L) {
            message = new OrderIcebergReplaceRequestMessage();
        } else if (templateId == 6004L) {
            message = new OrderMassCancelRequestMessage();
        } else if (templateId == 6005L) {
            message = new OrderMassCancelByBfLimitRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
