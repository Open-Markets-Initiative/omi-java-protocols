package omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.dispatch;

import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.messages.application.FinraAdfMarketParticipantQuotationMessage;
import omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Quote Message Payload selects by Quote Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class QuoteMessagePayloadDecoder {

    private final FinraAdfMarketParticipantQuotationMessage finraAdfMarketParticipantQuotationMessage = new FinraAdfMarketParticipantQuotationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public QuoteMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param quoteMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.uqdf.output.utp.v4_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char quoteMessageType, DirectBuffer buffer, int offset, int end) {
        switch (quoteMessageType) {
            case 'M':
                finraAdfMarketParticipantQuotationMessage.wrap(buffer, offset, end);
                return finraAdfMarketParticipantQuotationMessage;
            default:
                return null;
        }
    }
}
