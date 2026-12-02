package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.dispatch;

import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        return null;
    }
}
