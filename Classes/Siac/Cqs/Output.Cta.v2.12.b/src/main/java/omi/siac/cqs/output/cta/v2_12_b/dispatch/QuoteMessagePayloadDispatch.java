package omi.siac.cqs.output.cta.v2_12_b.dispatch;

import java.util.Optional;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.AuctionStatusMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.OddLotExtendedQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.OddLotLongQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.OddLotShortQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.RoundLotFinraAdfQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.RoundLotLongQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.messages.application.RoundLotShortQuoteMessage;
import omi.siac.cqs.output.cta.v2_12_b.types.Message;

/**
 * Selects the message a Quote Message Payload branch holds by its Quote Message Type.
 */
public final class QuoteMessagePayloadDispatch {

    private QuoteMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Quote Message Type selects.
     *
     * @param quoteMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char quoteMessageType, byte[] data, int offset, int end) {
        Message message;
        if (quoteMessageType == 'A') {
            message = new AuctionStatusMessage();
        } else if (quoteMessageType == 'P') {
            message = new RoundLotShortQuoteMessage();
        } else if (quoteMessageType == 'K') {
            message = new RoundLotLongQuoteMessage();
        } else if (quoteMessageType == 'U') {
            message = new RoundLotFinraAdfQuoteMessage();
        } else if (quoteMessageType == 'R') {
            message = new OddLotShortQuoteMessage();
        } else if (quoteMessageType == 'M') {
            message = new OddLotLongQuoteMessage();
        } else if (quoteMessageType == 'T') {
            message = new OddLotExtendedQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
