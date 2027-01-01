package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.dispatch;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.DebugPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.LoginRequestPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.UnsequencedDataPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Client Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final DebugPacket debugPacket = new DebugPacket();

    private final LoginRequestPacket loginRequestPacket = new LoginRequestPacket();

    private final UnsequencedDataPacket unsequencedDataPacket = new UnsequencedDataPacket();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param clientPacketType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char clientPacketType, DirectBuffer buffer, int offset, int end) {
        switch (clientPacketType) {
            case '+':
                debugPacket.wrap(buffer, offset, end);
                return debugPacket;
            case 'L':
                loginRequestPacket.wrap(buffer, offset, end);
                return loginRequestPacket;
            case 'U':
                unsequencedDataPacket.wrap(buffer, offset, end);
                return unsequencedDataPacket;
            default:
                return null;
        }
    }
}
