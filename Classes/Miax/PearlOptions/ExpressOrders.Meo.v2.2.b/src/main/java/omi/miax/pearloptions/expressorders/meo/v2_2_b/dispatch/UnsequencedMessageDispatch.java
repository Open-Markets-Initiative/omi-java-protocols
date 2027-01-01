package omi.miax.pearloptions.expressorders.meo.v2_2_b.dispatch;

import java.util.Optional;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.ArmSettingsUpdateRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.ArmSettingsUpdateResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.BulkLiquidityMessage;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.BulkLiquidityMessageResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.CancelNotification;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.DoneForTheDayNotification;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.LiquidityMassCancelRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.LiquidityMassCancelResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.LiquidityProtectionResetRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.LiquidityProtectionResetResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.LiquidityProtectionTriggerNotification;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.OrderNotification;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SelfTradeProtectionDesignationRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SelfTradeProtectionDesignationResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SeriesAssignmentRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SeriesAssignmentResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SingleSideLiquidityProtectionResetRequest;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SingleSideLiquidityProtectionResetResponse;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.messages.application.SlapProtectionTriggerNotification;
import omi.miax.pearloptions.expressorders.meo.v2_2_b.types.Message;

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
        } else if ("SP".equals(unsequencedMessageType)) {
            message = new SelfTradeProtectionDesignationRequest();
        } else if ("SR".equals(unsequencedMessageType)) {
            message = new SelfTradeProtectionDesignationResponse();
        } else if ("lm".equals(unsequencedMessageType)) {
            message = new BulkLiquidityMessage();
        } else if ("LR".equals(unsequencedMessageType)) {
            message = new BulkLiquidityMessageResponse();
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
        } else if ("ON".equals(unsequencedMessageType)) {
            message = new OrderNotification();
        } else if ("DD".equals(unsequencedMessageType)) {
            message = new DoneForTheDayNotification();
        } else if ("XN".equals(unsequencedMessageType)) {
            message = new CancelNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
