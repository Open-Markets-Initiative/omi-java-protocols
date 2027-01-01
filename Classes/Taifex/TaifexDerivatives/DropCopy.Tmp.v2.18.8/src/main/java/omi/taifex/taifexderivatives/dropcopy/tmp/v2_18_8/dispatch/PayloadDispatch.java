package omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.dispatch;

import java.util.Optional;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.ActivateApplicationSystemConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.ActivateApplicationSystemMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.ConfirmConnectionMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.ConnectionConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.DropCopyInitiateOperationConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.DropCopyInitiateOperationMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.ErrorReportMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.FinalSequentialNumberNotificationForGroupMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.FlexDropCopyInitiateOperationConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.FlexDropCopyInitiateOperationMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.FlexErrorReportMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.LogonNoticeMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.LogoutConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.LogoutMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.OrderStatusReportLongFormatMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.OrderStatusReportMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.RequestLogonMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.WakeUpCallConfirmedMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.messages.application.WakeUpCallMessage;
import omi.taifex.taifexderivatives.dropcopy.tmp.v2_18_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 *
 * <p>Messages it may select that this library does not decode: FlexOrderStatusReportMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 10L) {
            message = new WakeUpCallMessage();
        } else if (messageType == 20L) {
            message = new WakeUpCallConfirmedMessage();
        } else if (messageType == 30L) {
            message = new LogonNoticeMessage();
        } else if (messageType == 230L) {
            message = new FinalSequentialNumberNotificationForGroupMessage();
        } else if (messageType == 40L) {
            message = new RequestLogonMessage();
        } else if (messageType == 50L) {
            message = new ActivateApplicationSystemMessage();
        } else if (messageType == 60L) {
            message = new ActivateApplicationSystemConfirmedMessage();
        } else if (messageType == 70L) {
            message = new LogoutMessage();
        } else if (messageType == 80L) {
            message = new LogoutConfirmedMessage();
        } else if (messageType == 104L) {
            message = new ConfirmConnectionMessage();
        } else if (messageType == 105L) {
            message = new ConnectionConfirmedMessage();
        } else if (messageType == 102L) {
            message = new OrderStatusReportMessage();
        } else if (messageType == 132L) {
            message = new OrderStatusReportLongFormatMessage();
        } else if (messageType == 103L) {
            message = new ErrorReportMessage();
        } else if (messageType == 203L) {
            message = new FlexErrorReportMessage();
        } else if (messageType == 115L) {
            message = new DropCopyInitiateOperationMessage();
        } else if (messageType == 116L) {
            message = new DropCopyInitiateOperationConfirmedMessage();
        } else if (messageType == 215L) {
            message = new FlexDropCopyInitiateOperationMessage();
        } else if (messageType == 216L) {
            message = new FlexDropCopyInitiateOperationConfirmedMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
