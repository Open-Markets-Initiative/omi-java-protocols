package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.dispatch;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.AddAttributedOrderMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.AddOrderMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.AonInfoMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.AuctionInfoMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.AuctionTradeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.ConsolidatedStatisticsMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.DeletePricePointMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.ExtendedStatisticsMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.IndexMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.LoginRequestMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.LoginResponseMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.NewsMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OffBookTradeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OrderBookClearMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OrderDeletedMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OrderExecutedMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OrderExecutedWithPriceSizeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.OrderModifiedMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.RecoveryTradeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SnapshotCompleteMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SnapshotRequestMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SnapshotResponseMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.StatisticsMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SymbolDirectoryMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SymbolStatusMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.SystemEventMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.TimeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.TopOfBookMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.TradeBreakMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.TradeCorrectionMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.TradeMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application.UpdatePricePointMessage;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final SnapshotRequestMessage snapshotRequestMessage = new SnapshotRequestMessage();

    private final SnapshotResponseMessage snapshotResponseMessage = new SnapshotResponseMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final SymbolDirectoryMessage symbolDirectoryMessage = new SymbolDirectoryMessage();

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddAttributedOrderMessage addAttributedOrderMessage = new AddAttributedOrderMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final OrderModifiedMessage orderModifiedMessage = new OrderModifiedMessage();

    private final OrderBookClearMessage orderBookClearMessage = new OrderBookClearMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceSizeMessage orderExecutedWithPriceSizeMessage = new OrderExecutedWithPriceSizeMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final AuctionTradeMessage auctionTradeMessage = new AuctionTradeMessage();

    private final OffBookTradeMessage offBookTradeMessage = new OffBookTradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final RecoveryTradeMessage recoveryTradeMessage = new RecoveryTradeMessage();

    private final AuctionInfoMessage auctionInfoMessage = new AuctionInfoMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final ExtendedStatisticsMessage extendedStatisticsMessage = new ExtendedStatisticsMessage();

    private final ConsolidatedStatisticsMessage consolidatedStatisticsMessage = new ConsolidatedStatisticsMessage();

    private final IndexMessage indexMessage = new IndexMessage();

    private final AonInfoMessage aonInfoMessage = new AonInfoMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final UpdatePricePointMessage updatePricePointMessage = new UpdatePricePointMessage();

    private final DeletePricePointMessage deletePricePointMessage = new DeletePricePointMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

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
     * @throws omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 129L) {
            snapshotRequestMessage.wrap(buffer, offset, end);
            return snapshotRequestMessage;
        }
        if (messageType == 130L) {
            snapshotResponseMessage.wrap(buffer, offset, end);
            return snapshotResponseMessage;
        }
        if (messageType == 131L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
        }
        if (messageType == 84L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 83L) {
            systemEventMessage.wrap(buffer, offset, end);
            return systemEventMessage;
        }
        if (messageType == 82L) {
            symbolDirectoryMessage.wrap(buffer, offset, end);
            return symbolDirectoryMessage;
        }
        if (messageType == 72L) {
            symbolStatusMessage.wrap(buffer, offset, end);
            return symbolStatusMessage;
        }
        if (messageType == 65L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 70L) {
            addAttributedOrderMessage.wrap(buffer, offset, end);
            return addAttributedOrderMessage;
        }
        if (messageType == 68L) {
            orderDeletedMessage.wrap(buffer, offset, end);
            return orderDeletedMessage;
        }
        if (messageType == 85L) {
            orderModifiedMessage.wrap(buffer, offset, end);
            return orderModifiedMessage;
        }
        if (messageType == 121L) {
            orderBookClearMessage.wrap(buffer, offset, end);
            return orderBookClearMessage;
        }
        if (messageType == 69L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 67L) {
            orderExecutedWithPriceSizeMessage.wrap(buffer, offset, end);
            return orderExecutedWithPriceSizeMessage;
        }
        if (messageType == 80L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 81L) {
            auctionTradeMessage.wrap(buffer, offset, end);
            return auctionTradeMessage;
        }
        if (messageType == 120L) {
            offBookTradeMessage.wrap(buffer, offset, end);
            return offBookTradeMessage;
        }
        if (messageType == 66L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 96L) {
            tradeCorrectionMessage.wrap(buffer, offset, end);
            return tradeCorrectionMessage;
        }
        if (messageType == 118L) {
            recoveryTradeMessage.wrap(buffer, offset, end);
            return recoveryTradeMessage;
        }
        if (messageType == 73L) {
            auctionInfoMessage.wrap(buffer, offset, end);
            return auctionInfoMessage;
        }
        if (messageType == 119L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 128L) {
            extendedStatisticsMessage.wrap(buffer, offset, end);
            return extendedStatisticsMessage;
        }
        if (messageType == 100L) {
            consolidatedStatisticsMessage.wrap(buffer, offset, end);
            return consolidatedStatisticsMessage;
        }
        if (messageType == 98L) {
            indexMessage.wrap(buffer, offset, end);
            return indexMessage;
        }
        if (messageType == 101L) {
            aonInfoMessage.wrap(buffer, offset, end);
            return aonInfoMessage;
        }
        if (messageType == 117L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (messageType == 115L) {
            updatePricePointMessage.wrap(buffer, offset, end);
            return updatePricePointMessage;
        }
        if (messageType == 114L) {
            deletePricePointMessage.wrap(buffer, offset, end);
            return deletePricePointMessage;
        }
        if (messageType == 113L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        return null;
    }
}
