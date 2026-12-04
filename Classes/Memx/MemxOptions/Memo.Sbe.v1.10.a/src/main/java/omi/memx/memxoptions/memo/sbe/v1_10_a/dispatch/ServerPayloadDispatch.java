package omi.memx.memxoptions.memo.sbe.v1_10_a.dispatch;

import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuoteComponentNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuotePendingNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportCanceledMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportNewMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingCancelMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingReplaceMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRejectedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportReplacedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRestatementMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeBreakMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutAcceptedMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutDoneMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelDoneMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRejectMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.PendingMassCancelMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.UserNotificationMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: AllocationInstructionAckMessage, AllocationInstructionAlertMessage.</p>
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
        if (templateId == 11L) {
            message = new ExecutionReportNewMessage();
        } else if (templateId == 12L) {
            message = new ExecutionReportBulkQuotePendingNewMessage();
        } else if (templateId == 13L) {
            message = new ExecutionReportBulkQuoteComponentNewMessage();
        } else if (templateId == 14L) {
            message = new ExecutionReportRejectedMessage();
        } else if (templateId == 15L) {
            message = new ExecutionReportTradeMessage();
        } else if (templateId == 16L) {
            message = new ExecutionReportPendingCancelMessage();
        } else if (templateId == 17L) {
            message = new ExecutionReportCanceledMessage();
        } else if (templateId == 18L) {
            message = new ExecutionReportPendingReplaceMessage();
        } else if (templateId == 19L) {
            message = new ExecutionReportReplacedMessage();
        } else if (templateId == 20L) {
            message = new ExecutionReportTradeCorrectionMessage();
        } else if (templateId == 21L) {
            message = new ExecutionReportTradeBreakMessage();
        } else if (templateId == 22L) {
            message = new ExecutionReportRestatementMessage();
        } else if (templateId == 23L) {
            message = new PendingMassCancelMessage();
        } else if (templateId == 24L) {
            message = new MassCancelRejectMessage();
        } else if (templateId == 25L) {
            message = new MassCancelDoneMessage();
        } else if (templateId == 26L) {
            message = new OrderCancelRejectMessage();
        } else if (templateId == 29L) {
            message = new UserNotificationMessage();
        } else if (templateId == 30L) {
            message = new MassCancelClearLockoutRejectMessage();
        } else if (templateId == 31L) {
            message = new MassCancelClearLockoutDoneMessage();
        } else if (templateId == 35L) {
            message = new MassCancelBulkClearLockoutRejectMessage();
        } else if (templateId == 36L) {
            message = new MassCancelBulkClearLockoutAcceptedMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
