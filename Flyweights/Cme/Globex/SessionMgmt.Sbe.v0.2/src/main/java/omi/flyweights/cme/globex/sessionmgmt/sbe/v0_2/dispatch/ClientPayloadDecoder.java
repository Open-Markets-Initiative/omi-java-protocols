package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.dispatch;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application.MarketDataRequest;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application.Negotiate;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application.SecurityListRequest;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application.SecurityStatusRequest;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application.Terminate;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final Negotiate negotiate = new Negotiate();

    private final Terminate terminate = new Terminate();

    private final MarketDataRequest marketDataRequest = new MarketDataRequest();

    private final SecurityListRequest securityListRequest = new SecurityListRequest();

    private final SecurityStatusRequest securityStatusRequest = new SecurityStatusRequest();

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
     * @throws omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 200L) {
            negotiate.wrap(buffer, offset, end);
            return negotiate;
        }
        if (templateId == 203L) {
            terminate.wrap(buffer, offset, end);
            return terminate;
        }
        if (templateId == 205L) {
            marketDataRequest.wrap(buffer, offset, end);
            return marketDataRequest;
        }
        if (templateId == 208L) {
            securityListRequest.wrap(buffer, offset, end);
            return securityListRequest;
        }
        if (templateId == 209L) {
            securityStatusRequest.wrap(buffer, offset, end);
            return securityStatusRequest;
        }
        return null;
    }
}
