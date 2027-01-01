package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.dispatch;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.MassCancelRequestMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.NewOrderSingleMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.OrderCancelRequestMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final MassCancelRequestMessage massCancelRequestMessage = new MassCancelRequestMessage();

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
     * @throws omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 2L) {
            orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
            return orderCancelReplaceRequestMessage;
        }
        if (templateId == 3L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 4L) {
            massCancelRequestMessage.wrap(buffer, offset, end);
            return massCancelRequestMessage;
        }
        return null;
    }
}
