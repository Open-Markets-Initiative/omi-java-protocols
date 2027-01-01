package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.StockHaltStatusMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final StockHaltStatusMessage stockHaltStatusMessage = new StockHaltStatusMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'H':
                stockHaltStatusMessage.wrap(buffer, offset, end);
                return stockHaltStatusMessage;
            default:
                return null;
        }
    }
}
