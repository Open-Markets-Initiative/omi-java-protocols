package omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.dispatch;

import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.messages.application.ReferencePriceFxSpot;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Datagram Body selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DatagramBodyDecoder {

    private final ReferencePriceFxSpot referencePriceFxSpot = new ReferencePriceFxSpot();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public DatagramBodyDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char msgType, DirectBuffer buffer, int offset, int end) {
        switch (msgType) {
            case '#':
                referencePriceFxSpot.wrap(buffer, offset, end);
                return referencePriceFxSpot;
            default:
                return null;
        }
    }
}
