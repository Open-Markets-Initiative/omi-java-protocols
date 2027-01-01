package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.dispatch;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.AddOrderMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.CrossTradeMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.ExtendedStockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderCancelMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderDeleteMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderExecutedMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderReplaceMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.StockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.StockTradingActionMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.SystemEventMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeAmendMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeBustMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeMessage;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final ExtendedStockDirectoryMessage extendedStockDirectoryMessage = new ExtendedStockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final TradeAmendMessage tradeAmendMessage = new TradeAmendMessage();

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
     * @throws omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'r':
                extendedStockDirectoryMessage.wrap(buffer, offset, end);
                return extendedStockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'Q':
                crossTradeMessage.wrap(buffer, offset, end);
                return crossTradeMessage;
            case 'B':
                tradeBustMessage.wrap(buffer, offset, end);
                return tradeBustMessage;
            case 'M':
                tradeAmendMessage.wrap(buffer, offset, end);
                return tradeAmendMessage;
            default:
                return null;
        }
    }
}
