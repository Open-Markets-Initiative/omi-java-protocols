package omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.dispatch;

import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.EndOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.ExtendedSecurityMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.ExtendedSecurityNoCusipMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.ExtendedTradeMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.InsideMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.InsideUpdateMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.MarketCloseMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.MarketOpenMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.QuoteMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.QuoteUpdateMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.ReferencePriceMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.ReferencePriceUpdateMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.SecurityMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.StartOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application.TradeMessage;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.Message;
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

    private final InsideMessage insideMessage = new InsideMessage();

    private final InsideUpdateMessage insideUpdateMessage = new InsideUpdateMessage();

    private final ReferencePriceMessage referencePriceMessage = new ReferencePriceMessage();

    private final ReferencePriceUpdateMessage referencePriceUpdateMessage = new ReferencePriceUpdateMessage();

    private final ExtendedSecurityMessage extendedSecurityMessage = new ExtendedSecurityMessage();

    private final ExtendedSecurityNoCusipMessage extendedSecurityNoCusipMessage = new ExtendedSecurityNoCusipMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final ExtendedTradeMessage extendedTradeMessage = new ExtendedTradeMessage();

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
     * @throws omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 3L) {
            insideMessage.wrap(buffer, offset, end);
            return insideMessage;
        }
        if (messageType == 4L) {
            insideUpdateMessage.wrap(buffer, offset, end);
            return insideUpdateMessage;
        }
        if (messageType == 7L) {
            referencePriceMessage.wrap(buffer, offset, end);
            return referencePriceMessage;
        }
        if (messageType == 8L) {
            referencePriceUpdateMessage.wrap(buffer, offset, end);
            return referencePriceUpdateMessage;
        }
        if (messageType == 15L) {
            extendedSecurityMessage.wrap(buffer, offset, end);
            return extendedSecurityMessage;
        }
        if (messageType == 16L) {
            extendedSecurityNoCusipMessage.wrap(buffer, offset, end);
            return extendedSecurityNoCusipMessage;
        }
        if (messageType == 17L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 18L) {
            extendedTradeMessage.wrap(buffer, offset, end);
            return extendedTradeMessage;
        }
        return null;
    }
}
