package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayRequestMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotConsolidatedFeedRequestMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotIndicesRequestMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotRequestMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Client Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final ReplayRequestMessage replayRequestMessage = new ReplayRequestMessage();

    private final SnapshotRequestMessage snapshotRequestMessage = new SnapshotRequestMessage();

    private final SnapshotIndicesRequestMessage snapshotIndicesRequestMessage = new SnapshotIndicesRequestMessage();

    private final SnapshotConsolidatedFeedRequestMessage snapshotConsolidatedFeedRequestMessage = new SnapshotConsolidatedFeedRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param clientMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long clientMessageType, DirectBuffer buffer, int offset, int end) {
        if (clientMessageType == 33L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (clientMessageType == 35L) {
            replayRequestMessage.wrap(buffer, offset, end);
            return replayRequestMessage;
        }
        if (clientMessageType == 36L) {
            snapshotRequestMessage.wrap(buffer, offset, end);
            return snapshotRequestMessage;
        }
        if (clientMessageType == 45L) {
            snapshotIndicesRequestMessage.wrap(buffer, offset, end);
            return snapshotIndicesRequestMessage;
        }
        if (clientMessageType == 95L) {
            snapshotConsolidatedFeedRequestMessage.wrap(buffer, offset, end);
            return snapshotConsolidatedFeedRequestMessage;
        }
        return null;
    }
}
