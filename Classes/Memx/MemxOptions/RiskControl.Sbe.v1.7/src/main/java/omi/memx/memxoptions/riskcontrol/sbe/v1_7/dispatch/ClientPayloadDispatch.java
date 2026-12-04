package omi.memx.memxoptions.riskcontrol.sbe.v1_7.dispatch;

import java.util.Optional;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgeAllRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgementRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpBreachCountThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearAllBreachesByEfidOrUnderlierRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearAllBreachesRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpClearBreachRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpDuplicateOrderThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpExecutedNotionalThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpGrossNotionalThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderGrossNotionalThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderNetNotionalThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpNetNotionalThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpOrderRateThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpPercentOutstandingContractsThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpTotalExecutionsThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpVolumeThresholdChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowIsoOrdersChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowMarketOrdersChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxContractsChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxNotionalChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderRestrictedUnderlierChangeRequestMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Template Id.
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 1L) {
            message = new RiskSettingsQueryMessage();
        } else if (templateId == 2L) {
            message = new ActiveRiskThresholdChangeRequestMessage();
        } else if (templateId == 3L) {
            message = new ActiveRiskAcknowledgementRequestMessage();
        } else if (templateId == 4L) {
            message = new CpVolumeThresholdChangeRequestMessage();
        } else if (templateId == 5L) {
            message = new CpExecutedNotionalThresholdChangeRequestMessage();
        } else if (templateId == 6L) {
            message = new CpTotalExecutionsThresholdChangeRequestMessage();
        } else if (templateId == 7L) {
            message = new CpPercentOutstandingContractsThresholdChangeRequestMessage();
        } else if (templateId == 8L) {
            message = new CpBreachCountThresholdChangeRequestMessage();
        } else if (templateId == 9L) {
            message = new ManualCpBreachTriggerRequestMessage();
        } else if (templateId == 10L) {
            message = new CpClearBreachRequestMessage();
        } else if (templateId == 11L) {
            message = new SingleOrderAllowIsoOrdersChangeRequestMessage();
        } else if (templateId == 12L) {
            message = new SingleOrderAllowOrdersInCrossedMarketChangeRequestMessage();
        } else if (templateId == 13L) {
            message = new SingleOrderMaxNotionalChangeRequestMessage();
        } else if (templateId == 14L) {
            message = new SingleOrderMaxContractsChangeRequestMessage();
        } else if (templateId == 15L) {
            message = new SingleOrderAllowMarketOrdersChangeRequestMessage();
        } else if (templateId == 16L) {
            message = new SingleOrderRestrictedUnderlierChangeRequestMessage();
        } else if (templateId == 18L) {
            message = new CpGrossNotionalThresholdChangeRequestMessage();
        } else if (templateId == 19L) {
            message = new CpMarketOrderGrossNotionalThresholdChangeRequestMessage();
        } else if (templateId == 20L) {
            message = new CpNetNotionalThresholdChangeRequestMessage();
        } else if (templateId == 21L) {
            message = new CpMarketOrderNetNotionalThresholdChangeRequestMessage();
        } else if (templateId == 22L) {
            message = new CpDuplicateOrderThresholdChangeRequestMessage();
        } else if (templateId == 23L) {
            message = new CpOrderRateThresholdChangeRequestMessage();
        } else if (templateId == 24L) {
            message = new CpClearAllBreachesRequestMessage();
        } else if (templateId == 25L) {
            message = new CpClearAllBreachesByEfidOrUnderlierRequestMessage();
        } else if (templateId == 26L) {
            message = new ActiveRiskAcknowledgeAllRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
