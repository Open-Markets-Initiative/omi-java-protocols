package omi.nasdaq.uqdf.output.utp.v4_1_a.dispatch;

import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v4_1_a.messages.application.FinraAdfMarketParticipantQuotationMessage;
import omi.nasdaq.uqdf.output.utp.v4_1_a.types.Message;

/**
 * Selects the message a Quote Message Payload branch holds by its Quote Message Type.
 *
 * <p>Messages it may select that this library does not decode: CombinedQuoteMessageShortFormMessage, CombinedQuoteMessageLongFormMessage, OddLotQuoteMessageShortFormMessage, OddLotQuoteMessageLongFormMessage.</p>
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
        if (quoteMessageType == 'M') {
            message = new FinraAdfMarketParticipantQuotationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
