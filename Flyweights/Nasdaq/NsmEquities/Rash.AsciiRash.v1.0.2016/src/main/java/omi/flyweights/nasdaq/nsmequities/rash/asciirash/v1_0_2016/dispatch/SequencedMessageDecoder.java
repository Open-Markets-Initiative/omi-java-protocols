package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.dispatch;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.RejectedOrderMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            default:
                return null;
        }
    }
}
