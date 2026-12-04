package omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.dispatch;

import java.util.Optional;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.AddOrderMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.AddOrderMpidAttributionMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.EndOfSnapshotMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.OrderBookDirectoryMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.OrderBookTradingActionMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application.SystemEventMessage;
import omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'S') {
            message = new SystemEventMessage();
        } else if (sequencedMessageType == 'H') {
            message = new OrderBookTradingActionMessage();
        } else if (sequencedMessageType == 'R') {
            message = new OrderBookDirectoryMessage();
        } else if (sequencedMessageType == 'A') {
            message = new AddOrderMessage();
        } else if (sequencedMessageType == 'F') {
            message = new AddOrderMpidAttributionMessage();
        } else if (sequencedMessageType == 'G') {
            message = new EndOfSnapshotMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
