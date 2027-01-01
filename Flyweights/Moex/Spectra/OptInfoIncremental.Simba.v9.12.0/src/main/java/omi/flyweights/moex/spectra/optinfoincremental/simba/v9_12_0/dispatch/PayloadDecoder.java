package omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.dispatch;

import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.SecurityDefinitionUpdateReportMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.SecurityGroupStatusMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.SecurityMassStatusMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.SecurityStatusMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.SequenceResetMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.messages.application.TradingSessionStatusMessage;
import omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceResetMessage sequenceResetMessage = new SequenceResetMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final SecurityDefinitionUpdateReportMessage securityDefinitionUpdateReportMessage = new SecurityDefinitionUpdateReportMessage();

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final SecurityMassStatusMessage securityMassStatusMessage = new SecurityMassStatusMessage();

    private final SecurityGroupStatusMessage securityGroupStatusMessage = new SecurityGroupStatusMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.moex.spectra.optinfoincremental.simba.v9_12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 2L) {
            sequenceResetMessage.wrap(buffer, offset, end);
            return sequenceResetMessage;
        }
        if (templateId == 28L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (templateId == 10L) {
            securityDefinitionUpdateReportMessage.wrap(buffer, offset, end);
            return securityDefinitionUpdateReportMessage;
        }
        if (templateId == 26L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (templateId == 19L) {
            securityMassStatusMessage.wrap(buffer, offset, end);
            return securityMassStatusMessage;
        }
        if (templateId == 22L) {
            securityGroupStatusMessage.wrap(buffer, offset, end);
            return securityGroupStatusMessage;
        }
        return null;
    }
}
