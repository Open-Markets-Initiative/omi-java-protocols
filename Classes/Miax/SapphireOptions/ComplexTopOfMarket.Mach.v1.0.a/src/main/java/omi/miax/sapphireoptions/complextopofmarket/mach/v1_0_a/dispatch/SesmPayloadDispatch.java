package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.dispatch;

import java.util.Optional;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.ClientHeartbeat;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.GoodbyePacket;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LoginRequest;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LoginResponse;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.LogoutRequest;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.RetransmissionRequest;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.ServerHeartbeat;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.SesmEndOfSession;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.SynchronizationComplete;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.messages.session.TestPacket;
import omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Message;

/**
 * Selects the message a Sesm Payload branch holds by its Sesm Packet Type.
 *
 * <p>Messages it may select that this library does not decode: SequencedDataPacket, UnsequencedDataPacket.</p>
 */
public final class SesmPayloadDispatch {

    private SesmPayloadDispatch() {
    }

    /**
     * Decodes the message a Sesm Packet Type selects.
     *
     * @param sesmPacketType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sesmPacketType, byte[] data, int offset, int end) {
        Message message;
        if (sesmPacketType == 'L') {
            message = new LoginRequest();
        } else if (sesmPacketType == 'R') {
            message = new LoginResponse();
        } else if (sesmPacketType == 'C') {
            message = new SynchronizationComplete();
        } else if (sesmPacketType == 'A') {
            message = new RetransmissionRequest();
        } else if (sesmPacketType == 'X') {
            message = new LogoutRequest();
        } else if (sesmPacketType == 'G') {
            message = new GoodbyePacket();
        } else if (sesmPacketType == 'E') {
            message = new SesmEndOfSession();
        } else if (sesmPacketType == '0') {
            message = new ServerHeartbeat();
        } else if (sesmPacketType == '1') {
            message = new ClientHeartbeat();
        } else if (sesmPacketType == 'T') {
            message = new TestPacket();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
