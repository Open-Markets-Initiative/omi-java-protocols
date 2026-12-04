package omi.memx.memxoptions.riskcontrol.sbe.v1_7.dispatch;

import java.util.Optional;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgeRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskQuantityUpdateNotificationMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdChangeRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllAcceptedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllByEfidOrUnderlierAcceptedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllByEfidOrUnderlierRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpBreachCountThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpDuplicateOrderThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpExecutedNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpGrossNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderGrossNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderNetNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpNetNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpOrderRateThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpPercentOutstandingContractsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpTotalExecutionsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpVolumeThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerDoneMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerPendingMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.PassiveRiskThresholdNotificationMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryDoneMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskThresholdUpdateRejectedMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowIsoOrdersStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowMarketOrdersStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowOrdersInCrossedMarketStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxContractsThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxNotionalThresholdStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderRestrictedUnderlierStateMessage;
import omi.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Template Id.
 */
public final class ServerPayloadDispatch {

    private ServerPayloadDispatch() {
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
        if (templateId == 30L) {
            message = new ActiveRiskThresholdStateMessage();
        } else if (templateId == 31L) {
            message = new ActiveRiskThresholdChangeRejectedMessage();
        } else if (templateId == 32L) {
            message = new ActiveRiskAcknowledgedMessage();
        } else if (templateId == 33L) {
            message = new ActiveRiskAcknowledgeRejectedMessage();
        } else if (templateId == 34L) {
            message = new ActiveRiskQuantityUpdateNotificationMessage();
        } else if (templateId == 35L) {
            message = new CpVolumeThresholdStateMessage();
        } else if (templateId == 36L) {
            message = new CpExecutedNotionalThresholdStateMessage();
        } else if (templateId == 37L) {
            message = new CpTotalExecutionsThresholdStateMessage();
        } else if (templateId == 38L) {
            message = new CpPercentOutstandingContractsThresholdStateMessage();
        } else if (templateId == 39L) {
            message = new CpBreachCountThresholdStateMessage();
        } else if (templateId == 40L) {
            message = new ManualCpBreachTriggerPendingMessage();
        } else if (templateId == 41L) {
            message = new ManualCpBreachTriggerDoneMessage();
        } else if (templateId == 42L) {
            message = new RiskThresholdUpdateRejectedMessage();
        } else if (templateId == 43L) {
            message = new PassiveRiskThresholdNotificationMessage();
        } else if (templateId == 44L) {
            message = new SingleOrderAllowIsoOrdersStateMessage();
        } else if (templateId == 45L) {
            message = new SingleOrderAllowOrdersInCrossedMarketStateMessage();
        } else if (templateId == 46L) {
            message = new SingleOrderMaxNotionalThresholdStateMessage();
        } else if (templateId == 47L) {
            message = new SingleOrderMaxContractsThresholdStateMessage();
        } else if (templateId == 66L) {
            message = new SingleOrderAllowMarketOrdersStateMessage();
        } else if (templateId == 67L) {
            message = new SingleOrderRestrictedUnderlierStateMessage();
        } else if (templateId == 48L) {
            message = new RiskSettingsQueryDoneMessage();
        } else if (templateId == 49L) {
            message = new RiskSettingsQueryRejectedMessage();
        } else if (templateId == 50L) {
            message = new ManualCpBreachTriggerRejectedMessage();
        } else if (templateId == 51L) {
            message = new BreachClearRejectedMessage();
        } else if (templateId == 52L) {
            message = new BreachClearedMessage();
        } else if (templateId == 53L) {
            message = new BreachClearAllAcceptedMessage();
        } else if (templateId == 69L) {
            message = new BreachClearAllRejectedMessage();
        } else if (templateId == 54L) {
            message = new BreachClearAllByEfidOrUnderlierAcceptedMessage();
        } else if (templateId == 68L) {
            message = new BreachClearAllByEfidOrUnderlierRejectedMessage();
        } else if (templateId == 60L) {
            message = new CpGrossNotionalThresholdStateMessage();
        } else if (templateId == 61L) {
            message = new CpMarketOrderGrossNotionalThresholdStateMessage();
        } else if (templateId == 62L) {
            message = new CpNetNotionalThresholdStateMessage();
        } else if (templateId == 63L) {
            message = new CpMarketOrderNetNotionalThresholdStateMessage();
        } else if (templateId == 64L) {
            message = new CpDuplicateOrderThresholdStateMessage();
        } else if (templateId == 65L) {
            message = new CpOrderRateThresholdStateMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
