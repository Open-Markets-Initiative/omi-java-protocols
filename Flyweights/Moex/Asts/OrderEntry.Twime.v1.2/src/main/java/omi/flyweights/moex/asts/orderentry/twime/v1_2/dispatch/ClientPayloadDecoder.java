package omi.flyweights.moex.asts.orderentry.twime.v1_2.dispatch;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.EstablishMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.NewOrderSingleMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.OrderCancelRequestMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.OrderReplaceRequestMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.RetransmitRequestMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.SequenceMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.TerminateMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final EstablishMessage establishMessage = new EstablishMessage();

    private final ChangePasswordMessage changePasswordMessage = new ChangePasswordMessage();

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final OrderReplaceRequestMessage orderReplaceRequestMessage = new OrderReplaceRequestMessage();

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
     * @throws omi.flyweights.moex.asts.orderentry.twime.v1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 2L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 4L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 6L) {
            establishMessage.wrap(buffer, offset, end);
            return establishMessage;
        }
        if (templateId == 9L) {
            changePasswordMessage.wrap(buffer, offset, end);
            return changePasswordMessage;
        }
        if (templateId == 13L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 14L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 15L) {
            orderMassCancelRequestMessage.wrap(buffer, offset, end);
            return orderMassCancelRequestMessage;
        }
        if (templateId == 16L) {
            orderReplaceRequestMessage.wrap(buffer, offset, end);
            return orderReplaceRequestMessage;
        }
        return null;
    }
}
