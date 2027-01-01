package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.dispatch;

import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.session.LoginAcceptedPacket;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.session.LoginRejectedPacket;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Server Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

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
     * @throws omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char serverPacketType, DirectBuffer buffer, int offset, int end) {
        switch (serverPacketType) {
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
