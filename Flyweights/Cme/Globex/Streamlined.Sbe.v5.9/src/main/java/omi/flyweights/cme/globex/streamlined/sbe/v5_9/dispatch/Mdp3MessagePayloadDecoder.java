package omi.flyweights.cme.globex.streamlined.sbe.v5_9.dispatch;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application.AdminLogin;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application.AdminLogout;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application.MdIncrementalRefreshIndices;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application.MdInstrumentDefinitionIndices;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application.MdNewsIndices;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class Mdp3MessagePayloadDecoder {

    private final AdminLogin adminLogin = new AdminLogin();

    private final AdminLogout adminLogout = new AdminLogout();

    private final MdNewsIndices mdNewsIndices = new MdNewsIndices();

    private final MdInstrumentDefinitionIndices mdInstrumentDefinitionIndices = new MdInstrumentDefinitionIndices();

    private final MdIncrementalRefreshIndices mdIncrementalRefreshIndices = new MdIncrementalRefreshIndices();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public Mdp3MessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 315L) {
            adminLogin.wrap(buffer, offset, end);
            return adminLogin;
        }
        if (templateId == 316L) {
            adminLogout.wrap(buffer, offset, end);
            return adminLogout;
        }
        if (templateId == 339L) {
            mdNewsIndices.wrap(buffer, offset, end);
            return mdNewsIndices;
        }
        if (templateId == 347L) {
            mdInstrumentDefinitionIndices.wrap(buffer, offset, end);
            return mdInstrumentDefinitionIndices;
        }
        if (templateId == 348L) {
            mdIncrementalRefreshIndices.wrap(buffer, offset, end);
            return mdIncrementalRefreshIndices;
        }
        return null;
    }
}
