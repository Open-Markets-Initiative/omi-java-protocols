package omi.memx.memxoptions.memo.sbe.v1_10_a.dispatch;

import java.util.Optional;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongOneSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongTwoSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearAllLockoutsRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.NewOrderSingleMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelReplaceRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRequestMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortOneSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortTwoSidedBulkQuoteMessage;
import omi.memx.memxoptions.memo.sbe.v1_10_a.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: AllocationInstructionMessage.</p>
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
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
        if (templateId == 1L) {
            message = new NewOrderSingleMessage();
        } else if (templateId == 2L) {
            message = new ShortTwoSidedBulkQuoteMessage();
        } else if (templateId == 3L) {
            message = new LongTwoSidedBulkQuoteMessage();
        } else if (templateId == 4L) {
            message = new ShortOneSidedBulkQuoteMessage();
        } else if (templateId == 5L) {
            message = new LongOneSidedBulkQuoteMessage();
        } else if (templateId == 6L) {
            message = new OrderCancelReplaceRequestMessage();
        } else if (templateId == 7L) {
            message = new OrderCancelRequestMessage();
        } else if (templateId == 8L) {
            message = new MassCancelRequestMessage();
        } else if (templateId == 9L) {
            message = new MassCancelClearLockoutRequestMessage();
        } else if (templateId == 32L) {
            message = new MassCancelBulkClearAllLockoutsRequestMessage();
        } else if (templateId == 33L) {
            message = new MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
