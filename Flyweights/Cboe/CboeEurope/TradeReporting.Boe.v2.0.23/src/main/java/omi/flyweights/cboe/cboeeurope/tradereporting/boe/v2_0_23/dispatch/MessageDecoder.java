package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.dispatch;

import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.messages.application.LogoutMessage;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.messages.application.QuoteRejectV2Message;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.messages.application.QuoteStatusV2Message;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.messages.application.QuoteV2Message;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final QuoteV2Message quoteV2Message = new QuoteV2Message();

    private final QuoteStatusV2Message quoteStatusV2Message = new QuoteStatusV2Message();

    private final QuoteRejectV2Message quoteRejectV2Message = new QuoteRejectV2Message();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_23.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 61L) {
            quoteV2Message.wrap(buffer, offset, end);
            return quoteV2Message;
        }
        if (messageType == 63L) {
            quoteStatusV2Message.wrap(buffer, offset, end);
            return quoteStatusV2Message;
        }
        if (messageType == 64L) {
            quoteRejectV2Message.wrap(buffer, offset, end);
            return quoteRejectV2Message;
        }
        return null;
    }
}
