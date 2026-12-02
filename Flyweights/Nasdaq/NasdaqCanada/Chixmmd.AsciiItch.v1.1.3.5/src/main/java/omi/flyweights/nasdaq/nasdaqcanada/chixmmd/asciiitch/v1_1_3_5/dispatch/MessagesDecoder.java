package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.dispatch;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.session.Heartbeat;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Messages selects by Message Count, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessagesDecoder {

    private final Heartbeat heartbeat = new Heartbeat();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessagesDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageCount the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageCount, DirectBuffer buffer, int offset, int end) {
        if (messageCount == 0L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        return null;
    }
}
