package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.dispatch;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergXMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergCancelRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergReplaceRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelByBfLimitRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmitRequestMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.SequenceMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.TerminateMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final EstablishMessage establishMessage = new EstablishMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final NewOrderIcebergMessage newOrderIcebergMessage = new NewOrderIcebergMessage();

    private final NewOrderIcebergXMessage newOrderIcebergXMessage = new NewOrderIcebergXMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderIcebergCancelRequestMessage orderIcebergCancelRequestMessage = new OrderIcebergCancelRequestMessage();

    private final OrderReplaceRequestMessage orderReplaceRequestMessage = new OrderReplaceRequestMessage();

    private final OrderIcebergReplaceRequestMessage orderIcebergReplaceRequestMessage = new OrderIcebergReplaceRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final OrderMassCancelByBfLimitRequestMessage orderMassCancelByBfLimitRequestMessage = new OrderMassCancelByBfLimitRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 5000L) {
            establishMessage.wrap(buffer, offset, end);
            return establishMessage;
        }
        if (templateId == 5003L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 5004L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 5006L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 6000L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 6008L) {
            newOrderIcebergMessage.wrap(buffer, offset, end);
            return newOrderIcebergMessage;
        }
        if (templateId == 6011L) {
            newOrderIcebergXMessage.wrap(buffer, offset, end);
            return newOrderIcebergXMessage;
        }
        if (templateId == 6006L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 6009L) {
            orderIcebergCancelRequestMessage.wrap(buffer, offset, end);
            return orderIcebergCancelRequestMessage;
        }
        if (templateId == 6007L) {
            orderReplaceRequestMessage.wrap(buffer, offset, end);
            return orderReplaceRequestMessage;
        }
        if (templateId == 6010L) {
            orderIcebergReplaceRequestMessage.wrap(buffer, offset, end);
            return orderIcebergReplaceRequestMessage;
        }
        if (templateId == 6004L) {
            orderMassCancelRequestMessage.wrap(buffer, offset, end);
            return orderMassCancelRequestMessage;
        }
        if (templateId == 6005L) {
            orderMassCancelByBfLimitRequestMessage.wrap(buffer, offset, end);
            return orderMassCancelByBfLimitRequestMessage;
        }
        return null;
    }
}
