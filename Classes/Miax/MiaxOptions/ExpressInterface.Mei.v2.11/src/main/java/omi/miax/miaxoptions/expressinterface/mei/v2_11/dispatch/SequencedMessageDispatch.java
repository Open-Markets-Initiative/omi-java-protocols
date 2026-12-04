package omi.miax.miaxoptions.expressinterface.mei.v2_11.dispatch;

import java.util.Optional;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.Arm2FirmLevelProtectionNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.Arm2UnderlyingLevelProtectionNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.Arm2UnderlyingLevelProtectionSettingsNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.CancelNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.ComplexEnhancedQuoteEQuoteResponse;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.ComplexStrategyDefinitionNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.FreeTradingQuoteWidthReliefNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.OpeningQuoteWidthReliefNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.OptionExecutionNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.ProductTradingStatusNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.SimpleArmProtectionSettingsNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.SimpleEnhancedQuoteEQuoteResponse;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.SimpleSeriesUpdate;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.SingleSideLiquidityProtectionTriggerNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.StockLegExecutionNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.SystemStateNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.UnderlyingTradingStatusNotification;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.ValidQuoteWidthForFreeTrading;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.messages.application.ValidQuoteWidthForOpening;
import omi.miax.miaxoptions.expressinterface.mei.v2_11.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("SU".equals(sequencedMessageType)) {
            message = new SimpleSeriesUpdate();
        } else if ("QW".equals(sequencedMessageType)) {
            message = new ValidQuoteWidthForOpening();
        } else if ("FW".equals(sequencedMessageType)) {
            message = new ValidQuoteWidthForFreeTrading();
        } else if ("ER".equals(sequencedMessageType)) {
            message = new SimpleEnhancedQuoteEQuoteResponse();
        } else if ("CR".equals(sequencedMessageType)) {
            message = new ComplexEnhancedQuoteEQuoteResponse();
        } else if ("SN".equals(sequencedMessageType)) {
            message = new SystemStateNotification();
        } else if ("TN".equals(sequencedMessageType)) {
            message = new ProductTradingStatusNotification();
        } else if ("UN".equals(sequencedMessageType)) {
            message = new UnderlyingTradingStatusNotification();
        } else if ("QN".equals(sequencedMessageType)) {
            message = new OpeningQuoteWidthReliefNotification();
        } else if ("FN".equals(sequencedMessageType)) {
            message = new FreeTradingQuoteWidthReliefNotification();
        } else if ("RN".equals(sequencedMessageType)) {
            message = new SimpleArmProtectionSettingsNotification();
        } else if ("A2".equals(sequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsNotification();
        } else if ("QX".equals(sequencedMessageType)) {
            message = new SingleSideLiquidityProtectionTriggerNotification();
        } else if ("UP".equals(sequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionNotification();
        } else if ("FP".equals(sequencedMessageType)) {
            message = new Arm2FirmLevelProtectionNotification();
        } else if ("SC".equals(sequencedMessageType)) {
            message = new ComplexStrategyDefinitionNotification();
        } else if ("XN".equals(sequencedMessageType)) {
            message = new CancelNotification();
        } else if ("EN".equals(sequencedMessageType)) {
            message = new OptionExecutionNotification();
        } else if ("ST".equals(sequencedMessageType)) {
            message = new StockLegExecutionNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
