package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.dispatch;

import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.AcceptedMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.CancelledMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.ExecutedOrderMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.RejectedOrderMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.ReplacedMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application.SystemEventMessage;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AcceptedMessage acceptedMessage = new AcceptedMessage();

    private final ReplacedMessage replacedMessage = new ReplacedMessage();

    private final CancelledMessage cancelledMessage = new CancelledMessage();

    private final ExecutedOrderMessage executedOrderMessage = new ExecutedOrderMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                acceptedMessage.wrap(buffer, offset, end);
                return acceptedMessage;
            case 'U':
                replacedMessage.wrap(buffer, offset, end);
                return replacedMessage;
            case 'C':
                cancelledMessage.wrap(buffer, offset, end);
                return cancelledMessage;
            case 'E':
                executedOrderMessage.wrap(buffer, offset, end);
                return executedOrderMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            default:
                return null;
        }
    }
}
