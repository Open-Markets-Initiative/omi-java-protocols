package omi.flyweights.cme.globex.settlements.sbe.v7_0.dispatch;

import omi.flyweights.cme.globex.settlements.sbe.v7_0.messages.application.MdIncrementalRefreshHighLow;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.messages.application.MdIncrementalRefreshSettle;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.messages.application.MdIncrementalRefreshVoi;
import omi.flyweights.cme.globex.settlements.sbe.v7_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class Mdp3MessagePayloadDecoder {

    private final MdIncrementalRefreshSettle mdIncrementalRefreshSettle = new MdIncrementalRefreshSettle();

    private final MdIncrementalRefreshVoi mdIncrementalRefreshVoi = new MdIncrementalRefreshVoi();

    private final MdIncrementalRefreshHighLow mdIncrementalRefreshHighLow = new MdIncrementalRefreshHighLow();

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
     * @throws omi.flyweights.cme.globex.settlements.sbe.v7_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 401L) {
            mdIncrementalRefreshSettle.wrap(buffer, offset, end);
            return mdIncrementalRefreshSettle;
        }
        if (templateId == 402L) {
            mdIncrementalRefreshVoi.wrap(buffer, offset, end);
            return mdIncrementalRefreshVoi;
        }
        if (templateId == 403L) {
            mdIncrementalRefreshHighLow.wrap(buffer, offset, end);
            return mdIncrementalRefreshHighLow;
        }
        return null;
    }
}
