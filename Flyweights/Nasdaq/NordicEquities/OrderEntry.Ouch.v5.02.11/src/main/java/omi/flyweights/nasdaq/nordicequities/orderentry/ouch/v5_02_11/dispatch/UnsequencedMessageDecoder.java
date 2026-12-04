package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.dispatch;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.CancelOrderMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.MmiNotificationRequestMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final MmiNotificationRequestMessage mmiNotificationRequestMessage = new MmiNotificationRequestMessage();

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
     * @throws omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'X':
                cancelOrderMessage.wrap(buffer, offset, end);
                return cancelOrderMessage;
            case 'M':
                mmiNotificationRequestMessage.wrap(buffer, offset, end);
                return mmiNotificationRequestMessage;
            default:
                return null;
        }
    }
}
