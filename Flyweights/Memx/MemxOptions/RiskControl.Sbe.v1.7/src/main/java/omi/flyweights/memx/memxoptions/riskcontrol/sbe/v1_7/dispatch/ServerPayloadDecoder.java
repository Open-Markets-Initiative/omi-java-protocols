package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.dispatch;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgeRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskAcknowledgedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskQuantityUpdateNotificationMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdChangeRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ActiveRiskThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllAcceptedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllByEfidOrUnderlierAcceptedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllByEfidOrUnderlierRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearAllRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.BreachClearedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpBreachCountThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpDuplicateOrderThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpExecutedNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpGrossNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderGrossNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpMarketOrderNetNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpNetNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpOrderRateThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpPercentOutstandingContractsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpTotalExecutionsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.CpVolumeThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerDoneMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerPendingMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.ManualCpBreachTriggerRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.PassiveRiskThresholdNotificationMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryDoneMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskSettingsQueryRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.RiskThresholdUpdateRejectedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowIsoOrdersStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowMarketOrdersStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderAllowOrdersInCrossedMarketStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxContractsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderMaxNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application.SingleOrderRestrictedUnderlierStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final ActiveRiskThresholdStateMessage activeRiskThresholdStateMessage = new ActiveRiskThresholdStateMessage();

    private final ActiveRiskThresholdChangeRejectedMessage activeRiskThresholdChangeRejectedMessage = new ActiveRiskThresholdChangeRejectedMessage();

    private final ActiveRiskAcknowledgedMessage activeRiskAcknowledgedMessage = new ActiveRiskAcknowledgedMessage();

    private final ActiveRiskAcknowledgeRejectedMessage activeRiskAcknowledgeRejectedMessage = new ActiveRiskAcknowledgeRejectedMessage();

    private final ActiveRiskQuantityUpdateNotificationMessage activeRiskQuantityUpdateNotificationMessage = new ActiveRiskQuantityUpdateNotificationMessage();

    private final CpVolumeThresholdStateMessage cpVolumeThresholdStateMessage = new CpVolumeThresholdStateMessage();

    private final CpExecutedNotionalThresholdStateMessage cpExecutedNotionalThresholdStateMessage = new CpExecutedNotionalThresholdStateMessage();

    private final CpTotalExecutionsThresholdStateMessage cpTotalExecutionsThresholdStateMessage = new CpTotalExecutionsThresholdStateMessage();

    private final CpPercentOutstandingContractsThresholdStateMessage cpPercentOutstandingContractsThresholdStateMessage = new CpPercentOutstandingContractsThresholdStateMessage();

    private final CpBreachCountThresholdStateMessage cpBreachCountThresholdStateMessage = new CpBreachCountThresholdStateMessage();

    private final ManualCpBreachTriggerPendingMessage manualCpBreachTriggerPendingMessage = new ManualCpBreachTriggerPendingMessage();

    private final ManualCpBreachTriggerDoneMessage manualCpBreachTriggerDoneMessage = new ManualCpBreachTriggerDoneMessage();

    private final RiskThresholdUpdateRejectedMessage riskThresholdUpdateRejectedMessage = new RiskThresholdUpdateRejectedMessage();

    private final PassiveRiskThresholdNotificationMessage passiveRiskThresholdNotificationMessage = new PassiveRiskThresholdNotificationMessage();

    private final SingleOrderAllowIsoOrdersStateMessage singleOrderAllowIsoOrdersStateMessage = new SingleOrderAllowIsoOrdersStateMessage();

    private final SingleOrderAllowOrdersInCrossedMarketStateMessage singleOrderAllowOrdersInCrossedMarketStateMessage = new SingleOrderAllowOrdersInCrossedMarketStateMessage();

    private final SingleOrderMaxNotionalThresholdStateMessage singleOrderMaxNotionalThresholdStateMessage = new SingleOrderMaxNotionalThresholdStateMessage();

    private final SingleOrderMaxContractsThresholdStateMessage singleOrderMaxContractsThresholdStateMessage = new SingleOrderMaxContractsThresholdStateMessage();

    private final SingleOrderAllowMarketOrdersStateMessage singleOrderAllowMarketOrdersStateMessage = new SingleOrderAllowMarketOrdersStateMessage();

    private final SingleOrderRestrictedUnderlierStateMessage singleOrderRestrictedUnderlierStateMessage = new SingleOrderRestrictedUnderlierStateMessage();

    private final RiskSettingsQueryDoneMessage riskSettingsQueryDoneMessage = new RiskSettingsQueryDoneMessage();

    private final RiskSettingsQueryRejectedMessage riskSettingsQueryRejectedMessage = new RiskSettingsQueryRejectedMessage();

    private final ManualCpBreachTriggerRejectedMessage manualCpBreachTriggerRejectedMessage = new ManualCpBreachTriggerRejectedMessage();

    private final BreachClearRejectedMessage breachClearRejectedMessage = new BreachClearRejectedMessage();

    private final BreachClearedMessage breachClearedMessage = new BreachClearedMessage();

    private final BreachClearAllAcceptedMessage breachClearAllAcceptedMessage = new BreachClearAllAcceptedMessage();

    private final BreachClearAllRejectedMessage breachClearAllRejectedMessage = new BreachClearAllRejectedMessage();

    private final BreachClearAllByEfidOrUnderlierAcceptedMessage breachClearAllByEfidOrUnderlierAcceptedMessage = new BreachClearAllByEfidOrUnderlierAcceptedMessage();

    private final BreachClearAllByEfidOrUnderlierRejectedMessage breachClearAllByEfidOrUnderlierRejectedMessage = new BreachClearAllByEfidOrUnderlierRejectedMessage();

    private final CpGrossNotionalThresholdStateMessage cpGrossNotionalThresholdStateMessage = new CpGrossNotionalThresholdStateMessage();

    private final CpMarketOrderGrossNotionalThresholdStateMessage cpMarketOrderGrossNotionalThresholdStateMessage = new CpMarketOrderGrossNotionalThresholdStateMessage();

    private final CpNetNotionalThresholdStateMessage cpNetNotionalThresholdStateMessage = new CpNetNotionalThresholdStateMessage();

    private final CpMarketOrderNetNotionalThresholdStateMessage cpMarketOrderNetNotionalThresholdStateMessage = new CpMarketOrderNetNotionalThresholdStateMessage();

    private final CpDuplicateOrderThresholdStateMessage cpDuplicateOrderThresholdStateMessage = new CpDuplicateOrderThresholdStateMessage();

    private final CpOrderRateThresholdStateMessage cpOrderRateThresholdStateMessage = new CpOrderRateThresholdStateMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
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
        if (templateId == 30L) {
            activeRiskThresholdStateMessage.wrap(buffer, offset, end);
            return activeRiskThresholdStateMessage;
        }
        if (templateId == 31L) {
            activeRiskThresholdChangeRejectedMessage.wrap(buffer, offset, end);
            return activeRiskThresholdChangeRejectedMessage;
        }
        if (templateId == 32L) {
            activeRiskAcknowledgedMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgedMessage;
        }
        if (templateId == 33L) {
            activeRiskAcknowledgeRejectedMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgeRejectedMessage;
        }
        if (templateId == 34L) {
            activeRiskQuantityUpdateNotificationMessage.wrap(buffer, offset, end);
            return activeRiskQuantityUpdateNotificationMessage;
        }
        if (templateId == 35L) {
            cpVolumeThresholdStateMessage.wrap(buffer, offset, end);
            return cpVolumeThresholdStateMessage;
        }
        if (templateId == 36L) {
            cpExecutedNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return cpExecutedNotionalThresholdStateMessage;
        }
        if (templateId == 37L) {
            cpTotalExecutionsThresholdStateMessage.wrap(buffer, offset, end);
            return cpTotalExecutionsThresholdStateMessage;
        }
        if (templateId == 38L) {
            cpPercentOutstandingContractsThresholdStateMessage.wrap(buffer, offset, end);
            return cpPercentOutstandingContractsThresholdStateMessage;
        }
        if (templateId == 39L) {
            cpBreachCountThresholdStateMessage.wrap(buffer, offset, end);
            return cpBreachCountThresholdStateMessage;
        }
        if (templateId == 40L) {
            manualCpBreachTriggerPendingMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerPendingMessage;
        }
        if (templateId == 41L) {
            manualCpBreachTriggerDoneMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerDoneMessage;
        }
        if (templateId == 42L) {
            riskThresholdUpdateRejectedMessage.wrap(buffer, offset, end);
            return riskThresholdUpdateRejectedMessage;
        }
        if (templateId == 43L) {
            passiveRiskThresholdNotificationMessage.wrap(buffer, offset, end);
            return passiveRiskThresholdNotificationMessage;
        }
        if (templateId == 44L) {
            singleOrderAllowIsoOrdersStateMessage.wrap(buffer, offset, end);
            return singleOrderAllowIsoOrdersStateMessage;
        }
        if (templateId == 45L) {
            singleOrderAllowOrdersInCrossedMarketStateMessage.wrap(buffer, offset, end);
            return singleOrderAllowOrdersInCrossedMarketStateMessage;
        }
        if (templateId == 46L) {
            singleOrderMaxNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return singleOrderMaxNotionalThresholdStateMessage;
        }
        if (templateId == 47L) {
            singleOrderMaxContractsThresholdStateMessage.wrap(buffer, offset, end);
            return singleOrderMaxContractsThresholdStateMessage;
        }
        if (templateId == 66L) {
            singleOrderAllowMarketOrdersStateMessage.wrap(buffer, offset, end);
            return singleOrderAllowMarketOrdersStateMessage;
        }
        if (templateId == 67L) {
            singleOrderRestrictedUnderlierStateMessage.wrap(buffer, offset, end);
            return singleOrderRestrictedUnderlierStateMessage;
        }
        if (templateId == 48L) {
            riskSettingsQueryDoneMessage.wrap(buffer, offset, end);
            return riskSettingsQueryDoneMessage;
        }
        if (templateId == 49L) {
            riskSettingsQueryRejectedMessage.wrap(buffer, offset, end);
            return riskSettingsQueryRejectedMessage;
        }
        if (templateId == 50L) {
            manualCpBreachTriggerRejectedMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerRejectedMessage;
        }
        if (templateId == 51L) {
            breachClearRejectedMessage.wrap(buffer, offset, end);
            return breachClearRejectedMessage;
        }
        if (templateId == 52L) {
            breachClearedMessage.wrap(buffer, offset, end);
            return breachClearedMessage;
        }
        if (templateId == 53L) {
            breachClearAllAcceptedMessage.wrap(buffer, offset, end);
            return breachClearAllAcceptedMessage;
        }
        if (templateId == 69L) {
            breachClearAllRejectedMessage.wrap(buffer, offset, end);
            return breachClearAllRejectedMessage;
        }
        if (templateId == 54L) {
            breachClearAllByEfidOrUnderlierAcceptedMessage.wrap(buffer, offset, end);
            return breachClearAllByEfidOrUnderlierAcceptedMessage;
        }
        if (templateId == 68L) {
            breachClearAllByEfidOrUnderlierRejectedMessage.wrap(buffer, offset, end);
            return breachClearAllByEfidOrUnderlierRejectedMessage;
        }
        if (templateId == 60L) {
            cpGrossNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return cpGrossNotionalThresholdStateMessage;
        }
        if (templateId == 61L) {
            cpMarketOrderGrossNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return cpMarketOrderGrossNotionalThresholdStateMessage;
        }
        if (templateId == 62L) {
            cpNetNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return cpNetNotionalThresholdStateMessage;
        }
        if (templateId == 63L) {
            cpMarketOrderNetNotionalThresholdStateMessage.wrap(buffer, offset, end);
            return cpMarketOrderNetNotionalThresholdStateMessage;
        }
        if (templateId == 64L) {
            cpDuplicateOrderThresholdStateMessage.wrap(buffer, offset, end);
            return cpDuplicateOrderThresholdStateMessage;
        }
        if (templateId == 65L) {
            cpOrderRateThresholdStateMessage.wrap(buffer, offset, end);
            return cpOrderRateThresholdStateMessage;
        }
        return null;
    }
}
