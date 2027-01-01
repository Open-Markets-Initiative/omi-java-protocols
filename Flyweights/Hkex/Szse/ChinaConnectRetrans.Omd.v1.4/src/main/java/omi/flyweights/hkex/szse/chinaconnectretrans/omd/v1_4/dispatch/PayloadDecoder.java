package omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.dispatch;

import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.LogonMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.LogonResponseMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.MarketDefinitionMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.RetransmissionRequestMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.RetransmissionResponseMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.SecurityDefinitionMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.SecurityStatusMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.SequenceResetMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.StatisticsMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.messages.application.TopOfBookMessage;
import omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.types.Message;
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

    private final MarketDefinitionMessage marketDefinitionMessage = new MarketDefinitionMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonResponseMessage logonResponseMessage = new LogonResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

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
     * @throws omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.types.DecodeException when the bytes are too few for the message selected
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
        if (msgType == 610L) {
            marketDefinitionMessage.wrap(buffer, offset, end);
            return marketDefinitionMessage;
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
        if (msgType == 611L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (msgType == 621L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (msgType == 660L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (msgType == 655L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        return null;
    }
}
