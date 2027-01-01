package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application.TradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Message;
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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.DecodeException when the bytes are too few for the message selected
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
            default:
                return null;
        }
    }
}
