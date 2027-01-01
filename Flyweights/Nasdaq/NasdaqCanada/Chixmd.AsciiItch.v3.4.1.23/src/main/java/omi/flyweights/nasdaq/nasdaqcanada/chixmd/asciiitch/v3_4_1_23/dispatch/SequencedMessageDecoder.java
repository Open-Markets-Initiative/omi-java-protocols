package omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.dispatch;

import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.LongFormAddOrderMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.LongFormOrderCancelMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.LongFormOrderExecutionMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.LongFormTradeMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.OrderExecutionMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.StockStatusMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final LongFormAddOrderMessage longFormAddOrderMessage = new LongFormAddOrderMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final LongFormOrderExecutionMessage longFormOrderExecutionMessage = new LongFormOrderExecutionMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final LongFormOrderCancelMessage longFormOrderCancelMessage = new LongFormOrderCancelMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final LongFormTradeMessage longFormTradeMessage = new LongFormTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockStatusMessage stockStatusMessage = new StockStatusMessage();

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
     * @throws omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'a':
                longFormAddOrderMessage.wrap(buffer, offset, end);
                return longFormAddOrderMessage;
            case 'E':
                orderExecutionMessage.wrap(buffer, offset, end);
                return orderExecutionMessage;
            case 'e':
                longFormOrderExecutionMessage.wrap(buffer, offset, end);
                return longFormOrderExecutionMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'x':
                longFormOrderCancelMessage.wrap(buffer, offset, end);
                return longFormOrderCancelMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'p':
                longFormTradeMessage.wrap(buffer, offset, end);
                return longFormTradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'H':
                stockStatusMessage.wrap(buffer, offset, end);
                return stockStatusMessage;
            default:
                return null;
        }
    }
}
