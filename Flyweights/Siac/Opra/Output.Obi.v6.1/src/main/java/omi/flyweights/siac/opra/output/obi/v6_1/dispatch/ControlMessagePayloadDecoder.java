package omi.flyweights.siac.opra.output.obi.v6_1.dispatch;

import omi.flyweights.siac.opra.output.obi.v6_1.messages.application.ControlMessage;
import omi.flyweights.siac.opra.output.obi.v6_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Control Message Payload selects by Control Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ControlMessagePayloadDecoder {

    private final ControlMessage controlMessage = new ControlMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ControlMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param controlMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.output.obi.v6_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char controlMessageType, DirectBuffer buffer, int offset, int end) {
        switch (controlMessageType) {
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
            case 'P':
                controlMessage.wrap(buffer, offset, end);
                return controlMessage;
            default:
                return null;
        }
    }
}
