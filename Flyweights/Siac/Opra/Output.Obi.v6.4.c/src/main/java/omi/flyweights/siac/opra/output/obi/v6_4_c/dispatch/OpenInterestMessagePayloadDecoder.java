package omi.flyweights.siac.opra.output.obi.v6_4_c.dispatch;

import omi.flyweights.siac.opra.output.obi.v6_4_c.messages.application.OpenInterestMessage;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Open Interest Message Payload selects by Open Interest Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class OpenInterestMessagePayloadDecoder {

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public OpenInterestMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param openInterestMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.output.obi.v6_4_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char openInterestMessageType, DirectBuffer buffer, int offset, int end) {
        switch (openInterestMessageType) {
            case ' ':
                openInterestMessage.wrap(buffer, offset, end);
                return openInterestMessage;
            default:
                return null;
        }
    }
}
