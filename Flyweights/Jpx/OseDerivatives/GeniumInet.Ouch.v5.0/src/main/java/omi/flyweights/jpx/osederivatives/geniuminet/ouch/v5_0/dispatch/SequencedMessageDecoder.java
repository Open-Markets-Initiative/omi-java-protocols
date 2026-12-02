package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.dispatch;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.MassCancelAccepted;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.OrderAccepted;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.OrderCanceled;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.OrderExecuted;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.OrderRejected;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.OrderReplaced;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final OrderAccepted orderAccepted = new OrderAccepted();

    private final MassCancelAccepted massCancelAccepted = new MassCancelAccepted();

    private final OrderRejected orderRejected = new OrderRejected();

    private final OrderReplaced orderReplaced = new OrderReplaced();

    private final OrderCanceled orderCanceled = new OrderCanceled();

    private final OrderExecuted orderExecuted = new OrderExecuted();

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
     * @throws omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'A':
                orderAccepted.wrap(buffer, offset, end);
                return orderAccepted;
            case 'M':
                massCancelAccepted.wrap(buffer, offset, end);
                return massCancelAccepted;
            case 'J':
                orderRejected.wrap(buffer, offset, end);
                return orderRejected;
            case 'U':
                orderReplaced.wrap(buffer, offset, end);
                return orderReplaced;
            case 'C':
                orderCanceled.wrap(buffer, offset, end);
                return orderCanceled;
            case 'E':
                orderExecuted.wrap(buffer, offset, end);
                return orderExecuted;
            default:
                return null;
        }
    }
}
