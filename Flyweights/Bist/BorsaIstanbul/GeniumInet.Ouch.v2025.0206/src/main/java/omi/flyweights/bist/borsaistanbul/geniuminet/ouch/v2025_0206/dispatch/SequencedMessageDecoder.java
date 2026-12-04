package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.dispatch;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.MassQuoteAcknowledgement;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.MassQuoteRejection;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.OrderAccepted;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.OrderCanceled;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.OrderRejected;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application.OrderReplaced;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final OrderAccepted orderAccepted = new OrderAccepted();

    private final OrderRejected orderRejected = new OrderRejected();

    private final OrderReplaced orderReplaced = new OrderReplaced();

    private final OrderCanceled orderCanceled = new OrderCanceled();

    private final MassQuoteAcknowledgement massQuoteAcknowledgement = new MassQuoteAcknowledgement();

    private final MassQuoteRejection massQuoteRejection = new MassQuoteRejection();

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
     * @throws omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'A':
                orderAccepted.wrap(buffer, offset, end);
                return orderAccepted;
            case 'J':
                orderRejected.wrap(buffer, offset, end);
                return orderRejected;
            case 'U':
                orderReplaced.wrap(buffer, offset, end);
                return orderReplaced;
            case 'C':
                orderCanceled.wrap(buffer, offset, end);
                return orderCanceled;
            case 'K':
                massQuoteAcknowledgement.wrap(buffer, offset, end);
                return massQuoteAcknowledgement;
            case 'R':
                massQuoteRejection.wrap(buffer, offset, end);
                return massQuoteRejection;
            default:
                return null;
        }
    }
}
