package omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.dispatch;

import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.messages.application.MdIncrementalRefreshBtec;
import omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class Mdp3MessagePayloadDecoder {

    private final MdIncrementalRefreshBtec mdIncrementalRefreshBtec = new MdIncrementalRefreshBtec();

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
     * @throws omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 405L) {
            mdIncrementalRefreshBtec.wrap(buffer, offset, end);
            return mdIncrementalRefreshBtec;
        }
        return null;
    }
}
