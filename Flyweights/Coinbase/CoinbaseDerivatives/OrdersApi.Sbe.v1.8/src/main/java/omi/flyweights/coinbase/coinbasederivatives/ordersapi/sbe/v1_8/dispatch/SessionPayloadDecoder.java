package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.dispatch;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.GapFillMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.HeartbeatMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LoggedOutMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LogonConfMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LogonMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LogoutMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.RejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ResendRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.TestRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Session Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SessionPayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonConfMessage logonConfMessage = new LogonConfMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final LoggedOutMessage loggedOutMessage = new LoggedOutMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final TestRequestMessage testRequestMessage = new TestRequestMessage();

    private final ResendRequestMessage resendRequestMessage = new ResendRequestMessage();

    private final GapFillMessage gapFillMessage = new GapFillMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SessionPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 100L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (templateId == 200L) {
            logonConfMessage.wrap(buffer, offset, end);
            return logonConfMessage;
        }
        if (templateId == 101L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (templateId == 201L) {
            loggedOutMessage.wrap(buffer, offset, end);
            return loggedOutMessage;
        }
        if (templateId == 10L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 11L) {
            testRequestMessage.wrap(buffer, offset, end);
            return testRequestMessage;
        }
        if (templateId == 102L) {
            resendRequestMessage.wrap(buffer, offset, end);
            return resendRequestMessage;
        }
        if (templateId == 202L) {
            gapFillMessage.wrap(buffer, offset, end);
            return gapFillMessage;
        }
        if (templateId == 210L) {
            rejectMessage.wrap(buffer, offset, end);
            return rejectMessage;
        }
        return null;
    }
}
