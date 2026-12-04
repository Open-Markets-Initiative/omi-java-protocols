package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.dispatch;

import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.messages.application.FillsChannelEventMessage;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.messages.application.OrdersChannelEventMessage;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OrdersChannelEventMessage ordersChannelEventMessage = new OrdersChannelEventMessage();

    private final FillsChannelEventMessage fillsChannelEventMessage = new FillsChannelEventMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1100L) {
            ordersChannelEventMessage.wrap(buffer, offset, end);
            return ordersChannelEventMessage;
        }
        if (templateId == 1101L) {
            fillsChannelEventMessage.wrap(buffer, offset, end);
            return fillsChannelEventMessage;
        }
        return null;
    }
}
