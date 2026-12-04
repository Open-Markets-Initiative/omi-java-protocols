package omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.dispatch;

import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.OrderAcceptedMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.OrderCancelledMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.OrderRejectedMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.OrderReplacedMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final OrderAcceptedMessage orderAcceptedMessage = new OrderAcceptedMessage();

    private final OrderRejectedMessage orderRejectedMessage = new OrderRejectedMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final OrderCancelledMessage orderCancelledMessage = new OrderCancelledMessage();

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
     * @throws omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'A':
                orderAcceptedMessage.wrap(buffer, offset, end);
                return orderAcceptedMessage;
            case 'J':
                orderRejectedMessage.wrap(buffer, offset, end);
                return orderRejectedMessage;
            case 'U':
                orderReplacedMessage.wrap(buffer, offset, end);
                return orderReplacedMessage;
            case 'C':
                orderCancelledMessage.wrap(buffer, offset, end);
                return orderCancelledMessage;
            default:
                return null;
        }
    }
}
