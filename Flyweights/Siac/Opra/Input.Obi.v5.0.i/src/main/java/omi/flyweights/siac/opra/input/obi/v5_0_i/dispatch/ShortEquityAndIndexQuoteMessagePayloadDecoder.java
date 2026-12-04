package omi.flyweights.siac.opra.input.obi.v5_0_i.dispatch;

import omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application.ShortEquityAndIndexQuoteMessage;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Short Equity And Index Quote Message Payload selects by Short Equity And Index Quote Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ShortEquityAndIndexQuoteMessagePayloadDecoder {

    private final ShortEquityAndIndexQuoteMessage shortEquityAndIndexQuoteMessage = new ShortEquityAndIndexQuoteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ShortEquityAndIndexQuoteMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param shortEquityAndIndexQuoteMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.input.obi.v5_0_i.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char shortEquityAndIndexQuoteMessageType, DirectBuffer buffer, int offset, int end) {
        switch (shortEquityAndIndexQuoteMessageType) {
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
                shortEquityAndIndexQuoteMessage.wrap(buffer, offset, end);
                return shortEquityAndIndexQuoteMessage;
            default:
                return null;
        }
    }
}
