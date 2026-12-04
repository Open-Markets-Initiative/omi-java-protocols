package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.dispatch;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.AuctionBestBidOfferMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.AuctionClearingPriceMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.ExecutionSummaryMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.FullOrderExecutionMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.HeartbeatMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.InstrumentInfoMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.InstrumentStateChangeMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.LppRangeMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.OrderAddMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.OrderDeleteMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.OrderMassDeleteMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.OrderModifyMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.OrderModifySamePriorityMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.PartialOrderExecutionMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.ProductStateChangeMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.ProductSummaryMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.SnapshotOrderMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application.TopOfBookMessage;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final ProductSummaryMessage productSummaryMessage = new ProductSummaryMessage();

    private final SnapshotOrderMessage snapshotOrderMessage = new SnapshotOrderMessage();

    private final AuctionBestBidOfferMessage auctionBestBidOfferMessage = new AuctionBestBidOfferMessage();

    private final AuctionClearingPriceMessage auctionClearingPriceMessage = new AuctionClearingPriceMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderModifyMessage orderModifyMessage = new OrderModifyMessage();

    private final OrderModifySamePriorityMessage orderModifySamePriorityMessage = new OrderModifySamePriorityMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderMassDeleteMessage orderMassDeleteMessage = new OrderMassDeleteMessage();

    private final PartialOrderExecutionMessage partialOrderExecutionMessage = new PartialOrderExecutionMessage();

    private final FullOrderExecutionMessage fullOrderExecutionMessage = new FullOrderExecutionMessage();

    private final ExecutionSummaryMessage executionSummaryMessage = new ExecutionSummaryMessage();

    private final InstrumentInfoMessage instrumentInfoMessage = new InstrumentInfoMessage();

    private final LppRangeMessage lppRangeMessage = new LppRangeMessage();

    private final ProductStateChangeMessage productStateChangeMessage = new ProductStateChangeMessage();

    private final InstrumentStateChangeMessage instrumentStateChangeMessage = new InstrumentStateChangeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 13001L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 13600L) {
            productSummaryMessage.wrap(buffer, offset, end);
            return productSummaryMessage;
        }
        if (templateId == 13602L) {
            snapshotOrderMessage.wrap(buffer, offset, end);
            return snapshotOrderMessage;
        }
        if (templateId == 13500L) {
            auctionBestBidOfferMessage.wrap(buffer, offset, end);
            return auctionBestBidOfferMessage;
        }
        if (templateId == 13501L) {
            auctionClearingPriceMessage.wrap(buffer, offset, end);
            return auctionClearingPriceMessage;
        }
        if (templateId == 13504L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (templateId == 13100L) {
            orderAddMessage.wrap(buffer, offset, end);
            return orderAddMessage;
        }
        if (templateId == 13101L) {
            orderModifyMessage.wrap(buffer, offset, end);
            return orderModifyMessage;
        }
        if (templateId == 13106L) {
            orderModifySamePriorityMessage.wrap(buffer, offset, end);
            return orderModifySamePriorityMessage;
        }
        if (templateId == 13102L) {
            orderDeleteMessage.wrap(buffer, offset, end);
            return orderDeleteMessage;
        }
        if (templateId == 13103L) {
            orderMassDeleteMessage.wrap(buffer, offset, end);
            return orderMassDeleteMessage;
        }
        if (templateId == 13105L) {
            partialOrderExecutionMessage.wrap(buffer, offset, end);
            return partialOrderExecutionMessage;
        }
        if (templateId == 13104L) {
            fullOrderExecutionMessage.wrap(buffer, offset, end);
            return fullOrderExecutionMessage;
        }
        if (templateId == 13202L) {
            executionSummaryMessage.wrap(buffer, offset, end);
            return executionSummaryMessage;
        }
        if (templateId == 13203L) {
            instrumentInfoMessage.wrap(buffer, offset, end);
            return instrumentInfoMessage;
        }
        if (templateId == 13204L) {
            lppRangeMessage.wrap(buffer, offset, end);
            return lppRangeMessage;
        }
        if (templateId == 13300L) {
            productStateChangeMessage.wrap(buffer, offset, end);
            return productStateChangeMessage;
        }
        if (templateId == 13301L) {
            instrumentStateChangeMessage.wrap(buffer, offset, end);
            return instrumentStateChangeMessage;
        }
        return null;
    }
}
