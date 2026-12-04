package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotConsolidatedFeedRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotIndicesRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotRequestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Selects the message a Client Payload branch holds by its Client Message Type.
 */
public final class ClientPayloadDispatch {

    private ClientPayloadDispatch() {
    }

    /**
     * Decodes the message a Client Message Type selects.
     *
     * @param clientMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long clientMessageType, byte[] data, int offset, int end) {
        Message message;
        if (clientMessageType == 33L) {
            message = new LoginMessage();
        } else if (clientMessageType == 35L) {
            message = new ReplayRequestMessage();
        } else if (clientMessageType == 36L) {
            message = new SnapshotRequestMessage();
        } else if (clientMessageType == 45L) {
            message = new SnapshotIndicesRequestMessage();
        } else if (clientMessageType == 95L) {
            message = new SnapshotConsolidatedFeedRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
