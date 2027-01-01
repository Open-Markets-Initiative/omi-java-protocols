package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.dispatch;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.DebugPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.LoginAcceptedPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.session.LoginRejectedPacket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Server Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final DebugPacket debugPacket = new DebugPacket();

    private final LoginAcceptedPacket loginAcceptedPacket = new LoginAcceptedPacket();

    private final LoginRejectedPacket loginRejectedPacket = new LoginRejectedPacket();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param serverPacketType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char serverPacketType, DirectBuffer buffer, int offset, int end) {
        switch (serverPacketType) {
            case '+':
                debugPacket.wrap(buffer, offset, end);
                return debugPacket;
            case 'A':
                loginAcceptedPacket.wrap(buffer, offset, end);
                return loginAcceptedPacket;
            case 'J':
                loginRejectedPacket.wrap(buffer, offset, end);
                return loginRejectedPacket;
            default:
                return null;
        }
    }
}
