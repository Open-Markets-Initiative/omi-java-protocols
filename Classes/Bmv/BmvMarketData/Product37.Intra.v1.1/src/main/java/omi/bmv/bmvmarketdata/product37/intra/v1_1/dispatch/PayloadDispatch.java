package omi.bmv.bmvmarketdata.product37.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderAditionMessage;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.messages.application.OrderChangeMessage;
import omi.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 16707L) {
            message = new OrderAditionMessage();
        } else if (messageType == 17219L) {
            message = new ExecutionOfOrdersMessage();
        } else if (messageType == 17475L) {
            message = new OrderCancellationMessage();
        } else if (messageType == 17987L) {
            message = new OrderChangeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
