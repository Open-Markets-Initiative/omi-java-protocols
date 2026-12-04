package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.dispatch;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.AddFlexibleInstrument;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.AddScaledSimpleInstrument;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.AuctionBbo;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.AuctionClearingPrice;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.CrossRequest;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.ExecutionSummary;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.FullOrderExecution;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.Heartbeat;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.InstrumentStateChange;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.OrderAdd;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.OrderDelete;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.OrderMassDelete;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.OrderModify;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.OrderModifySamePrio;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.PartialOrderExecution;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.ProductStateChange;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.ProductSummary;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.QuoteRequest;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.SnapshotOrder;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.TesTradeReport;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.TopOfBook;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application.TradeReport;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AddFlexibleInstrument addFlexibleInstrument = new AddFlexibleInstrument();

    private final AddScaledSimpleInstrument addScaledSimpleInstrument = new AddScaledSimpleInstrument();

    private final AuctionBbo auctionBbo = new AuctionBbo();

    private final AuctionClearingPrice auctionClearingPrice = new AuctionClearingPrice();

    private final CrossRequest crossRequest = new CrossRequest();

    private final ExecutionSummary executionSummary = new ExecutionSummary();

    private final FullOrderExecution fullOrderExecution = new FullOrderExecution();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InstrumentStateChange instrumentStateChange = new InstrumentStateChange();

    private final OrderAdd orderAdd = new OrderAdd();

    private final OrderDelete orderDelete = new OrderDelete();

    private final OrderMassDelete orderMassDelete = new OrderMassDelete();

    private final OrderModify orderModify = new OrderModify();

    private final OrderModifySamePrio orderModifySamePrio = new OrderModifySamePrio();

    private final PartialOrderExecution partialOrderExecution = new PartialOrderExecution();

    private final ProductStateChange productStateChange = new ProductStateChange();

    private final ProductSummary productSummary = new ProductSummary();

    private final QuoteRequest quoteRequest = new QuoteRequest();

    private final SnapshotOrder snapshotOrder = new SnapshotOrder();

    private final TesTradeReport tesTradeReport = new TesTradeReport();

    private final TopOfBook topOfBook = new TopOfBook();

    private final TradeReport tradeReport = new TradeReport();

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
     * @throws omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 13401L) {
            addFlexibleInstrument.wrap(buffer, offset, end);
            return addFlexibleInstrument;
        }
        if (templateId == 13402L) {
            addScaledSimpleInstrument.wrap(buffer, offset, end);
            return addScaledSimpleInstrument;
        }
        if (templateId == 13500L) {
            auctionBbo.wrap(buffer, offset, end);
            return auctionBbo;
        }
        if (templateId == 13501L) {
            auctionClearingPrice.wrap(buffer, offset, end);
            return auctionClearingPrice;
        }
        if (templateId == 13502L) {
            crossRequest.wrap(buffer, offset, end);
            return crossRequest;
        }
        if (templateId == 13202L) {
            executionSummary.wrap(buffer, offset, end);
            return executionSummary;
        }
        if (templateId == 13104L) {
            fullOrderExecution.wrap(buffer, offset, end);
            return fullOrderExecution;
        }
        if (templateId == 13001L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (templateId == 13301L) {
            instrumentStateChange.wrap(buffer, offset, end);
            return instrumentStateChange;
        }
        if (templateId == 13100L) {
            orderAdd.wrap(buffer, offset, end);
            return orderAdd;
        }
        if (templateId == 13102L) {
            orderDelete.wrap(buffer, offset, end);
            return orderDelete;
        }
        if (templateId == 13103L) {
            orderMassDelete.wrap(buffer, offset, end);
            return orderMassDelete;
        }
        if (templateId == 13101L) {
            orderModify.wrap(buffer, offset, end);
            return orderModify;
        }
        if (templateId == 13106L) {
            orderModifySamePrio.wrap(buffer, offset, end);
            return orderModifySamePrio;
        }
        if (templateId == 13105L) {
            partialOrderExecution.wrap(buffer, offset, end);
            return partialOrderExecution;
        }
        if (templateId == 13300L) {
            productStateChange.wrap(buffer, offset, end);
            return productStateChange;
        }
        if (templateId == 13600L) {
            productSummary.wrap(buffer, offset, end);
            return productSummary;
        }
        if (templateId == 13503L) {
            quoteRequest.wrap(buffer, offset, end);
            return quoteRequest;
        }
        if (templateId == 13602L) {
            snapshotOrder.wrap(buffer, offset, end);
            return snapshotOrder;
        }
        if (templateId == 13203L) {
            tesTradeReport.wrap(buffer, offset, end);
            return tesTradeReport;
        }
        if (templateId == 13504L) {
            topOfBook.wrap(buffer, offset, end);
            return topOfBook;
        }
        if (templateId == 13201L) {
            tradeReport.wrap(buffer, offset, end);
            return tradeReport;
        }
        return null;
    }
}
