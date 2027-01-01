package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.dispatch;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportCanceledMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportNewMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportPendingCancelMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportPendingNewMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportPendingReplaceMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportRejectedMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportReplacedMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportRestatementMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportTradeBreakMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.ExecutionReportTradeMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.MassCancelDoneMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.MassCancelRejectMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.OrderCancelRejectMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.PendingMassCancelMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final ExecutionReportPendingNewMessage executionReportPendingNewMessage = new ExecutionReportPendingNewMessage();

    private final ExecutionReportNewMessage executionReportNewMessage = new ExecutionReportNewMessage();

    private final ExecutionReportRejectedMessage executionReportRejectedMessage = new ExecutionReportRejectedMessage();

    private final ExecutionReportTradeMessage executionReportTradeMessage = new ExecutionReportTradeMessage();

    private final ExecutionReportPendingCancelMessage executionReportPendingCancelMessage = new ExecutionReportPendingCancelMessage();

    private final PendingMassCancelMessage pendingMassCancelMessage = new PendingMassCancelMessage();

    private final ExecutionReportCanceledMessage executionReportCanceledMessage = new ExecutionReportCanceledMessage();

    private final MassCancelDoneMessage massCancelDoneMessage = new MassCancelDoneMessage();

    private final ExecutionReportPendingReplaceMessage executionReportPendingReplaceMessage = new ExecutionReportPendingReplaceMessage();

    private final ExecutionReportReplacedMessage executionReportReplacedMessage = new ExecutionReportReplacedMessage();

    private final ExecutionReportTradeCorrectionMessage executionReportTradeCorrectionMessage = new ExecutionReportTradeCorrectionMessage();

    private final ExecutionReportTradeBreakMessage executionReportTradeBreakMessage = new ExecutionReportTradeBreakMessage();

    private final ExecutionReportRestatementMessage executionReportRestatementMessage = new ExecutionReportRestatementMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final MassCancelRejectMessage massCancelRejectMessage = new MassCancelRejectMessage();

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
     * @throws omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 5L) {
            executionReportPendingNewMessage.wrap(buffer, offset, end);
            return executionReportPendingNewMessage;
        }
        if (templateId == 6L) {
            executionReportNewMessage.wrap(buffer, offset, end);
            return executionReportNewMessage;
        }
        if (templateId == 7L) {
            executionReportRejectedMessage.wrap(buffer, offset, end);
            return executionReportRejectedMessage;
        }
        if (templateId == 8L) {
            executionReportTradeMessage.wrap(buffer, offset, end);
            return executionReportTradeMessage;
        }
        if (templateId == 9L) {
            executionReportPendingCancelMessage.wrap(buffer, offset, end);
            return executionReportPendingCancelMessage;
        }
        if (templateId == 10L) {
            pendingMassCancelMessage.wrap(buffer, offset, end);
            return pendingMassCancelMessage;
        }
        if (templateId == 11L) {
            executionReportCanceledMessage.wrap(buffer, offset, end);
            return executionReportCanceledMessage;
        }
        if (templateId == 12L) {
            massCancelDoneMessage.wrap(buffer, offset, end);
            return massCancelDoneMessage;
        }
        if (templateId == 13L) {
            executionReportPendingReplaceMessage.wrap(buffer, offset, end);
            return executionReportPendingReplaceMessage;
        }
        if (templateId == 14L) {
            executionReportReplacedMessage.wrap(buffer, offset, end);
            return executionReportReplacedMessage;
        }
        if (templateId == 15L) {
            executionReportTradeCorrectionMessage.wrap(buffer, offset, end);
            return executionReportTradeCorrectionMessage;
        }
        if (templateId == 16L) {
            executionReportTradeBreakMessage.wrap(buffer, offset, end);
            return executionReportTradeBreakMessage;
        }
        if (templateId == 17L) {
            executionReportRestatementMessage.wrap(buffer, offset, end);
            return executionReportRestatementMessage;
        }
        if (templateId == 18L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (templateId == 20L) {
            massCancelRejectMessage.wrap(buffer, offset, end);
            return massCancelRejectMessage;
        }
        return null;
    }
}
