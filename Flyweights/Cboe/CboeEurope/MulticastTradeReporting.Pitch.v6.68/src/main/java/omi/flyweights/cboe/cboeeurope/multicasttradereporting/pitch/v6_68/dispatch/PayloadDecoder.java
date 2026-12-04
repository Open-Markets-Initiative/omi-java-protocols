package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.dispatch;

import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.AddOrderExpandedMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.EndOfSession;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.IndexQuoteEdspMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.IndexQuoteMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.ModifyOrderLongMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.ModifyOrderShortMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.OrderExecutedAtPriceSizeMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.ReduceSizeLongMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.ReduceSizeShortMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.StatisticsMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TimeMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradeExtendedMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradeLongMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradeShortMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradeUnknownSymbolMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TransactionBeginMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.TransactionEndMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeMessage timeMessage = new TimeMessage();

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final AddOrderExpandedMessage addOrderExpandedMessage = new AddOrderExpandedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedAtPriceSizeMessage orderExecutedAtPriceSizeMessage = new OrderExecutedAtPriceSizeMessage();

    private final ReduceSizeLongMessage reduceSizeLongMessage = new ReduceSizeLongMessage();

    private final ReduceSizeShortMessage reduceSizeShortMessage = new ReduceSizeShortMessage();

    private final ModifyOrderLongMessage modifyOrderLongMessage = new ModifyOrderLongMessage();

    private final ModifyOrderShortMessage modifyOrderShortMessage = new ModifyOrderShortMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final TradeExtendedMessage tradeExtendedMessage = new TradeExtendedMessage();

    private final TradeUnknownSymbolMessage tradeUnknownSymbolMessage = new TradeUnknownSymbolMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final EndOfSession endOfSession = new EndOfSession();

    private final TransactionBeginMessage transactionBeginMessage = new TransactionBeginMessage();

    private final TransactionEndMessage transactionEndMessage = new TransactionEndMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final IndexQuoteMessage indexQuoteMessage = new IndexQuoteMessage();

    private final IndexQuoteEdspMessage indexQuoteEdspMessage = new IndexQuoteEdspMessage();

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
     * @throws omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 64L) {
            addOrderLongMessage.wrap(buffer, offset, end);
            return addOrderLongMessage;
        }
        if (messageType == 34L) {
            addOrderShortMessage.wrap(buffer, offset, end);
            return addOrderShortMessage;
        }
        if (messageType == 47L) {
            addOrderExpandedMessage.wrap(buffer, offset, end);
            return addOrderExpandedMessage;
        }
        if (messageType == 35L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 36L) {
            orderExecutedAtPriceSizeMessage.wrap(buffer, offset, end);
            return orderExecutedAtPriceSizeMessage;
        }
        if (messageType == 37L) {
            reduceSizeLongMessage.wrap(buffer, offset, end);
            return reduceSizeLongMessage;
        }
        if (messageType == 38L) {
            reduceSizeShortMessage.wrap(buffer, offset, end);
            return reduceSizeShortMessage;
        }
        if (messageType == 39L) {
            modifyOrderLongMessage.wrap(buffer, offset, end);
            return modifyOrderLongMessage;
        }
        if (messageType == 40L) {
            modifyOrderShortMessage.wrap(buffer, offset, end);
            return modifyOrderShortMessage;
        }
        if (messageType == 41L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 65L) {
            tradeLongMessage.wrap(buffer, offset, end);
            return tradeLongMessage;
        }
        if (messageType == 43L) {
            tradeShortMessage.wrap(buffer, offset, end);
            return tradeShortMessage;
        }
        if (messageType == 50L) {
            tradeExtendedMessage.wrap(buffer, offset, end);
            return tradeExtendedMessage;
        }
        if (messageType == 53L) {
            tradeUnknownSymbolMessage.wrap(buffer, offset, end);
            return tradeUnknownSymbolMessage;
        }
        if (messageType == 44L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 45L) {
            endOfSession.wrap(buffer, offset, end);
            return endOfSession;
        }
        if (messageType == 188L) {
            transactionBeginMessage.wrap(buffer, offset, end);
            return transactionBeginMessage;
        }
        if (messageType == 189L) {
            transactionEndMessage.wrap(buffer, offset, end);
            return transactionEndMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 52L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 172L) {
            auctionUpdateMessage.wrap(buffer, offset, end);
            return auctionUpdateMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 216L) {
            indexQuoteMessage.wrap(buffer, offset, end);
            return indexQuoteMessage;
        }
        if (messageType == 217L) {
            indexQuoteEdspMessage.wrap(buffer, offset, end);
            return indexQuoteEdspMessage;
        }
        return null;
    }
}
