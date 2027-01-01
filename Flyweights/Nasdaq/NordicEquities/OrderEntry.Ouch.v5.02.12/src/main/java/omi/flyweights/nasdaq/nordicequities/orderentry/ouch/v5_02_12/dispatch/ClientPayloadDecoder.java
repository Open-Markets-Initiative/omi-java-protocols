package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.dispatch;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.session.DebugPacket;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.session.LoginRequestPacket;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Message;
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
     * @throws omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char clientPacketType, DirectBuffer buffer, int offset, int end) {
        switch (clientPacketType) {
            case '+':
                debugPacket.wrap(buffer, offset, end);
                return debugPacket;
            case 'L':
                loginRequestPacket.wrap(buffer, offset, end);
                return loginRequestPacket;
            default:
                return null;
        }
    }
}
