package omi.flyweights.eurex.t7.edci.fbe.v15_0.dispatch;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.Heartbeat;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.LogonRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.LogoutRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.RetransmitRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.TradingActionRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.UserLoginRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.UserLogoutRequest;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final Heartbeat heartbeat = new Heartbeat();

    private final LogonRequest logonRequest = new LogonRequest();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final TradingActionRequest tradingActionRequest = new TradingActionRequest();

    private final UserLoginRequest userLoginRequest = new UserLoginRequest();

    private final UserLogoutRequest userLogoutRequest = new UserLogoutRequest();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.eurex.t7.edci.fbe.v15_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10011L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (templateId == 10000L) {
            logonRequest.wrap(buffer, offset, end);
            return logonRequest;
        }
        if (templateId == 10002L) {
            logoutRequest.wrap(buffer, offset, end);
            return logoutRequest;
        }
        if (templateId == 10008L) {
            retransmitRequest.wrap(buffer, offset, end);
            return retransmitRequest;
        }
        if (templateId == 10908L) {
            tradingActionRequest.wrap(buffer, offset, end);
            return tradingActionRequest;
        }
        if (templateId == 10018L) {
            userLoginRequest.wrap(buffer, offset, end);
            return userLoginRequest;
        }
        if (templateId == 10029L) {
            userLogoutRequest.wrap(buffer, offset, end);
            return userLogoutRequest;
        }
        return null;
    }
}
