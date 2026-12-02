package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.dispatch;

import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.AddOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.AddOrderRefreshMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.AttributedAddOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.AttributedAddOrderRefreshMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.DeleteOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.ExecutionMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.ImbalanceMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.messages.application.ModifyOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final ExecutionMessage executionMessage = new ExecutionMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

    private final AddOrderRefreshMessage addOrderRefreshMessage = new AddOrderRefreshMessage();

    private final AttributedAddOrderMessage attributedAddOrderMessage = new AttributedAddOrderMessage();

    private final AttributedAddOrderRefreshMessage attributedAddOrderRefreshMessage = new AttributedAddOrderRefreshMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 100L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 101L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 102L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 103L) {
            executionMessage.wrap(buffer, offset, end);
            return executionMessage;
        }
        if (messageType == 105L) {
            imbalanceMessage.wrap(buffer, offset, end);
            return imbalanceMessage;
        }
        if (messageType == 106L) {
            addOrderRefreshMessage.wrap(buffer, offset, end);
            return addOrderRefreshMessage;
        }
        if (messageType == 107L) {
            attributedAddOrderMessage.wrap(buffer, offset, end);
            return attributedAddOrderMessage;
        }
        if (messageType == 108L) {
            attributedAddOrderRefreshMessage.wrap(buffer, offset, end);
            return attributedAddOrderRefreshMessage;
        }
        return null;
    }
}
