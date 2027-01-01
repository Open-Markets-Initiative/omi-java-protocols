package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.dispatch;

import java.util.Optional;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.ArmSettingsUpdateRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.ArmSettingsUpdateResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.CancelNotification;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.ComplexBinaryOrderRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.LiquidityMassCancelRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.LiquidityMassCancelResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.LiquidityProtectionResetRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.LiquidityProtectionResetResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.LiquidityProtectionTriggerNotification;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SeriesAssignmentRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SeriesAssignmentResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SimpleBulkLiquidityMessage;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SimpleBulkLiquidityMessageResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SingleSideLiquidityProtectionResetRequest;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SingleSideLiquidityProtectionResetResponse;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application.SlapProtectionTriggerNotification;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Message;

/**
 * Selects the message a Unsequenced Message branch holds by its Unsequenced Message Type.
 */
public final class UnsequencedMessageDispatch {

    private UnsequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Unsequenced Message Type selects.
     *
     * @param unsequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String unsequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if ("RS".equals(unsequencedMessageType)) {
            message = new ArmSettingsUpdateRequest();
        } else if ("AA".equals(unsequencedMessageType)) {
            message = new ArmSettingsUpdateResponse();
        } else if ("2S".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateRequest();
        } else if ("2R".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateResponse();
        } else if ("SA".equals(unsequencedMessageType)) {
            message = new SeriesAssignmentRequest();
        } else if ("AR".equals(unsequencedMessageType)) {
            message = new SeriesAssignmentResponse();
        } else if ("lm".equals(unsequencedMessageType)) {
            message = new SimpleBulkLiquidityMessage();
        } else if ("LR".equals(unsequencedMessageType)) {
            message = new SimpleBulkLiquidityMessageResponse();
        } else if ("CO".equals(unsequencedMessageType)) {
            message = new ComplexBinaryOrderRequest();
        } else if ("xq".equals(unsequencedMessageType)) {
            message = new LiquidityMassCancelRequest();
        } else if ("XR".equals(unsequencedMessageType)) {
            message = new LiquidityMassCancelResponse();
        } else if ("P1".equals(unsequencedMessageType)) {
            message = new LiquidityProtectionResetRequest();
        } else if ("PR".equals(unsequencedMessageType)) {
            message = new LiquidityProtectionResetResponse();
        } else if ("SS".equals(unsequencedMessageType)) {
            message = new SingleSideLiquidityProtectionResetRequest();
        } else if ("ST".equals(unsequencedMessageType)) {
            message = new SingleSideLiquidityProtectionResetResponse();
        } else if ("QP".equals(unsequencedMessageType)) {
            message = new LiquidityProtectionTriggerNotification();
        } else if ("SL".equals(unsequencedMessageType)) {
            message = new SlapProtectionTriggerNotification();
        } else if ("XN".equals(unsequencedMessageType)) {
            message = new CancelNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
