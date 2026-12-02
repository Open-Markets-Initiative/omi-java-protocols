package omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.dispatch;

import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.messages.application.IndexDataMessage;
import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.messages.application.IndexDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.messages.application.RefreshCompleteMessage;
import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.messages.application.SequenceResetMessage;
import omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final DisasterRecoverySignalMessage disasterRecoverySignalMessage = new DisasterRecoverySignalMessage();

    private final IndexDefinitionMessage indexDefinitionMessage = new IndexDefinitionMessage();

    private final IndexDataMessage indexDataMessage = new IndexDataMessage();

    private final RefreshCompleteMessage refreshCompleteMessage = new RefreshCompleteMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.hkex.hkexsecurities.index.omd.v1_46.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 100L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (msgType == 105L) {
            disasterRecoverySignalMessage.wrap(buffer, offset, end);
            return disasterRecoverySignalMessage;
        }
        if (msgType == 70L) {
            indexDefinitionMessage.wrap(buffer, offset, end);
            return indexDefinitionMessage;
        }
        if (msgType == 71L) {
            indexDataMessage.wrap(buffer, offset, end);
            return indexDataMessage;
        }
        if (msgType == 203L) {
            refreshCompleteMessage.wrap(buffer, offset, end);
            return refreshCompleteMessage;
        }
        return null;
    }
}
