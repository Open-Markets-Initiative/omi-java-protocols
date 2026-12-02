package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.dispatch;

import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.AddAttributedOrderMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.AddOrderMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.LoginRequestMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.LoginResponseMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.SnapshotCompleteMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.SnapshotRequestMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.SnapshotResponseMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.SymbolStatusMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application.TimeMessage;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final SnapshotRequestMessage snapshotRequestMessage = new SnapshotRequestMessage();

    private final SnapshotResponseMessage snapshotResponseMessage = new SnapshotResponseMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddAttributedOrderMessage addAttributedOrderMessage = new AddAttributedOrderMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 129L) {
            snapshotRequestMessage.wrap(buffer, offset, end);
            return snapshotRequestMessage;
        }
        if (messageType == 130L) {
            snapshotResponseMessage.wrap(buffer, offset, end);
            return snapshotResponseMessage;
        }
        if (messageType == 131L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
        }
        if (messageType == 84L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 72L) {
            symbolStatusMessage.wrap(buffer, offset, end);
            return symbolStatusMessage;
        }
        if (messageType == 65L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 70L) {
            addAttributedOrderMessage.wrap(buffer, offset, end);
            return addAttributedOrderMessage;
        }
        return null;
    }
}
