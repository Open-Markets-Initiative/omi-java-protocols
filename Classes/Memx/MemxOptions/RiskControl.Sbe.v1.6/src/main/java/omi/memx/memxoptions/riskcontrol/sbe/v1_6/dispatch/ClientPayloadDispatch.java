package omi.memx.memxoptions.riskcontrol.sbe.v1_6.dispatch;

import java.util.Optional;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgementReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpBreachCountThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpClearBreachReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpDuplicateOrderThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpExecutedNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpGrossNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderGrossNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderNetNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpNetNotionalThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpOrderRateThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpPercentOutstandingContractsThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpTotalExecutionsThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpVolumeThresholdChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowIsoOrdersChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowOrdersInCrossedMarketChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxContractsChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxNotionalChangeReqMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;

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
            message = new ActiveRiskThresholdChangeReqMessage();
        } else if (templateId == 3L) {
            message = new ActiveRiskAcknowledgementReqMessage();
        } else if (templateId == 4L) {
            message = new CpVolumeThresholdChangeReqMessage();
        } else if (templateId == 5L) {
            message = new CpExecutedNotionalThresholdChangeReqMessage();
        } else if (templateId == 6L) {
            message = new CpTotalExecutionsThresholdChangeReqMessage();
        } else if (templateId == 7L) {
            message = new CpPercentOutstandingContractsThresholdChangeReqMessage();
        } else if (templateId == 8L) {
            message = new CpBreachCountThresholdChangeReqMessage();
        } else if (templateId == 9L) {
            message = new ManualCpBreachTriggerReqMessage();
        } else if (templateId == 10L) {
            message = new CpClearBreachReqMessage();
        } else if (templateId == 11L) {
            message = new SingleOrderAllowIsoOrdersChangeReqMessage();
        } else if (templateId == 12L) {
            message = new SingleOrderAllowOrdersInCrossedMarketChangeReqMessage();
        } else if (templateId == 13L) {
            message = new SingleOrderMaxNotionalChangeReqMessage();
        } else if (templateId == 14L) {
            message = new SingleOrderMaxContractsChangeReqMessage();
        } else if (templateId == 18L) {
            message = new CpGrossNotionalThresholdChangeReqMessage();
        } else if (templateId == 19L) {
            message = new CpMarketOrderGrossNotionalThresholdChangeReqMessage();
        } else if (templateId == 20L) {
            message = new CpNetNotionalThresholdChangeReqMessage();
        } else if (templateId == 21L) {
            message = new CpMarketOrderNetNotionalThresholdChangeReqMessage();
        } else if (templateId == 22L) {
            message = new CpDuplicateOrderThresholdChangeReqMessage();
        } else if (templateId == 23L) {
            message = new CpOrderRateThresholdChangeReqMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
