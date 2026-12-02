package omi.flyweights.txse.txseequities.seed.rake.v1_0.dispatch;

import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.CancelRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.MassCancelResultMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.messages.application.OrderCanceledMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final OrderCanceledMessage orderCanceledMessage = new OrderCanceledMessage();

    private final CancelRejectedMessage cancelRejectedMessage = new CancelRejectedMessage();

    private final MassCancelResultMessage massCancelResultMessage = new MassCancelResultMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.txse.txseequities.seed.rake.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 88L) {
            orderCanceledMessage.wrap(buffer, offset, end);
            return orderCanceledMessage;
        }
        if (messageType == 87L) {
            cancelRejectedMessage.wrap(buffer, offset, end);
            return cancelRejectedMessage;
        }
        if (messageType == 81L) {
            massCancelResultMessage.wrap(buffer, offset, end);
            return massCancelResultMessage;
        }
        return null;
    }
}
