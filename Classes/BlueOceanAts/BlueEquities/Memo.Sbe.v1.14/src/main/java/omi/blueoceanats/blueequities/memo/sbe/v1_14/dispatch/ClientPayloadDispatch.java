package omi.blueoceanats.blueequities.memo.sbe.v1_14.dispatch;

import java.util.Optional;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.MassCancelRequestMessage;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.NewOrderSingleMessage;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.OrderCancelReplaceRequestMessage;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.messages.application.OrderCancelRequestMessage;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Template Id.
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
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
            message = new NewOrderSingleMessage();
        } else if (templateId == 2L) {
            message = new OrderCancelReplaceRequestMessage();
        } else if (templateId == 3L) {
            message = new OrderCancelRequestMessage();
        } else if (templateId == 4L) {
            message = new MassCancelRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
