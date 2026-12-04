package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.dispatch;

import java.util.Optional;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.CancelNotification;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.ComplexEnhancedQuoteEQuoteMessage;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.ComplexLiquidityProtectionTriggerNotification;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.LiquidityProtectionResetRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.LiquidityProtectionResetResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.MassLiquidityCancelRequestSimpleAndComplex;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.MassLiquidityCancelResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleArmSettingsUpdateRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleArmSettingsUpdateResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleBulkQuoteMessage;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleBulkQuoteResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleEnhancedQuoteEQuoteMessage;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleMassQuoteCancelRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleMassQuoteCancelResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleQuoteProtectionResetRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleQuoteProtectionResetResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SimpleQuoteProtectionTriggerNotification;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SingleSideLiquidityProtectionResetRequest;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application.SingleSideLiquidityProtectionResetResponse;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Message;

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
        if ("AS".equals(unsequencedMessageType)) {
            message = new SimpleArmSettingsUpdateRequest();
        } else if ("AA".equals(unsequencedMessageType)) {
            message = new SimpleArmSettingsUpdateResponse();
        } else if ("2S".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateRequest();
        } else if ("2R".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateResponse();
        } else if ("qq".equals(unsequencedMessageType)) {
            message = new SimpleBulkQuoteMessage();
        } else if ("QR".equals(unsequencedMessageType)) {
            message = new SimpleBulkQuoteResponse();
        } else if ("eq".equals(unsequencedMessageType)) {
            message = new SimpleEnhancedQuoteEQuoteMessage();
        } else if ("ce".equals(unsequencedMessageType)) {
            message = new ComplexEnhancedQuoteEQuoteMessage();
        } else if ("xq".equals(unsequencedMessageType)) {
            message = new SimpleMassQuoteCancelRequest();
        } else if ("XR".equals(unsequencedMessageType)) {
            message = new SimpleMassQuoteCancelResponse();
        } else if ("xk".equals(unsequencedMessageType)) {
            message = new MassLiquidityCancelRequestSimpleAndComplex();
        } else if ("XP".equals(unsequencedMessageType)) {
            message = new MassLiquidityCancelResponse();
        } else if ("PX".equals(unsequencedMessageType)) {
            message = new SimpleQuoteProtectionResetRequest();
        } else if ("PR".equals(unsequencedMessageType)) {
            message = new SimpleQuoteProtectionResetResponse();
        } else if ("PC".equals(unsequencedMessageType)) {
            message = new LiquidityProtectionResetRequest();
        } else if ("PK".equals(unsequencedMessageType)) {
            message = new LiquidityProtectionResetResponse();
        } else if ("SS".equals(unsequencedMessageType)) {
            message = new SingleSideLiquidityProtectionResetRequest();
        } else if ("SR".equals(unsequencedMessageType)) {
            message = new SingleSideLiquidityProtectionResetResponse();
        } else if ("QP".equals(unsequencedMessageType)) {
            message = new SimpleQuoteProtectionTriggerNotification();
        } else if ("QC".equals(unsequencedMessageType)) {
            message = new ComplexLiquidityProtectionTriggerNotification();
        } else if ("XN".equals(unsequencedMessageType)) {
            message = new CancelNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
