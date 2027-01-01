package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.dispatch;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.AuctionSummaryMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.ClassStateChangeMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.CollarsMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndReferentialMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.EndRefreshMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.GlobalMarketActivitySummaryMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexCompositionMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndexSummaryMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.IndicativeMatchingPriceMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.MailMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderUpdateMarketSheetMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.OrderbookRetransmissionDelimiterMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.PriceUpdateMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.QuotesMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.RealTimeIndexMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.ReferentialMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.SessionTimetableMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartReferentialMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.StartRefreshMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.StockStateChangeMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCancellationMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeCreationMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.TradeFullInformationMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application.VwapClosingPriceMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StockStateChangeMessage stockStateChangeMessage = new StockStateChangeMessage();

    private final ClassStateChangeMessage classStateChangeMessage = new ClassStateChangeMessage();

    private final MailMessage mailMessage = new MailMessage();

    private final IndicativeMatchingPriceMessage indicativeMatchingPriceMessage = new IndicativeMatchingPriceMessage();

    private final CollarsMessage collarsMessage = new CollarsMessage();

    private final SessionTimetableMessage sessionTimetableMessage = new SessionTimetableMessage();

    private final GlobalMarketActivitySummaryMessage globalMarketActivitySummaryMessage = new GlobalMarketActivitySummaryMessage();

    private final StartReferentialMessage startReferentialMessage = new StartReferentialMessage();

    private final EndReferentialMessage endReferentialMessage = new EndReferentialMessage();

    private final ReferentialMessage referentialMessage = new ReferentialMessage();

    private final TradeCreationMessage tradeCreationMessage = new TradeCreationMessage();

    private final TradeCancellationMessage tradeCancellationMessage = new TradeCancellationMessage();

    private final TradeFullInformationMessage tradeFullInformationMessage = new TradeFullInformationMessage();

    private final PriceUpdateMessage priceUpdateMessage = new PriceUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final VwapClosingPriceMessage vwapClosingPriceMessage = new VwapClosingPriceMessage();

    private final QuotesMessage quotesMessage = new QuotesMessage();

    private final OrderUpdateMarketSheetMessage orderUpdateMarketSheetMessage = new OrderUpdateMarketSheetMessage();

    private final OrderbookRetransmissionDelimiterMessage orderbookRetransmissionDelimiterMessage = new OrderbookRetransmissionDelimiterMessage();

    private final RealTimeIndexMessage realTimeIndexMessage = new RealTimeIndexMessage();

    private final IndexSummaryMessage indexSummaryMessage = new IndexSummaryMessage();

    private final IndexCompositionMessage indexCompositionMessage = new IndexCompositionMessage();

    private final StartRefreshMessage startRefreshMessage = new StartRefreshMessage();

    private final EndRefreshMessage endRefreshMessage = new EndRefreshMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 505L) {
            stockStateChangeMessage.wrap(buffer, offset, end);
            return stockStateChangeMessage;
        }
        if (messageType == 516L) {
            classStateChangeMessage.wrap(buffer, offset, end);
            return classStateChangeMessage;
        }
        if (messageType == 523L) {
            mailMessage.wrap(buffer, offset, end);
            return mailMessage;
        }
        if (messageType == 530L) {
            indicativeMatchingPriceMessage.wrap(buffer, offset, end);
            return indicativeMatchingPriceMessage;
        }
        if (messageType == 537L) {
            collarsMessage.wrap(buffer, offset, end);
            return collarsMessage;
        }
        if (messageType == 539L) {
            sessionTimetableMessage.wrap(buffer, offset, end);
            return sessionTimetableMessage;
        }
        if (messageType == 545L) {
            globalMarketActivitySummaryMessage.wrap(buffer, offset, end);
            return globalMarketActivitySummaryMessage;
        }
        if (messageType == 550L) {
            startReferentialMessage.wrap(buffer, offset, end);
            return startReferentialMessage;
        }
        if (messageType == 551L) {
            endReferentialMessage.wrap(buffer, offset, end);
            return endReferentialMessage;
        }
        if (messageType == 555L) {
            referentialMessage.wrap(buffer, offset, end);
            return referentialMessage;
        }
        if (messageType == 220L) {
            tradeCreationMessage.wrap(buffer, offset, end);
            return tradeCreationMessage;
        }
        if (messageType == 221L) {
            tradeCancellationMessage.wrap(buffer, offset, end);
            return tradeCancellationMessage;
        }
        if (messageType == 240L) {
            tradeFullInformationMessage.wrap(buffer, offset, end);
            return tradeFullInformationMessage;
        }
        if (messageType == 241L) {
            priceUpdateMessage.wrap(buffer, offset, end);
            return priceUpdateMessage;
        }
        if (messageType == 245L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 247L) {
            vwapClosingPriceMessage.wrap(buffer, offset, end);
            return vwapClosingPriceMessage;
        }
        if (messageType == 140L) {
            quotesMessage.wrap(buffer, offset, end);
            return quotesMessage;
        }
        if (messageType == 230L) {
            orderUpdateMarketSheetMessage.wrap(buffer, offset, end);
            return orderUpdateMarketSheetMessage;
        }
        if (messageType == 231L) {
            orderbookRetransmissionDelimiterMessage.wrap(buffer, offset, end);
            return orderbookRetransmissionDelimiterMessage;
        }
        if (messageType == 542L) {
            realTimeIndexMessage.wrap(buffer, offset, end);
            return realTimeIndexMessage;
        }
        if (messageType == 543L) {
            indexSummaryMessage.wrap(buffer, offset, end);
            return indexSummaryMessage;
        }
        if (messageType == 544L) {
            indexCompositionMessage.wrap(buffer, offset, end);
            return indexCompositionMessage;
        }
        if (messageType == 580L) {
            startRefreshMessage.wrap(buffer, offset, end);
            return startRefreshMessage;
        }
        if (messageType == 581L) {
            endRefreshMessage.wrap(buffer, offset, end);
            return endRefreshMessage;
        }
        return null;
    }
}
