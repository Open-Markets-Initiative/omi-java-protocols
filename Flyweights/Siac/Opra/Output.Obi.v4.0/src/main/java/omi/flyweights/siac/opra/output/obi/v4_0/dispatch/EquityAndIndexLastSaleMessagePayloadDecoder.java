package omi.flyweights.siac.opra.output.obi.v4_0.dispatch;

import omi.flyweights.siac.opra.output.obi.v4_0.messages.application.EquityAndIndexLastSaleMessage;
import omi.flyweights.siac.opra.output.obi.v4_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Equity And Index Last Sale Message Payload selects by Equity And Index Last Sale Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class EquityAndIndexLastSaleMessagePayloadDecoder {

    private final EquityAndIndexLastSaleMessage equityAndIndexLastSaleMessage = new EquityAndIndexLastSaleMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public EquityAndIndexLastSaleMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param equityAndIndexLastSaleMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.output.obi.v4_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char equityAndIndexLastSaleMessageType, DirectBuffer buffer, int offset, int end) {
        switch (equityAndIndexLastSaleMessageType) {
            case ' ':
            case 'A':
            case 'B':
            case 'C':
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'H':
            case 'I':
            case 'J':
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'S':
            case 'T':
            case 'X':
                equityAndIndexLastSaleMessage.wrap(buffer, offset, end);
                return equityAndIndexLastSaleMessage;
            default:
                return null;
        }
    }
}
