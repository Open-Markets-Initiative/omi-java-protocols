package omi.bmv.bmvmarketdata.product34.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.BenchmarkTradeMessage;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.BigPictureMessage;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.HourTrackerMessage;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.messages.application.MessageRatioMessage;
import omi.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;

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
        if (messageType == 39L) {
            message = new BigPictureMessage();
        } else if (messageType == 58L) {
            message = new BenchmarkTradeMessage();
        } else if (messageType == 47L) {
            message = new HourTrackerMessage();
        } else if (messageType == 125L) {
            message = new MessageRatioMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
