package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.dispatch;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongOneSidedBulkQuoteMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.LongTwoSidedBulkQuoteMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearAllLockoutsRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelClearLockoutRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.MassCancelRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.NewOrderSingleMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.OrderCancelRequestMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortOneSidedBulkQuoteMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application.ShortTwoSidedBulkQuoteMessage;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final ShortTwoSidedBulkQuoteMessage shortTwoSidedBulkQuoteMessage = new ShortTwoSidedBulkQuoteMessage();

    private final LongTwoSidedBulkQuoteMessage longTwoSidedBulkQuoteMessage = new LongTwoSidedBulkQuoteMessage();

    private final ShortOneSidedBulkQuoteMessage shortOneSidedBulkQuoteMessage = new ShortOneSidedBulkQuoteMessage();

    private final LongOneSidedBulkQuoteMessage longOneSidedBulkQuoteMessage = new LongOneSidedBulkQuoteMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final MassCancelRequestMessage massCancelRequestMessage = new MassCancelRequestMessage();

    private final MassCancelClearLockoutRequestMessage massCancelClearLockoutRequestMessage = new MassCancelClearLockoutRequestMessage();

    private final MassCancelBulkClearAllLockoutsRequestMessage massCancelBulkClearAllLockoutsRequestMessage = new MassCancelBulkClearAllLockoutsRequestMessage();

    private final MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage massCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage = new MassCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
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
        if (templateId == 1L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 2L) {
            shortTwoSidedBulkQuoteMessage.wrap(buffer, offset, end);
            return shortTwoSidedBulkQuoteMessage;
        }
        if (templateId == 3L) {
            longTwoSidedBulkQuoteMessage.wrap(buffer, offset, end);
            return longTwoSidedBulkQuoteMessage;
        }
        if (templateId == 4L) {
            shortOneSidedBulkQuoteMessage.wrap(buffer, offset, end);
            return shortOneSidedBulkQuoteMessage;
        }
        if (templateId == 5L) {
            longOneSidedBulkQuoteMessage.wrap(buffer, offset, end);
            return longOneSidedBulkQuoteMessage;
        }
        if (templateId == 6L) {
            orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
            return orderCancelReplaceRequestMessage;
        }
        if (templateId == 7L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 8L) {
            massCancelRequestMessage.wrap(buffer, offset, end);
            return massCancelRequestMessage;
        }
        if (templateId == 9L) {
            massCancelClearLockoutRequestMessage.wrap(buffer, offset, end);
            return massCancelClearLockoutRequestMessage;
        }
        if (templateId == 32L) {
            massCancelBulkClearAllLockoutsRequestMessage.wrap(buffer, offset, end);
            return massCancelBulkClearAllLockoutsRequestMessage;
        }
        if (templateId == 33L) {
            massCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage.wrap(buffer, offset, end);
            return massCancelBulkClearLockoutsByEfidOrUnderlierRequestMessage;
        }
        return null;
    }
}
