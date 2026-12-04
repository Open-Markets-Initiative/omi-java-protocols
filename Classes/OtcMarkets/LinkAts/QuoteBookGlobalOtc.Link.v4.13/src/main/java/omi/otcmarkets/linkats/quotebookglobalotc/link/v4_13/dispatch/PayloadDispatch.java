package omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.dispatch;

import java.util.Optional;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.EndOfSpinMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalQuoteMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalQuoteUpdateMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.FractionalSecurityMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.MarketCloseMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.MarketOpenMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.QuoteMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.QuoteUpdateMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.SecurityMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.messages.application.StartOfSpinMessage;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 11L) {
            message = new StartOfSpinMessage();
        } else if (messageType == 12L) {
            message = new EndOfSpinMessage();
        } else if (messageType == 13L) {
            message = new MarketOpenMessage();
        } else if (messageType == 14L) {
            message = new MarketCloseMessage();
        } else if (messageType == 9L) {
            message = new SecurityMessage();
        } else if (messageType == 1L) {
            message = new QuoteMessage();
        } else if (messageType == 2L) {
            message = new QuoteUpdateMessage();
        } else if (messageType == 19L) {
            message = new FractionalQuoteMessage();
        } else if (messageType == 20L) {
            message = new FractionalQuoteUpdateMessage();
        } else if (messageType == 23L) {
            message = new FractionalSecurityMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
