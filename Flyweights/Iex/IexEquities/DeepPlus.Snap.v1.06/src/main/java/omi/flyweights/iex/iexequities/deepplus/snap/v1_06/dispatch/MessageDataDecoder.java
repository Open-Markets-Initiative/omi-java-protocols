package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.dispatch;

import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.ErrorResponseMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SnapshotEndMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SnapshotRequestMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.messages.application.SnapshotStartMessage;
import omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDataDecoder {

    private final SnapshotRequestMessage snapshotRequestMessage = new SnapshotRequestMessage();

    private final ErrorResponseMessage errorResponseMessage = new ErrorResponseMessage();

    private final SnapshotStartMessage snapshotStartMessage = new SnapshotStartMessage();

    private final SnapshotEndMessage snapshotEndMessage = new SnapshotEndMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.iex.iexequities.deepplus.snap.v1_06.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'r':
                snapshotRequestMessage.wrap(buffer, offset, end);
                return snapshotRequestMessage;
            case 'e':
                errorResponseMessage.wrap(buffer, offset, end);
                return errorResponseMessage;
            case 's':
                snapshotStartMessage.wrap(buffer, offset, end);
                return snapshotStartMessage;
            case 'x':
                snapshotEndMessage.wrap(buffer, offset, end);
                return snapshotEndMessage;
            default:
                return null;
        }
    }
}
