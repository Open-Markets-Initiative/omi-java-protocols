package omi.flyweights.siac.opra.input.obi.v5_1_a.dispatch;

import omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application.UnderlyingValueBidAndOfferMessage;
import omi.flyweights.siac.opra.input.obi.v5_1_a.messages.application.UnderlyingValueLastSaleMessage;
import omi.flyweights.siac.opra.input.obi.v5_1_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Underlying Value Message Message Payload selects by Underlying Value Message Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnderlyingValueMessageMessagePayloadDecoder {

    private final UnderlyingValueLastSaleMessage underlyingValueLastSaleMessage = new UnderlyingValueLastSaleMessage();

    private final UnderlyingValueBidAndOfferMessage underlyingValueBidAndOfferMessage = new UnderlyingValueBidAndOfferMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnderlyingValueMessageMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param underlyingValueMessageMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.input.obi.v5_1_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char underlyingValueMessageMessageType, DirectBuffer buffer, int offset, int end) {
        switch (underlyingValueMessageMessageType) {
            case ' ':
                underlyingValueLastSaleMessage.wrap(buffer, offset, end);
                return underlyingValueLastSaleMessage;
            case 'I':
                underlyingValueBidAndOfferMessage.wrap(buffer, offset, end);
                return underlyingValueBidAndOfferMessage;
            default:
                return null;
        }
    }
}
