package omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.dispatch;

import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.messages.application.BestPricesMessage;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.messages.application.OrderExecutionMessage;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.messages.application.OrderUpdateMessage;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.messages.application.TradeMessage;
import omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final BestPricesMessage bestPricesMessage = new BestPricesMessage();

    private final OrderUpdateMessage orderUpdateMessage = new OrderUpdateMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.moex.asts.orderlistincremental.simba.v1_13.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 3L) {
            bestPricesMessage.wrap(buffer, offset, end);
            return bestPricesMessage;
        }
        if (templateId == 5L) {
            orderUpdateMessage.wrap(buffer, offset, end);
            return orderUpdateMessage;
        }
        if (templateId == 6L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (templateId == 16L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        return null;
    }
}
