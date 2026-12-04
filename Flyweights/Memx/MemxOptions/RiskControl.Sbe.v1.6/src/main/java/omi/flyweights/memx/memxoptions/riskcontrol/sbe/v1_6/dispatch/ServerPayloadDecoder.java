package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.dispatch;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgeRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskAcknowledgedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskQuantityUpdateNotificationMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdChangeRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ActiveRiskThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.BreachClearRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.BreachClearedMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpBreachCountThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpDuplicateOrderThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpExecutedNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpGrossNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderGrossNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpMarketOrderNetNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpNetNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpOrderRateThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpPercentOutstandingContractsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpTotalExecutionsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.CpVolumeThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerDoneMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerPendingMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.ManualCpBreachTriggerRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.PassiveRiskThresholdNotificationMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryDoneMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskSettingsQueryRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.RiskThresholdUpdateRejMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowIsoOrdersStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderAllowOrdersInCrossedMarketStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxContractsThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application.SingleOrderMaxNotionalThresholdStateMessage;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final ActiveRiskThresholdStateMessage activeRiskThresholdStateMessage = new ActiveRiskThresholdStateMessage();

    private final ActiveRiskThresholdChangeRejMessage activeRiskThresholdChangeRejMessage = new ActiveRiskThresholdChangeRejMessage();

    private final ActiveRiskAcknowledgedMessage activeRiskAcknowledgedMessage = new ActiveRiskAcknowledgedMessage();

    private final ActiveRiskAcknowledgeRejMessage activeRiskAcknowledgeRejMessage = new ActiveRiskAcknowledgeRejMessage();

    private final ActiveRiskQuantityUpdateNotificationMessage activeRiskQuantityUpdateNotificationMessage = new ActiveRiskQuantityUpdateNotificationMessage();

    private final CpVolumeThresholdStateMessage cpVolumeThresholdStateMessage = new CpVolumeThresholdStateMessage();

    private final CpExecutedNotionalThresholdStateMessage cpExecutedNotionalThresholdStateMessage = new CpExecutedNotionalThresholdStateMessage();

    private final CpTotalExecutionsThresholdStateMessage cpTotalExecutionsThresholdStateMessage = new CpTotalExecutionsThresholdStateMessage();

    private final CpPercentOutstandingContractsThresholdStateMessage cpPercentOutstandingContractsThresholdStateMessage = new CpPercentOutstandingContractsThresholdStateMessage();

    private final CpBreachCountThresholdStateMessage cpBreachCountThresholdStateMessage = new CpBreachCountThresholdStateMessage();

    private final ManualCpBreachTriggerPendingMessage manualCpBreachTriggerPendingMessage = new ManualCpBreachTriggerPendingMessage();

    private final ManualCpBreachTriggerDoneMessage manualCpBreachTriggerDoneMessage = new ManualCpBreachTriggerDoneMessage();

    private final RiskThresholdUpdateRejMessage riskThresholdUpdateRejMessage = new RiskThresholdUpdateRejMessage();

    private final PassiveRiskThresholdNotificationMessage passiveRiskThresholdNotificationMessage = new PassiveRiskThresholdNotificationMessage();

    private final SingleOrderAllowIsoOrdersStateMessage singleOrderAllowIsoOrdersStateMessage = new SingleOrderAllowIsoOrdersStateMessage();

    private final SingleOrderAllowOrdersInCrossedMarketStateMessage singleOrderAllowOrdersInCrossedMarketStateMessage = new SingleOrderAllowOrdersInCrossedMarketStateMessage();

    private final SingleOrderMaxNotionalThresholdStateMessage singleOrderMaxNotionalThresholdStateMessage = new SingleOrderMaxNotionalThresholdStateMessage();

    private final SingleOrderMaxContractsThresholdStateMessage singleOrderMaxContractsThresholdStateMessage = new SingleOrderMaxContractsThresholdStateMessage();

    private final RiskSettingsQueryDoneMessage riskSettingsQueryDoneMessage = new RiskSettingsQueryDoneMessage();

    private final RiskSettingsQueryRejMessage riskSettingsQueryRejMessage = new RiskSettingsQueryRejMessage();

    private final ManualCpBreachTriggerRejMessage manualCpBreachTriggerRejMessage = new ManualCpBreachTriggerRejMessage();

    private final BreachClearRejMessage breachClearRejMessage = new BreachClearRejMessage();

    private final BreachClearedMessage breachClearedMessage = new BreachClearedMessage();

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
     * @throws omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 30L) {
            activeRiskThresholdStateMessage.wrap(buffer, offset, end);
            return activeRiskThresholdStateMessage;
        }
        if (templateId == 31L) {
            activeRiskThresholdChangeRejMessage.wrap(buffer, offset, end);
            return activeRiskThresholdChangeRejMessage;
        }
        if (templateId == 32L) {
            activeRiskAcknowledgedMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgedMessage;
        }
        if (templateId == 33L) {
            activeRiskAcknowledgeRejMessage.wrap(buffer, offset, end);
            return activeRiskAcknowledgeRejMessage;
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
            riskThresholdUpdateRejMessage.wrap(buffer, offset, end);
            return riskThresholdUpdateRejMessage;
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
        if (templateId == 48L) {
            riskSettingsQueryDoneMessage.wrap(buffer, offset, end);
            return riskSettingsQueryDoneMessage;
        }
        if (templateId == 49L) {
            riskSettingsQueryRejMessage.wrap(buffer, offset, end);
            return riskSettingsQueryRejMessage;
        }
        if (templateId == 50L) {
            manualCpBreachTriggerRejMessage.wrap(buffer, offset, end);
            return manualCpBreachTriggerRejMessage;
        }
        if (templateId == 51L) {
            breachClearRejMessage.wrap(buffer, offset, end);
            return breachClearRejMessage;
        }
        if (templateId == 52L) {
            breachClearedMessage.wrap(buffer, offset, end);
            return breachClearedMessage;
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
