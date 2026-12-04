package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.dispatch;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgementReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpBreachCountThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpClearBreachReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpDuplicateOrderThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpExecutedNotionalThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpGrossNotionalThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderGrossNotionalThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderNetNotionalThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpNetNotionalThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpOrderRateThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpPercentOutstandingContractsThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpTotalExecutionsThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpVolumeThresholdChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowIsoOrdersChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowOrdersInCrossedMarketChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxContractsChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxNotionalChangeReqMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final RiskSettingsQueryMessage riskSettingsQueryMessage = new RiskSettingsQueryMessage();

    private final ActiveRiskThresholdChangeReqMessage activeRiskThresholdChangeReqMessage = new ActiveRiskThresholdChangeReqMessage();

    private final ActiveRiskAcknowledgementReqMessage activeRiskAcknowledgementReqMessage = new ActiveRiskAcknowledgementReqMessage();

    private final CpVolumeThresholdChangeReqMessage cpVolumeThresholdChangeReqMessage = new CpVolumeThresholdChangeReqMessage();

    private final CpExecutedNotionalThresholdChangeReqMessage cpExecutedNotionalThresholdChangeReqMessage = new CpExecutedNotionalThresholdChangeReqMessage();

    private final CpTotalExecutionsThresholdChangeReqMessage cpTotalExecutionsThresholdChangeReqMessage = new CpTotalExecutionsThresholdChangeReqMessage();

    private final CpPercentOutstandingContractsThresholdChangeReqMessage cpPercentOutstandingContractsThresholdChangeReqMessage = new CpPercentOutstandingContractsThresholdChangeReqMessage();

    private final CpBreachCountThresholdChangeReqMessage cpBreachCountThresholdChangeReqMessage = new CpBreachCountThresholdChangeReqMessage();

    private final ManualCpBreachTriggerReqMessage manualCpBreachTriggerReqMessage = new ManualCpBreachTriggerReqMessage();

    private final CpClearBreachReqMessage cpClearBreachReqMessage = new CpClearBreachReqMessage();

    private final SingleOrderAllowIsoOrdersChangeReqMessage singleOrderAllowIsoOrdersChangeReqMessage = new SingleOrderAllowIsoOrdersChangeReqMessage();

    private final SingleOrderAllowOrdersInCrossedMarketChangeReqMessage singleOrderAllowOrdersInCrossedMarketChangeReqMessage = new SingleOrderAllowOrdersInCrossedMarketChangeReqMessage();

    private final SingleOrderMaxNotionalChangeReqMessage singleOrderMaxNotionalChangeReqMessage = new SingleOrderMaxNotionalChangeReqMessage();

    private final SingleOrderMaxContractsChangeReqMessage singleOrderMaxContractsChangeReqMessage = new SingleOrderMaxContractsChangeReqMessage();

    private final CpGrossNotionalThresholdChangeReqMessage cpGrossNotionalThresholdChangeReqMessage = new CpGrossNotionalThresholdChangeReqMessage();

    private final CpMarketOrderGrossNotionalThresholdChangeReqMessage cpMarketOrderGrossNotionalThresholdChangeReqMessage = new CpMarketOrderGrossNotionalThresholdChangeReqMessage();

    private final CpNetNotionalThresholdChangeReqMessage cpNetNotionalThresholdChangeReqMessage = new CpNetNotionalThresholdChangeReqMessage();

    private final CpMarketOrderNetNotionalThresholdChangeReqMessage cpMarketOrderNetNotionalThresholdChangeReqMessage = new CpMarketOrderNetNotionalThresholdChangeReqMessage();

    private final CpDuplicateOrderThresholdChangeReqMessage cpDuplicateOrderThresholdChangeReqMessage = new CpDuplicateOrderThresholdChangeReqMessage();

    private final CpOrderRateThresholdChangeReqMessage cpOrderRateThresholdChangeReqMessage = new CpOrderRateThresholdChangeReqMessage();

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
     * @throws omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            riskSettingsQueryMessage.wrap(buffer, offset, end);
            return riskSettingsQueryMessage;
        }
        if (templateId == 2L) {
            activeRiskThresholdChangeReqMessage.wrap(buffer, offset, end);
            return activeRiskThresholdChangeReqMessage;
        }
        if (templateId == 3L) {
            activeRiskAcknowledgementReqMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgementReqMessage;
        }
        if (templateId == 4L) {
            cpVolumeThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpVolumeThresholdChangeReqMessage;
        }
        if (templateId == 5L) {
            cpExecutedNotionalThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpExecutedNotionalThresholdChangeReqMessage;
        }
        if (templateId == 6L) {
            cpTotalExecutionsThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpTotalExecutionsThresholdChangeReqMessage;
        }
        if (templateId == 7L) {
            cpPercentOutstandingContractsThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpPercentOutstandingContractsThresholdChangeReqMessage;
        }
        if (templateId == 8L) {
            cpBreachCountThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpBreachCountThresholdChangeReqMessage;
        }
        if (templateId == 9L) {
            manualCpBreachTriggerReqMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerReqMessage;
        }
        if (templateId == 10L) {
            cpClearBreachReqMessage.wrap(buffer, offset, end);
            return cpClearBreachReqMessage;
        }
        if (templateId == 11L) {
            singleOrderAllowIsoOrdersChangeReqMessage.wrap(buffer, offset, end);
            return singleOrderAllowIsoOrdersChangeReqMessage;
        }
        if (templateId == 12L) {
            singleOrderAllowOrdersInCrossedMarketChangeReqMessage.wrap(buffer, offset, end);
            return singleOrderAllowOrdersInCrossedMarketChangeReqMessage;
        }
        if (templateId == 13L) {
            singleOrderMaxNotionalChangeReqMessage.wrap(buffer, offset, end);
            return singleOrderMaxNotionalChangeReqMessage;
        }
        if (templateId == 14L) {
            singleOrderMaxContractsChangeReqMessage.wrap(buffer, offset, end);
            return singleOrderMaxContractsChangeReqMessage;
        }
        if (templateId == 18L) {
            cpGrossNotionalThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpGrossNotionalThresholdChangeReqMessage;
        }
        if (templateId == 19L) {
            cpMarketOrderGrossNotionalThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpMarketOrderGrossNotionalThresholdChangeReqMessage;
        }
        if (templateId == 20L) {
            cpNetNotionalThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpNetNotionalThresholdChangeReqMessage;
        }
        if (templateId == 21L) {
            cpMarketOrderNetNotionalThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpMarketOrderNetNotionalThresholdChangeReqMessage;
        }
        if (templateId == 22L) {
            cpDuplicateOrderThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpDuplicateOrderThresholdChangeReqMessage;
        }
        if (templateId == 23L) {
            cpOrderRateThresholdChangeReqMessage.wrap(buffer, offset, end);
            return cpOrderRateThresholdChangeReqMessage;
        }
        return null;
    }
}
