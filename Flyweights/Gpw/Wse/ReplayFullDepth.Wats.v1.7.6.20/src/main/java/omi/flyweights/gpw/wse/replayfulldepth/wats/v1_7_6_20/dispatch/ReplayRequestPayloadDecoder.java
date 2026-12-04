package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.dispatch;

import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application.ReplayRequest;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Replay Request Payload selects by Replay Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ReplayRequestPayloadDecoder {

    private final ReplayRequest replayRequest = new ReplayRequest();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ReplayRequestPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param replayMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long replayMessageType, DirectBuffer buffer, int offset, int end) {
        if (replayMessageType == 1L) {
            replayRequest.wrap(buffer, offset, end);
            return replayRequest;
        }
        return null;
    }
}
