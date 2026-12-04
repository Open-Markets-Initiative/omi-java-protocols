package omi.flyweights.siac.opra.input.obi.v5_1_a.dispatch;

import omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application.LongEquityAndIndexQuoteMessage;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Long Equity And Index Quote Message Payload selects by Long Equity And Index Quote Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class LongEquityAndIndexQuoteMessagePayloadDecoder {

    private final LongEquityAndIndexQuoteMessage longEquityAndIndexQuoteMessage = new LongEquityAndIndexQuoteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public LongEquityAndIndexQuoteMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param longEquityAndIndexQuoteMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.input.obi.v5_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char longEquityAndIndexQuoteMessageType, DirectBuffer buffer, int offset, int end) {
        switch (longEquityAndIndexQuoteMessageType) {
            case ' ':
            case 'F':
            case 'I':
            case 'R':
            case 'T':
            case 'A':
            case 'B':
            case 'O':
            case 'C':
            case 'X':
            case 'Y':
                longEquityAndIndexQuoteMessage.wrap(buffer, offset, end);
                return longEquityAndIndexQuoteMessage;
            default:
                return null;
        }
    }
}
