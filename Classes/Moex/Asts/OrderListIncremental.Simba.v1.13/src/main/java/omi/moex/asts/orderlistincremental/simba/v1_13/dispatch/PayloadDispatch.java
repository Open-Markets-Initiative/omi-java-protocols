package omi.moex.asts.orderlistincremental.simba.v1_13.dispatch;

import java.util.Optional;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.BestPricesMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.EmptyBookMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.HeartbeatMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.OrderExecutionMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.OrderUpdateMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.messages.application.TradeMessage;
import omi.moex.asts.orderlistincremental.simba.v1_13.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 1L) {
            message = new HeartbeatMessage();
        } else if (templateId == 3L) {
            message = new BestPricesMessage();
        } else if (templateId == 4L) {
            message = new EmptyBookMessage();
        } else if (templateId == 5L) {
            message = new OrderUpdateMessage();
        } else if (templateId == 6L) {
            message = new OrderExecutionMessage();
        } else if (templateId == 16L) {
            message = new TradeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
