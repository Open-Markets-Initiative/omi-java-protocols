package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.dispatch;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.AddOrderMpidAttributionMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.ExecutionSummaryMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.MoiiMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.NoiiMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderBookFlushMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderBookTradingActionMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookTradingActionMessage orderBookTradingActionMessage = new OrderBookTradingActionMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderMpidAttributionMessage addOrderMpidAttributionMessage = new AddOrderMpidAttributionMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderBookFlushMessage orderBookFlushMessage = new OrderBookFlushMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final NoiiMessage noiiMessage = new NoiiMessage();

    private final MoiiMessage moiiMessage = new MoiiMessage();

    private final ExecutionSummaryMessage executionSummaryMessage = new ExecutionSummaryMessage();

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
     * @throws omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'H':
                orderBookTradingActionMessage.wrap(buffer, offset, end);
                return orderBookTradingActionMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'F':
                addOrderMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderMpidAttributionMessage;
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
            case 'Y':
                orderBookFlushMessage.wrap(buffer, offset, end);
                return orderBookFlushMessage;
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
                noiiMessage.wrap(buffer, offset, end);
                return noiiMessage;
            case 'J':
                moiiMessage.wrap(buffer, offset, end);
                return moiiMessage;
            case 'K':
                executionSummaryMessage.wrap(buffer, offset, end);
                return executionSummaryMessage;
            default:
                return null;
        }
    }
}
