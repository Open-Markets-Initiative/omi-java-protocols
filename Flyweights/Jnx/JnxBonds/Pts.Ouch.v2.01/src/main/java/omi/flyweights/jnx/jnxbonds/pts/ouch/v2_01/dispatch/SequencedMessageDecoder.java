package omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.dispatch;

import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderAcceptedMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderAiqCanceledMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderCanceledMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderExecutedWithCounterPartyMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderRejectedMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.OrderReplacedMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.messages.application.SystemEventMessage;
import omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderAcceptedMessage orderAcceptedMessage = new OrderAcceptedMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final OrderCanceledMessage orderCanceledMessage = new OrderCanceledMessage();

    private final OrderAiqCanceledMessage orderAiqCanceledMessage = new OrderAiqCanceledMessage();

    private final OrderExecutedWithCounterPartyMessage orderExecutedWithCounterPartyMessage = new OrderExecutedWithCounterPartyMessage();

    private final OrderRejectedMessage orderRejectedMessage = new OrderRejectedMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.jnx.jnxbonds.pts.ouch.v2_01.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                orderAcceptedMessage.wrap(buffer, offset, end);
                return orderAcceptedMessage;
            case 'U':
                orderReplacedMessage.wrap(buffer, offset, end);
                return orderReplacedMessage;
            case 'C':
                orderCanceledMessage.wrap(buffer, offset, end);
                return orderCanceledMessage;
            case 'D':
                orderAiqCanceledMessage.wrap(buffer, offset, end);
                return orderAiqCanceledMessage;
            case 'E':
                orderExecutedWithCounterPartyMessage.wrap(buffer, offset, end);
                return orderExecutedWithCounterPartyMessage;
            case 'J':
                orderRejectedMessage.wrap(buffer, offset, end);
                return orderRejectedMessage;
            default:
                return null;
        }
    }
}
