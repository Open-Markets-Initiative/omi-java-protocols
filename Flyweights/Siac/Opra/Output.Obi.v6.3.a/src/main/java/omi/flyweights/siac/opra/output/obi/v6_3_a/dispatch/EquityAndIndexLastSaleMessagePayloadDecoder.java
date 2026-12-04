package omi.flyweights.siac.opra.output.obi.v6_3_a.dispatch;

import omi.flyweights.siac.opra.output.obi.v6_3_a.messages.application.EquityAndIndexLastSaleMessage;
import omi.flyweights.siac.opra.output.obi.v6_3_a.types.Message;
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
     * @throws omi.flyweights.siac.opra.output.obi.v6_3_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char equityAndIndexLastSaleMessageType, DirectBuffer buffer, int offset, int end) {
        switch (equityAndIndexLastSaleMessageType) {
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
            case 'S':
            case 'a':
            case 'b':
            case 'c':
            case 'd':
            case 'e':
            case 'f':
            case 'g':
            case 'h':
            case 'i':
            case 'j':
            case 'k':
            case 'l':
            case 'm':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            case 's':
            case 't':
            case 'u':
            case 'v':
                equityAndIndexLastSaleMessage.wrap(buffer, offset, end);
                return equityAndIndexLastSaleMessage;
            default:
                return null;
        }
    }
}
