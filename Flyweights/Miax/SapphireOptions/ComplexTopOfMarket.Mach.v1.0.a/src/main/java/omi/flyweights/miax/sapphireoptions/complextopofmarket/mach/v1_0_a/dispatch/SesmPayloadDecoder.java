package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.dispatch;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.GoodbyePacket;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LoginRequest;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LoginResponse;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LogoutRequest;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.RetransmissionRequest;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.TestPacket;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sesm Payload selects by Sesm Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SesmPayloadDecoder {

    private final LoginRequest loginRequest = new LoginRequest();

    private final LoginResponse loginResponse = new LoginResponse();

    private final RetransmissionRequest retransmissionRequest = new RetransmissionRequest();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final GoodbyePacket goodbyePacket = new GoodbyePacket();

    private final TestPacket testPacket = new TestPacket();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SesmPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sesmPacketType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sesmPacketType, DirectBuffer buffer, int offset, int end) {
        switch (sesmPacketType) {
            case 'L':
                loginRequest.wrap(buffer, offset, end);
                return loginRequest;
            case 'R':
                loginResponse.wrap(buffer, offset, end);
                return loginResponse;
            case 'A':
                retransmissionRequest.wrap(buffer, offset, end);
                return retransmissionRequest;
            case 'X':
                logoutRequest.wrap(buffer, offset, end);
                return logoutRequest;
            case 'G':
                goodbyePacket.wrap(buffer, offset, end);
                return goodbyePacket;
            case 'T':
                testPacket.wrap(buffer, offset, end);
                return testPacket;
            default:
                return null;
        }
    }
}
