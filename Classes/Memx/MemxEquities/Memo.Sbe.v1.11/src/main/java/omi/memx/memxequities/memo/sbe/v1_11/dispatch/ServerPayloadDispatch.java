package omi.memx.memxequities.memo.sbe.v1_11.dispatch;

import java.util.Optional;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportCanceledMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportNewMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportPendingCancelMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportPendingNewMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportPendingReplaceMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportRejectedMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportReplacedMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportRestatementMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportTradeBreakMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.ExecutionReportTradeMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.MassCancelDoneMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.MassCancelRejectMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.OrderCancelRejectMessage;
import omi.memx.memxequities.memo.sbe.v1_11.messages.application.PendingMassCancelMessage;
import omi.memx.memxequities.memo.sbe.v1_11.types.Message;

/**
 * Selects the message a Server Payload branch holds by its Template Id.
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
        if (templateId == 5L) {
            message = new ExecutionReportPendingNewMessage();
        } else if (templateId == 6L) {
            message = new ExecutionReportNewMessage();
        } else if (templateId == 7L) {
            message = new ExecutionReportRejectedMessage();
        } else if (templateId == 8L) {
            message = new ExecutionReportTradeMessage();
        } else if (templateId == 9L) {
            message = new ExecutionReportPendingCancelMessage();
        } else if (templateId == 10L) {
            message = new PendingMassCancelMessage();
        } else if (templateId == 11L) {
            message = new ExecutionReportCanceledMessage();
        } else if (templateId == 12L) {
            message = new MassCancelDoneMessage();
        } else if (templateId == 13L) {
            message = new ExecutionReportPendingReplaceMessage();
        } else if (templateId == 14L) {
            message = new ExecutionReportReplacedMessage();
        } else if (templateId == 15L) {
            message = new ExecutionReportTradeCorrectionMessage();
        } else if (templateId == 16L) {
            message = new ExecutionReportTradeBreakMessage();
        } else if (templateId == 17L) {
            message = new ExecutionReportRestatementMessage();
        } else if (templateId == 18L) {
            message = new OrderCancelRejectMessage();
        } else if (templateId == 20L) {
            message = new MassCancelRejectMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
