package omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.dispatch;

import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.EndOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalQuoteMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalQuoteUpdateMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalSecurityMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.MarketCloseMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.MarketOpenMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.QuoteMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.QuoteUpdateMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.SecurityMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.StartOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StartOfSpinMessage startOfSpinMessage = new StartOfSpinMessage();

    private final EndOfSpinMessage endOfSpinMessage = new EndOfSpinMessage();

    private final MarketOpenMessage marketOpenMessage = new MarketOpenMessage();

    private final MarketCloseMessage marketCloseMessage = new MarketCloseMessage();

    private final SecurityMessage securityMessage = new SecurityMessage();

    private final QuoteMessage quoteMessage = new QuoteMessage();

    private final QuoteUpdateMessage quoteUpdateMessage = new QuoteUpdateMessage();

    private final FractionalQuoteMessage fractionalQuoteMessage = new FractionalQuoteMessage();

    private final FractionalQuoteUpdateMessage fractionalQuoteUpdateMessage = new FractionalQuoteUpdateMessage();

    private final FractionalSecurityMessage fractionalSecurityMessage = new FractionalSecurityMessage();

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
     * @throws omi.flyweights.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 11L) {
            startOfSpinMessage.wrap(buffer, offset, end);
            return startOfSpinMessage;
        }
        if (messageType == 12L) {
            endOfSpinMessage.wrap(buffer, offset, end);
            return endOfSpinMessage;
        }
        if (messageType == 13L) {
            marketOpenMessage.wrap(buffer, offset, end);
            return marketOpenMessage;
        }
        if (messageType == 14L) {
            marketCloseMessage.wrap(buffer, offset, end);
            return marketCloseMessage;
        }
        if (messageType == 9L) {
            securityMessage.wrap(buffer, offset, end);
            return securityMessage;
        }
        if (messageType == 1L) {
            quoteMessage.wrap(buffer, offset, end);
            return quoteMessage;
        }
        if (messageType == 2L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (messageType == 19L) {
            fractionalQuoteMessage.wrap(buffer, offset, end);
            return fractionalQuoteMessage;
        }
        if (messageType == 20L) {
            fractionalQuoteUpdateMessage.wrap(buffer, offset, end);
            return fractionalQuoteUpdateMessage;
        }
        if (messageType == 23L) {
            fractionalSecurityMessage.wrap(buffer, offset, end);
            return fractionalSecurityMessage;
        }
        return null;
    }
}
