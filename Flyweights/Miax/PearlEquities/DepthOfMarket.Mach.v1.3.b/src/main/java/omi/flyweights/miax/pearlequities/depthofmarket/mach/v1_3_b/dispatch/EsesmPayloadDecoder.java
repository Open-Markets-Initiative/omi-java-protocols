package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.dispatch;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.GoodbyePacket;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.LoginRequest;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.LoginResponse;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.LogoutRequest;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.RetransmissionRequest;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.SynchronizationComplete;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.TestPacket;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.messages.session.TradingSessionUpdate;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Esesm Payload selects by Esesm Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class EsesmPayloadDecoder {

    private final LoginRequest loginRequest = new LoginRequest();

    private final LoginResponse loginResponse = new LoginResponse();

    private final SynchronizationComplete synchronizationComplete = new SynchronizationComplete();

    private final RetransmissionRequest retransmissionRequest = new RetransmissionRequest();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final GoodbyePacket goodbyePacket = new GoodbyePacket();

    private final TradingSessionUpdate tradingSessionUpdate = new TradingSessionUpdate();

    private final TestPacket testPacket = new TestPacket();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public EsesmPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param esesmPacketType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char esesmPacketType, DirectBuffer buffer, int offset, int end) {
        switch (esesmPacketType) {
            case 'l':
                loginRequest.wrap(buffer, offset, end);
                return loginRequest;
            case 'r':
                loginResponse.wrap(buffer, offset, end);
                return loginResponse;
            case 'c':
                synchronizationComplete.wrap(buffer, offset, end);
                return synchronizationComplete;
            case 'a':
                retransmissionRequest.wrap(buffer, offset, end);
                return retransmissionRequest;
            case 'X':
                logoutRequest.wrap(buffer, offset, end);
                return logoutRequest;
            case 'G':
                goodbyePacket.wrap(buffer, offset, end);
                return goodbyePacket;
            case 'u':
                tradingSessionUpdate.wrap(buffer, offset, end);
                return tradingSessionUpdate;
            case 'T':
                testPacket.wrap(buffer, offset, end);
                return testPacket;
            default:
                return null;
        }
    }
}
