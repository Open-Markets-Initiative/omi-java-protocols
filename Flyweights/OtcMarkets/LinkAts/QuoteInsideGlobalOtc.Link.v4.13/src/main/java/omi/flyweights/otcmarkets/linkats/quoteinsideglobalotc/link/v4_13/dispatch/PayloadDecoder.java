package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.dispatch;

import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.EndOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.FractionalInsideMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.FractionalInsideUpdateMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.FractionalSecurityMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.InsideMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.InsideUpdateMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.MarketCloseMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.MarketOpenMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.SecurityMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.messages.application.StartOfSpinMessage;
import omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.Message;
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

    private final InsideMessage insideMessage = new InsideMessage();

    private final InsideUpdateMessage insideUpdateMessage = new InsideUpdateMessage();

    private final FractionalInsideMessage fractionalInsideMessage = new FractionalInsideMessage();

    private final FractionalInsideUpdateMessage fractionalInsideUpdateMessage = new FractionalInsideUpdateMessage();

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
     * @throws omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_13.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 3L) {
            insideMessage.wrap(buffer, offset, end);
            return insideMessage;
        }
        if (messageType == 4L) {
            insideUpdateMessage.wrap(buffer, offset, end);
            return insideUpdateMessage;
        }
        if (messageType == 21L) {
            fractionalInsideMessage.wrap(buffer, offset, end);
            return fractionalInsideMessage;
        }
        if (messageType == 22L) {
            fractionalInsideUpdateMessage.wrap(buffer, offset, end);
            return fractionalInsideUpdateMessage;
        }
        if (messageType == 23L) {
            fractionalSecurityMessage.wrap(buffer, offset, end);
            return fractionalSecurityMessage;
        }
        return null;
    }
}
