package omi.flyweights.cme.globex.mdp3.sbe.v1_11.dispatch;

import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.AdminLogin;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.AdminLogout;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.NegotiationReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.NegotiationResponse;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.RequestReject;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.SecurityStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.messages.application.Terminate;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final AdminLogin adminLogin = new AdminLogin();

    private final AdminLogout adminLogout = new AdminLogout();

    private final SecurityStatus securityStatus = new SecurityStatus();

    private final NegotiationReject negotiationReject = new NegotiationReject();

    private final NegotiationResponse negotiationResponse = new NegotiationResponse();

    private final Terminate terminate = new Terminate();

    private final RequestReject requestReject = new RequestReject();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 15L) {
            adminLogin.wrap(buffer, offset, end);
            return adminLogin;
        }
        if (templateId == 16L) {
            adminLogout.wrap(buffer, offset, end);
            return adminLogout;
        }
        if (templateId == 30L) {
            securityStatus.wrap(buffer, offset, end);
            return securityStatus;
        }
        if (templateId == 201L) {
            negotiationReject.wrap(buffer, offset, end);
            return negotiationReject;
        }
        if (templateId == 202L) {
            negotiationResponse.wrap(buffer, offset, end);
            return negotiationResponse;
        }
        if (templateId == 203L) {
            terminate.wrap(buffer, offset, end);
            return terminate;
        }
        if (templateId == 207L) {
            requestReject.wrap(buffer, offset, end);
            return requestReject;
        }
        return null;
    }
}
