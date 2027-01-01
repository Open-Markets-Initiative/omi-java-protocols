package omi.miax.pearloptions.expressorders.meo.v2_0_a.dispatch;

import java.util.Optional;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.Arm2FirmLevelProtectionNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.Arm2UnderlyingLevelProtectionNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.Arm2UnderlyingLevelProtectionSettingsNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.ArmProtectionSettingsNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.CancelNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.ExecutionNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.OpeningWidthReliefNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.SeriesUpdate;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.SingleSideLiquidityProtectionTriggerNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.SystemStateNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.messages.application.UnderlyingTradingStatusNotification;
import omi.miax.pearloptions.expressorders.meo.v2_0_a.types.Message;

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
            message = new SeriesUpdate();
        } else if ("SN".equals(sequencedMessageType)) {
            message = new SystemStateNotification();
        } else if ("UN".equals(sequencedMessageType)) {
            message = new UnderlyingTradingStatusNotification();
        } else if ("QN".equals(sequencedMessageType)) {
            message = new OpeningWidthReliefNotification();
        } else if ("AN".equals(sequencedMessageType)) {
            message = new ArmProtectionSettingsNotification();
        } else if ("A2".equals(sequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsNotification();
        } else if ("QX".equals(sequencedMessageType)) {
            message = new SingleSideLiquidityProtectionTriggerNotification();
        } else if ("UP".equals(sequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionNotification();
        } else if ("FP".equals(sequencedMessageType)) {
            message = new Arm2FirmLevelProtectionNotification();
        } else if ("XN".equals(sequencedMessageType)) {
            message = new CancelNotification();
        } else if ("EN".equals(sequencedMessageType)) {
            message = new ExecutionNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
