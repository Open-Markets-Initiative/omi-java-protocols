package omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.dispatch;

import omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.messages.application.BookEntryMessage;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.messages.application.BookStatusMessage;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.messages.application.MacBookEntryMessage;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.messages.application.SnapshotStartMessage;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SnapshotStartMessage snapshotStartMessage = new SnapshotStartMessage();

    private final BookStatusMessage bookStatusMessage = new BookStatusMessage();

    private final BookEntryMessage bookEntryMessage = new BookEntryMessage();

    private final MacBookEntryMessage macBookEntryMessage = new MacBookEntryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.aquis.aquisequities.snapshot.amd.v2_4_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 10L) {
            snapshotStartMessage.wrap(buffer, offset, end);
            return snapshotStartMessage;
        }
        if (msgType == 11L) {
            bookStatusMessage.wrap(buffer, offset, end);
            return bookStatusMessage;
        }
        if (msgType == 12L) {
            bookEntryMessage.wrap(buffer, offset, end);
            return bookEntryMessage;
        }
        if (msgType == 18L) {
            macBookEntryMessage.wrap(buffer, offset, end);
            return macBookEntryMessage;
        }
        return null;
    }
}
