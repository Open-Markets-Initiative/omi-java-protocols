package omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.dispatch;

import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.IndexDataMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.IndexDefinitionMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.LogonMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.LogonResponseMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.RefreshCompleteMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.RetransmissionRequestMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.RetransmissionResponseMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.messages.application.SequenceResetMessage;
import omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.types.Message;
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

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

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
     * @throws omi.flyweights.hkex.hkexsecurities.indexretrans.omd.v1_45.types.DecodeException when the bytes are too few for the message selected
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
        if (msgType == 101L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (msgType == 102L) {
            logonResponseMessage.wrap(buffer, offset, end);
            return logonResponseMessage;
        }
        if (msgType == 201L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (msgType == 202L) {
            retransmissionResponseMessage.wrap(buffer, offset, end);
            return retransmissionResponseMessage;
        }
        return null;
    }
}
