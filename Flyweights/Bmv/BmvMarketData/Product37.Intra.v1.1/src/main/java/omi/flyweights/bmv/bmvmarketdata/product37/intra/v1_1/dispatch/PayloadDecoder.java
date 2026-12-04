package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderAditionMessage;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderChangeMessage;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OrderAditionMessage orderAditionMessage = new OrderAditionMessage();

    private final ExecutionOfOrdersMessage executionOfOrdersMessage = new ExecutionOfOrdersMessage();

    private final OrderCancellationMessage orderCancellationMessage = new OrderCancellationMessage();

    private final OrderChangeMessage orderChangeMessage = new OrderChangeMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 16707L) {
            orderAditionMessage.wrap(buffer, offset, end);
            return orderAditionMessage;
        }
        if (messageType == 17219L) {
            executionOfOrdersMessage.wrap(buffer, offset, end);
            return executionOfOrdersMessage;
        }
        if (messageType == 17475L) {
            orderCancellationMessage.wrap(buffer, offset, end);
            return orderCancellationMessage;
        }
        if (messageType == 17987L) {
            orderChangeMessage.wrap(buffer, offset, end);
            return orderChangeMessage;
        }
        return null;
    }
}
