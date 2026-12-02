package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.dispatch;

import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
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
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 13L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        if (messageType == 15L) {
            refreshRequestMessage.wrap(buffer, offset, end);
            return refreshRequestMessage;
        }
        return null;
    }
}
