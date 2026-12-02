package omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.AddOrderWithMpidMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.TimestampMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimestampMessage timestampMessage = new TimestampMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderWithMpidMessage addOrderWithMpidMessage = new AddOrderWithMpidMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    private final RetailPriceImprovementIndicatorMessage retailPriceImprovementIndicatorMessage = new RetailPriceImprovementIndicatorMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timestampMessage.wrap(buffer, offset, end);
                return timestampMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'L':
                marketParticipantPositionMessage.wrap(buffer, offset, end);
                return marketParticipantPositionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'F':
                addOrderWithMpidMessage.wrap(buffer, offset, end);
                return addOrderWithMpidMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'Q':
                crossTradeMessage.wrap(buffer, offset, end);
                return crossTradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'I':
                netOrderImbalanceIndicatorMessage.wrap(buffer, offset, end);
                return netOrderImbalanceIndicatorMessage;
            case 'N':
                retailPriceImprovementIndicatorMessage.wrap(buffer, offset, end);
                return retailPriceImprovementIndicatorMessage;
            default:
                return null;
        }
    }
}
