package omi.miax.miaxoptions.expressinterface.mei.v1_8.dispatch;

import java.util.Optional;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateRequest;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.Arm2UnderlyingLevelProtectionSettingsUpdateResponse;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.ArmSettingsUpdateRequest;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.ArmSettingsUpdateResponse;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.BulkQuoteMessage;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.BulkQuoteResponse;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.CancelNotification;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.EnhancedQuoteEQuoteMessage;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.MassQuoteCancelRequest;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.MassQuoteCancelResponse;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.QuoteProtectionResetRequest;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.QuoteProtectionResetResponse;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.messages.application.QuoteProtectionTriggerNotification;
import omi.miax.miaxoptions.expressinterface.mei.v1_8.types.Message;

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
            message = new ArmSettingsUpdateRequest();
        } else if ("AA".equals(unsequencedMessageType)) {
            message = new ArmSettingsUpdateResponse();
        } else if ("2S".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateRequest();
        } else if ("2R".equals(unsequencedMessageType)) {
            message = new Arm2UnderlyingLevelProtectionSettingsUpdateResponse();
        } else if ("QM".equals(unsequencedMessageType)) {
            message = new BulkQuoteMessage();
        } else if ("QR".equals(unsequencedMessageType)) {
            message = new BulkQuoteResponse();
        } else if ("EQ".equals(unsequencedMessageType)) {
            message = new EnhancedQuoteEQuoteMessage();
        } else if ("XQ".equals(unsequencedMessageType)) {
            message = new MassQuoteCancelRequest();
        } else if ("XR".equals(unsequencedMessageType)) {
            message = new MassQuoteCancelResponse();
        } else if ("PX".equals(unsequencedMessageType)) {
            message = new QuoteProtectionResetRequest();
        } else if ("PR".equals(unsequencedMessageType)) {
            message = new QuoteProtectionResetResponse();
        } else if ("QP".equals(unsequencedMessageType)) {
            message = new QuoteProtectionTriggerNotification();
        } else if ("XN".equals(unsequencedMessageType)) {
            message = new CancelNotification();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
