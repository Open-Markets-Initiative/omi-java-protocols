package omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.dispatch;

import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.AccruedInterestTableEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.AuctionSummary;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.AuctionUpdate;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.CalendarException;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.CollarGroup;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.CollarTableEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.ExternalUnderlying;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.IndexPortfolioEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.IndexSummary;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.IndexationTableEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.Instrument;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.InstrumentStatusChange;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.InstrumentSummary;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.MarketStructure;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.News;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderAdd;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderBookEvent;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderCancel;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderCollars;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderExecute;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.OrderModify;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.PositionReport;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.PriceUpdate;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.ProductSummary;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.RealTimeIndex;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TestEvent;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TickTableEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TopPriceLevelUpdate;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.Trade;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TradeCollars;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TradingPhaseScheduleEntry;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.messages.application.TradingSessionStatus;
import omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final CalendarException calendarException = new CalendarException();

    private final TickTableEntry tickTableEntry = new TickTableEntry();

    private final CollarTableEntry collarTableEntry = new CollarTableEntry();

    private final TradingPhaseScheduleEntry tradingPhaseScheduleEntry = new TradingPhaseScheduleEntry();

    private final MarketStructure marketStructure = new MarketStructure();

    private final CollarGroup collarGroup = new CollarGroup();

    private final ExternalUnderlying externalUnderlying = new ExternalUnderlying();

    private final Instrument instrument = new Instrument();

    private final AccruedInterestTableEntry accruedInterestTableEntry = new AccruedInterestTableEntry();

    private final IndexationTableEntry indexationTableEntry = new IndexationTableEntry();

    private final IndexPortfolioEntry indexPortfolioEntry = new IndexPortfolioEntry();

    private final AuctionSummary auctionSummary = new AuctionSummary();

    private final AuctionUpdate auctionUpdate = new AuctionUpdate();

    private final TopPriceLevelUpdate topPriceLevelUpdate = new TopPriceLevelUpdate();

    private final Trade trade = new Trade();

    private final PositionReport positionReport = new PositionReport();

    private final InstrumentStatusChange instrumentStatusChange = new InstrumentStatusChange();

    private final OrderCollars orderCollars = new OrderCollars();

    private final TradeCollars tradeCollars = new TradeCollars();

    private final InstrumentSummary instrumentSummary = new InstrumentSummary();

    private final ProductSummary productSummary = new ProductSummary();

    private final PriceUpdate priceUpdate = new PriceUpdate();

    private final News news = new News();

    private final RealTimeIndex realTimeIndex = new RealTimeIndex();

    private final IndexSummary indexSummary = new IndexSummary();

    private final TradingSessionStatus tradingSessionStatus = new TradingSessionStatus();

    private final TestEvent testEvent = new TestEvent();

    private final OrderAdd orderAdd = new OrderAdd();

    private final OrderModify orderModify = new OrderModify();

    private final OrderCancel orderCancel = new OrderCancel();

    private final OrderExecute orderExecute = new OrderExecute();

    private final OrderBookEvent orderBookEvent = new OrderBookEvent();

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
     * @throws omi.flyweights.gpw.wse.streamfulldepth.wats.v1_7_6_20.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 35L) {
            calendarException.wrap(buffer, offset, end);
            return calendarException;
        }
        if (messageType == 32L) {
            tickTableEntry.wrap(buffer, offset, end);
            return tickTableEntry;
        }
        if (messageType == 108L) {
            collarTableEntry.wrap(buffer, offset, end);
            return collarTableEntry;
        }
        if (messageType == 27L) {
            tradingPhaseScheduleEntry.wrap(buffer, offset, end);
            return tradingPhaseScheduleEntry;
        }
        if (messageType == 275L) {
            marketStructure.wrap(buffer, offset, end);
            return marketStructure;
        }
        if (messageType == 299L) {
            collarGroup.wrap(buffer, offset, end);
            return collarGroup;
        }
        if (messageType == 806L) {
            externalUnderlying.wrap(buffer, offset, end);
            return externalUnderlying;
        }
        if (messageType == 279L) {
            instrument.wrap(buffer, offset, end);
            return instrument;
        }
        if (messageType == 36L) {
            accruedInterestTableEntry.wrap(buffer, offset, end);
            return accruedInterestTableEntry;
        }
        if (messageType == 37L) {
            indexationTableEntry.wrap(buffer, offset, end);
            return indexationTableEntry;
        }
        if (messageType == 502L) {
            indexPortfolioEntry.wrap(buffer, offset, end);
            return indexPortfolioEntry;
        }
        if (messageType == 270L) {
            auctionSummary.wrap(buffer, offset, end);
            return auctionSummary;
        }
        if (messageType == 268L) {
            auctionUpdate.wrap(buffer, offset, end);
            return auctionUpdate;
        }
        if (messageType == 256L) {
            topPriceLevelUpdate.wrap(buffer, offset, end);
            return topPriceLevelUpdate;
        }
        if (messageType == 38L) {
            trade.wrap(buffer, offset, end);
            return trade;
        }
        if (messageType == 801L) {
            positionReport.wrap(buffer, offset, end);
            return positionReport;
        }
        if (messageType == 26L) {
            instrumentStatusChange.wrap(buffer, offset, end);
            return instrumentStatusChange;
        }
        if (messageType == 272L) {
            orderCollars.wrap(buffer, offset, end);
            return orderCollars;
        }
        if (messageType == 273L) {
            tradeCollars.wrap(buffer, offset, end);
            return tradeCollars;
        }
        if (messageType == 671L) {
            instrumentSummary.wrap(buffer, offset, end);
            return instrumentSummary;
        }
        if (messageType == 672L) {
            productSummary.wrap(buffer, offset, end);
            return productSummary;
        }
        if (messageType == 271L) {
            priceUpdate.wrap(buffer, offset, end);
            return priceUpdate;
        }
        if (messageType == 517L) {
            news.wrap(buffer, offset, end);
            return news;
        }
        if (messageType == 500L) {
            realTimeIndex.wrap(buffer, offset, end);
            return realTimeIndex;
        }
        if (messageType == 501L) {
            indexSummary.wrap(buffer, offset, end);
            return indexSummary;
        }
        if (messageType == 23L) {
            tradingSessionStatus.wrap(buffer, offset, end);
            return tradingSessionStatus;
        }
        if (messageType == 8192L) {
            testEvent.wrap(buffer, offset, end);
            return testEvent;
        }
        if (messageType == 9L) {
            orderAdd.wrap(buffer, offset, end);
            return orderAdd;
        }
        if (messageType == 10L) {
            orderModify.wrap(buffer, offset, end);
            return orderModify;
        }
        if (messageType == 11L) {
            orderCancel.wrap(buffer, offset, end);
            return orderCancel;
        }
        if (messageType == 12L) {
            orderExecute.wrap(buffer, offset, end);
            return orderExecute;
        }
        if (messageType == 410L) {
            orderBookEvent.wrap(buffer, offset, end);
            return orderBookEvent;
        }
        return null;
    }
}
