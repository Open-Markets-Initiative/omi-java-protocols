package omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.dispatch;

import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.EndOfMessageMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.LoginRequestRetransmissionMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.LoginRequestSnapshotMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.LoginResultAcceptedMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.LoginResultRejectedMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.messages.application.MessageResponseMessage;
import omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Tcp Payload selects by Packet Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class TcpPayloadDecoder {

    private final LoginRequestRetransmissionMessage loginRequestRetransmissionMessage = new LoginRequestRetransmissionMessage();

    private final LoginRequestSnapshotMessage loginRequestSnapshotMessage = new LoginRequestSnapshotMessage();

    private final LoginResultAcceptedMessage loginResultAcceptedMessage = new LoginResultAcceptedMessage();

    private final LoginResultRejectedMessage loginResultRejectedMessage = new LoginResultRejectedMessage();

    private final MessageResponseMessage messageResponseMessage = new MessageResponseMessage();

    private final EndOfMessageMessage endOfMessageMessage = new EndOfMessageMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public TcpPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param packetType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char packetType, DirectBuffer buffer, int offset, int end) {
        switch (packetType) {
            case 'R':
                loginRequestRetransmissionMessage.wrap(buffer, offset, end);
                return loginRequestRetransmissionMessage;
            case 'L':
                loginRequestSnapshotMessage.wrap(buffer, offset, end);
                return loginRequestSnapshotMessage;
            case 'A':
                loginResultAcceptedMessage.wrap(buffer, offset, end);
                return loginResultAcceptedMessage;
            case 'J':
                loginResultRejectedMessage.wrap(buffer, offset, end);
                return loginResultRejectedMessage;
            case 'S':
                messageResponseMessage.wrap(buffer, offset, end);
                return messageResponseMessage;
            case 'G':
                endOfMessageMessage.wrap(buffer, offset, end);
                return endOfMessageMessage;
            default:
                return null;
        }
    }
}
