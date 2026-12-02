package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.dispatch;

import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application.QuoteMessage;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application.RefreshQuoteMessage;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final RefreshQuoteMessage refreshQuoteMessage = new RefreshQuoteMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final QuoteMessage quoteMessage = new QuoteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (msgType == 5L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (msgType == 23L) {
            refreshQuoteMessage.wrap(buffer, offset, end);
            return refreshQuoteMessage;
        }
        if (msgType == 26L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (msgType == 141L) {
            quoteMessage.wrap(buffer, offset, end);
            return quoteMessage;
        }
        return null;
    }
}
