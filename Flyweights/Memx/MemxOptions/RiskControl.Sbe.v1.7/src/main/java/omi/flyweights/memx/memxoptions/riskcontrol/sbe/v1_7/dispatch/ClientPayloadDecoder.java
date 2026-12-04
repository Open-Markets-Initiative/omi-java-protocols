package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.dispatch;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgeAllRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgementRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpBreachCountThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearAllBreachesByEfidOrUnderlierRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearAllBreachesRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearBreachRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpDuplicateOrderThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpExecutedNotionalThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpGrossNotionalThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderGrossNotionalThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderNetNotionalThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpNetNotionalThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpOrderRateThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpPercentOutstandingContractsThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpTotalExecutionsThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpVolumeThresholdChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowIsoOrdersChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowMarketOrdersChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxContractsChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxNotionalChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderRestrictedUnderlierChangeRequestMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final RiskSettingsQueryMessage riskSettingsQueryMessage = new RiskSettingsQueryMessage();

    private final ActiveRiskThresholdChangeRequestMessage activeRiskThresholdChangeRequestMessage = new ActiveRiskThresholdChangeRequestMessage();

    private final ActiveRiskAcknowledgementRequestMessage activeRiskAcknowledgementRequestMessage = new ActiveRiskAcknowledgementRequestMessage();

    private final CpVolumeThresholdChangeRequestMessage cpVolumeThresholdChangeRequestMessage = new CpVolumeThresholdChangeRequestMessage();

    private final CpExecutedNotionalThresholdChangeRequestMessage cpExecutedNotionalThresholdChangeRequestMessage = new CpExecutedNotionalThresholdChangeRequestMessage();

    private final CpTotalExecutionsThresholdChangeRequestMessage cpTotalExecutionsThresholdChangeRequestMessage = new CpTotalExecutionsThresholdChangeRequestMessage();

    private final CpPercentOutstandingContractsThresholdChangeRequestMessage cpPercentOutstandingContractsThresholdChangeRequestMessage = new CpPercentOutstandingContractsThresholdChangeRequestMessage();

    private final CpBreachCountThresholdChangeRequestMessage cpBreachCountThresholdChangeRequestMessage = new CpBreachCountThresholdChangeRequestMessage();

    private final ManualCpBreachTriggerRequestMessage manualCpBreachTriggerRequestMessage = new ManualCpBreachTriggerRequestMessage();

    private final CpClearBreachRequestMessage cpClearBreachRequestMessage = new CpClearBreachRequestMessage();

    private final SingleOrderAllowIsoOrdersChangeRequestMessage singleOrderAllowIsoOrdersChangeRequestMessage = new SingleOrderAllowIsoOrdersChangeRequestMessage();

    private final SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage singleOrderAllowOrdersInCrossedMarketChangeRequestMessage = new SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage();

    private final SingleOrderMaxNotionalChangeRequestMessage singleOrderMaxNotionalChangeRequestMessage = new SingleOrderMaxNotionalChangeRequestMessage();

    private final SingleOrderMaxContractsChangeRequestMessage singleOrderMaxContractsChangeRequestMessage = new SingleOrderMaxContractsChangeRequestMessage();

    private final SingleOrderAllowMarketOrdersChangeRequestMessage singleOrderAllowMarketOrdersChangeRequestMessage = new SingleOrderAllowMarketOrdersChangeRequestMessage();

    private final SingleOrderRestrictedUnderlierChangeRequestMessage singleOrderRestrictedUnderlierChangeRequestMessage = new SingleOrderRestrictedUnderlierChangeRequestMessage();

    private final CpGrossNotionalThresholdChangeRequestMessage cpGrossNotionalThresholdChangeRequestMessage = new CpGrossNotionalThresholdChangeRequestMessage();

    private final CpMarketOrderGrossNotionalThresholdChangeRequestMessage cpMarketOrderGrossNotionalThresholdChangeRequestMessage = new CpMarketOrderGrossNotionalThresholdChangeRequestMessage();

    private final CpNetNotionalThresholdChangeRequestMessage cpNetNotionalThresholdChangeRequestMessage = new CpNetNotionalThresholdChangeRequestMessage();

    private final CpMarketOrderNetNotionalThresholdChangeRequestMessage cpMarketOrderNetNotionalThresholdChangeRequestMessage = new CpMarketOrderNetNotionalThresholdChangeRequestMessage();

    private final CpDuplicateOrderThresholdChangeRequestMessage cpDuplicateOrderThresholdChangeRequestMessage = new CpDuplicateOrderThresholdChangeRequestMessage();

    private final CpOrderRateThresholdChangeRequestMessage cpOrderRateThresholdChangeRequestMessage = new CpOrderRateThresholdChangeRequestMessage();

    private final CpClearAllBreachesRequestMessage cpClearAllBreachesRequestMessage = new CpClearAllBreachesRequestMessage();

    private final CpClearAllBreachesByEfidOrUnderlierRequestMessage cpClearAllBreachesByEfidOrUnderlierRequestMessage = new CpClearAllBreachesByEfidOrUnderlierRequestMessage();

    private final ActiveRiskAcknowledgeAllRequestMessage activeRiskAcknowledgeAllRequestMessage = new ActiveRiskAcknowledgeAllRequestMessage();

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
     * @throws omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            riskSettingsQueryMessage.wrap(buffer, offset, end);
            return riskSettingsQueryMessage;
        }
        if (templateId == 2L) {
            activeRiskThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return activeRiskThresholdChangeRequestMessage;
        }
        if (templateId == 3L) {
            activeRiskAcknowledgementRequestMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgementRequestMessage;
        }
        if (templateId == 4L) {
            cpVolumeThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpVolumeThresholdChangeRequestMessage;
        }
        if (templateId == 5L) {
            cpExecutedNotionalThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpExecutedNotionalThresholdChangeRequestMessage;
        }
        if (templateId == 6L) {
            cpTotalExecutionsThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpTotalExecutionsThresholdChangeRequestMessage;
        }
        if (templateId == 7L) {
            cpPercentOutstandingContractsThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpPercentOutstandingContractsThresholdChangeRequestMessage;
        }
        if (templateId == 8L) {
            cpBreachCountThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpBreachCountThresholdChangeRequestMessage;
        }
        if (templateId == 9L) {
            manualCpBreachTriggerRequestMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerRequestMessage;
        }
        if (templateId == 10L) {
            cpClearBreachRequestMessage.wrap(buffer, offset, end);
            return cpClearBreachRequestMessage;
        }
        if (templateId == 11L) {
            singleOrderAllowIsoOrdersChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderAllowIsoOrdersChangeRequestMessage;
        }
        if (templateId == 12L) {
            singleOrderAllowOrdersInCrossedMarketChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderAllowOrdersInCrossedMarketChangeRequestMessage;
        }
        if (templateId == 13L) {
            singleOrderMaxNotionalChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderMaxNotionalChangeRequestMessage;
        }
        if (templateId == 14L) {
            singleOrderMaxContractsChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderMaxContractsChangeRequestMessage;
        }
        if (templateId == 15L) {
            singleOrderAllowMarketOrdersChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderAllowMarketOrdersChangeRequestMessage;
        }
        if (templateId == 16L) {
            singleOrderRestrictedUnderlierChangeRequestMessage.wrap(buffer, offset, end);
            return singleOrderRestrictedUnderlierChangeRequestMessage;
        }
        if (templateId == 18L) {
            cpGrossNotionalThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpGrossNotionalThresholdChangeRequestMessage;
        }
        if (templateId == 19L) {
            cpMarketOrderGrossNotionalThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpMarketOrderGrossNotionalThresholdChangeRequestMessage;
        }
        if (templateId == 20L) {
            cpNetNotionalThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpNetNotionalThresholdChangeRequestMessage;
        }
        if (templateId == 21L) {
            cpMarketOrderNetNotionalThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpMarketOrderNetNotionalThresholdChangeRequestMessage;
        }
        if (templateId == 22L) {
            cpDuplicateOrderThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpDuplicateOrderThresholdChangeRequestMessage;
        }
        if (templateId == 23L) {
            cpOrderRateThresholdChangeRequestMessage.wrap(buffer, offset, end);
            return cpOrderRateThresholdChangeRequestMessage;
        }
        if (templateId == 24L) {
            cpClearAllBreachesRequestMessage.wrap(buffer, offset, end);
            return cpClearAllBreachesRequestMessage;
        }
        if (templateId == 25L) {
            cpClearAllBreachesByEfidOrUnderlierRequestMessage.wrap(buffer, offset, end);
            return cpClearAllBreachesByEfidOrUnderlierRequestMessage;
        }
        if (templateId == 26L) {
            activeRiskAcknowledgeAllRequestMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgeAllRequestMessage;
        }
        return null;
    }
}
