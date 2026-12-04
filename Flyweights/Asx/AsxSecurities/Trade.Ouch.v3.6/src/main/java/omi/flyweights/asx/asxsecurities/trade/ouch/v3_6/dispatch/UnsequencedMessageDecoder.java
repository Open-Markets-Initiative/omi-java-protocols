package omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.dispatch;

import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.CancelByOrderIdMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.CancelOrderMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.EnterOrderMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application.ReplaceOrderMessage;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final EnterOrderMessage enterOrderMessage = new EnterOrderMessage();

    private final ReplaceOrderMessage replaceOrderMessage = new ReplaceOrderMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final CancelByOrderIdMessage cancelByOrderIdMessage = new CancelByOrderIdMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param unsequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'O':
                enterOrderMessage.wrap(buffer, offset, end);
                return enterOrderMessage;
            case 'U':
                replaceOrderMessage.wrap(buffer, offset, end);
                return replaceOrderMessage;
            case 'X':
                cancelOrderMessage.wrap(buffer, offset, end);
                return cancelOrderMessage;
            case 'Y':
                cancelByOrderIdMessage.wrap(buffer, offset, end);
                return cancelByOrderIdMessage;
            default:
                return null;
        }
    }
}
