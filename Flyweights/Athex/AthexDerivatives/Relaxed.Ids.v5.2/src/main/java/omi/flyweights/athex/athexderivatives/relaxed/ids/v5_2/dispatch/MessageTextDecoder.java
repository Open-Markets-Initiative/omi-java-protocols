package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.dispatch;

import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.messages.application.ApaPostTradeMessage;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.messages.application.ApaPreTradeMessage;
import omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Text selects by Message Category, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageTextDecoder {

    private final ApaPostTradeMessage apaPostTradeMessage = new ApaPostTradeMessage();

    private final ApaPreTradeMessage apaPreTradeMessage = new ApaPreTradeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageTextDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageCategory the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageCategory, DirectBuffer buffer, int offset, int end) {
        switch (messageCategory) {
            case 'U':
                apaPostTradeMessage.wrap(buffer, offset, end);
                return apaPostTradeMessage;
            case 'V':
                apaPreTradeMessage.wrap(buffer, offset, end);
                return apaPreTradeMessage;
            default:
                return null;
        }
    }
}
