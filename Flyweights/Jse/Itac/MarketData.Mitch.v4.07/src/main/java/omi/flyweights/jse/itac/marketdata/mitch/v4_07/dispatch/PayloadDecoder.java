package omi.flyweights.jse.itac.marketdata.mitch.v4_07.dispatch;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.AddAttributedOrderMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.AddOrderMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.AuctionInfoMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.AuctionTradeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.ExtendedStatisticsMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.IndicativeQuoteInfoMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.NewsMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OffBookTradeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OrderBookClearMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OrderDeletedMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OrderExecutedMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OrderExecutedWithPriceSizeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.OrderModifiedMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.RecoveryTradeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.StatisticsMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.SymbolStatusMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.SystemEventMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.TimeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.TopOfBookMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application.TradeMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.LoginRequestMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.LoginResponseMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.ReplayRequestMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.ReplayResponseMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.SnapshotCompleteMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.SnapshotRequestMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session.SnapshotResponseMessage;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final SnapshotRequestMessage snapshotRequestMessage = new SnapshotRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final ReplayResponseMessage replayResponseMessage = new ReplayResponseMessage();

    private final SnapshotResponseMessage snapshotResponseMessage = new SnapshotResponseMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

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

    private final RecoveryTradeMessage recoveryTradeMessage = new RecoveryTradeMessage();

    private final AuctionInfoMessage auctionInfoMessage = new AuctionInfoMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final ExtendedStatisticsMessage extendedStatisticsMessage = new ExtendedStatisticsMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final IndicativeQuoteInfoMessage indicativeQuoteInfoMessage = new IndicativeQuoteInfoMessage();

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
     * @throws omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 3L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (messageType == 129L) {
            snapshotRequestMessage.wrap(buffer, offset, end);
            return snapshotRequestMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 4L) {
            replayResponseMessage.wrap(buffer, offset, end);
            return replayResponseMessage;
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
        if (messageType == 117L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        if (messageType == 113L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 105L) {
            indicativeQuoteInfoMessage.wrap(buffer, offset, end);
            return indicativeQuoteInfoMessage;
        }
        return null;
    }
}
