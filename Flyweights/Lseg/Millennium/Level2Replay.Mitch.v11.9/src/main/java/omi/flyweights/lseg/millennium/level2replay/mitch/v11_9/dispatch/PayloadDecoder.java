package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.dispatch;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.AddAttributedOrderMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.AddOrderMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.AuctionInfoMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.AuctionTradeMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.LoginRequestMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.LoginResponseMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.OrderBookClearMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.OrderDeletedMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.OrderExecutedMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.OrderExecutedWithPriceSizeMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.OrderModifiedMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.ReplayRequestMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.ReplayResponseMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.StatisticsMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.SymbolDirectoryMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.SymbolStatusMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.SystemEventMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.TimeMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.TopOfBookMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application.TradeMessage;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;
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

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final ReplayResponseMessage replayResponseMessage = new ReplayResponseMessage();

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

    private final AuctionInfoMessage auctionInfoMessage = new AuctionInfoMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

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
     * @throws omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 3L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (messageType == 4L) {
            replayResponseMessage.wrap(buffer, offset, end);
            return replayResponseMessage;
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
        if (messageType == 73L) {
            auctionInfoMessage.wrap(buffer, offset, end);
            return auctionInfoMessage;
        }
        if (messageType == 119L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (messageType == 113L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        return null;
    }
}
