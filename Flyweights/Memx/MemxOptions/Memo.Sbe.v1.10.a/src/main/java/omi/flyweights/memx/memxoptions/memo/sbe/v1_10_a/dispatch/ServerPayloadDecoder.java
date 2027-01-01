package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.dispatch;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuoteComponentNewMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportBulkQuotePendingNewMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportCanceledMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportNewMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingCancelMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportPendingReplaceMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRejectedMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportReplacedMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportRestatementMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeBreakMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ExecutionReportTradeMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutAcceptedMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutRejectMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutDoneMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRejectMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelDoneMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRejectMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRejectMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.PendingMassCancelMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.UserNotificationMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final ExecutionReportNewMessage executionReportNewMessage = new ExecutionReportNewMessage();

    private final ExecutionReportBulkQuotePendingNewMessage executionReportBulkQuotePendingNewMessage = new ExecutionReportBulkQuotePendingNewMessage();

    private final ExecutionReportBulkQuoteComponentNewMessage executionReportBulkQuoteComponentNewMessage = new ExecutionReportBulkQuoteComponentNewMessage();

    private final ExecutionReportRejectedMessage executionReportRejectedMessage = new ExecutionReportRejectedMessage();

    private final ExecutionReportTradeMessage executionReportTradeMessage = new ExecutionReportTradeMessage();

    private final ExecutionReportPendingCancelMessage executionReportPendingCancelMessage = new ExecutionReportPendingCancelMessage();

    private final ExecutionReportCanceledMessage executionReportCanceledMessage = new ExecutionReportCanceledMessage();

    private final ExecutionReportPendingReplaceMessage executionReportPendingReplaceMessage = new ExecutionReportPendingReplaceMessage();

    private final ExecutionReportReplacedMessage executionReportReplacedMessage = new ExecutionReportReplacedMessage();

    private final ExecutionReportTradeCorrectionMessage executionReportTradeCorrectionMessage = new ExecutionReportTradeCorrectionMessage();

    private final ExecutionReportTradeBreakMessage executionReportTradeBreakMessage = new ExecutionReportTradeBreakMessage();

    private final ExecutionReportRestatementMessage executionReportRestatementMessage = new ExecutionReportRestatementMessage();

    private final PendingMassCancelMessage pendingMassCancelMessage = new PendingMassCancelMessage();

    private final MassCancelRejectMessage massCancelRejectMessage = new MassCancelRejectMessage();

    private final MassCancelDoneMessage massCancelDoneMessage = new MassCancelDoneMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final UserNotificationMessage userNotificationMessage = new UserNotificationMessage();

    private final MassCancelClearLockoutRejectMessage massCancelClearLockoutRejectMessage = new MassCancelClearLockoutRejectMessage();

    private final MassCancelClearLockoutDoneMessage massCancelClearLockoutDoneMessage = new MassCancelClearLockoutDoneMessage();

    private final MassCancelBulkClearLockoutRejectMessage massCancelBulkClearLockoutRejectMessage = new MassCancelBulkClearLockoutRejectMessage();

    private final MassCancelBulkClearLockoutAcceptedMessage massCancelBulkClearLockoutAcceptedMessage = new MassCancelBulkClearLockoutAcceptedMessage();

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
     * @throws omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 11L) {
            executionReportNewMessage.wrap(buffer, offset, end);
            return executionReportNewMessage;
        }
        if (templateId == 12L) {
            executionReportBulkQuotePendingNewMessage.wrap(buffer, offset, end);
            return executionReportBulkQuotePendingNewMessage;
        }
        if (templateId == 13L) {
            executionReportBulkQuoteComponentNewMessage.wrap(buffer, offset, end);
            return executionReportBulkQuoteComponentNewMessage;
        }
        if (templateId == 14L) {
            executionReportRejectedMessage.wrap(buffer, offset, end);
            return executionReportRejectedMessage;
        }
        if (templateId == 15L) {
            executionReportTradeMessage.wrap(buffer, offset, end);
            return executionReportTradeMessage;
        }
        if (templateId == 16L) {
            executionReportPendingCancelMessage.wrap(buffer, offset, end);
            return executionReportPendingCancelMessage;
        }
        if (templateId == 17L) {
            executionReportCanceledMessage.wrap(buffer, offset, end);
            return executionReportCanceledMessage;
        }
        if (templateId == 18L) {
            executionReportPendingReplaceMessage.wrap(buffer, offset, end);
            return executionReportPendingReplaceMessage;
        }
        if (templateId == 19L) {
            executionReportReplacedMessage.wrap(buffer, offset, end);
            return executionReportReplacedMessage;
        }
        if (templateId == 20L) {
            executionReportTradeCorrectionMessage.wrap(buffer, offset, end);
            return executionReportTradeCorrectionMessage;
        }
        if (templateId == 21L) {
            executionReportTradeBreakMessage.wrap(buffer, offset, end);
            return executionReportTradeBreakMessage;
        }
        if (templateId == 22L) {
            executionReportRestatementMessage.wrap(buffer, offset, end);
            return executionReportRestatementMessage;
        }
        if (templateId == 23L) {
            pendingMassCancelMessage.wrap(buffer, offset, end);
            return pendingMassCancelMessage;
        }
        if (templateId == 24L) {
            massCancelRejectMessage.wrap(buffer, offset, end);
            return massCancelRejectMessage;
        }
        if (templateId == 25L) {
            massCancelDoneMessage.wrap(buffer, offset, end);
            return massCancelDoneMessage;
        }
        if (templateId == 26L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (templateId == 29L) {
            userNotificationMessage.wrap(buffer, offset, end);
            return userNotificationMessage;
        }
        if (templateId == 30L) {
            massCancelClearLockoutRejectMessage.wrap(buffer, offset, end);
            return massCancelClearLockoutRejectMessage;
        }
        if (templateId == 31L) {
            massCancelClearLockoutDoneMessage.wrap(buffer, offset, end);
            return massCancelClearLockoutDoneMessage;
        }
        if (templateId == 35L) {
            massCancelBulkClearLockoutRejectMessage.wrap(buffer, offset, end);
            return massCancelBulkClearLockoutRejectMessage;
        }
        if (templateId == 36L) {
            massCancelBulkClearLockoutAcceptedMessage.wrap(buffer, offset, end);
            return massCancelBulkClearLockoutAcceptedMessage;
        }
        return null;
    }
}
