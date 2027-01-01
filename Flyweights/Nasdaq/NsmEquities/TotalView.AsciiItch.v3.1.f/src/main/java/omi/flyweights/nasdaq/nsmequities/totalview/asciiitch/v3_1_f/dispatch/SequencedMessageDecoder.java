package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.AddOrderWithMpidMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.MillisecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderDisplayMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final MillisecondsMessage millisecondsMessage = new MillisecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderWithMpidMessage addOrderWithMpidMessage = new AddOrderWithMpidMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDisplayMessage orderDisplayMessage = new OrderDisplayMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'M':
                millisecondsMessage.wrap(buffer, offset, end);
                return millisecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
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
            case 'V':
                orderDisplayMessage.wrap(buffer, offset, end);
                return orderDisplayMessage;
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
            default:
                return null;
        }
    }
}
