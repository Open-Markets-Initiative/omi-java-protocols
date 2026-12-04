package omi.flyweights.gpw.wse.orderbook.xdp.v6_8.dispatch;

import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.messages.application.OrderBookRetransmissionDelimiterMessage;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.messages.application.OrderUpdateMarketSheetMessage;
import omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OrderUpdateMarketSheetMessage orderUpdateMarketSheetMessage = new OrderUpdateMarketSheetMessage();

    private final OrderBookRetransmissionDelimiterMessage orderBookRetransmissionDelimiterMessage = new OrderBookRetransmissionDelimiterMessage();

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
     * @throws omi.flyweights.gpw.wse.orderbook.xdp.v6_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 230L) {
            orderUpdateMarketSheetMessage.wrap(buffer, offset, end);
            return orderUpdateMarketSheetMessage;
        }
        if (messageType == 231L) {
            orderBookRetransmissionDelimiterMessage.wrap(buffer, offset, end);
            return orderBookRetransmissionDelimiterMessage;
        }
        return null;
    }
}
