package omi.flyweights.siac.cts.output.cta.v2_12_b.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_12_b.messages.application.BidAndOfferIndexMessage;
import omi.flyweights.siac.cts.output.cta.v2_12_b.messages.application.IndexMessage;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Indices Message Payload selects by Indices Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class IndicesMessagePayloadDecoder {

    private final IndexMessage indexMessage = new IndexMessage();

    private final BidAndOfferIndexMessage bidAndOfferIndexMessage = new BidAndOfferIndexMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public IndicesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param indicesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cts.output.cta.v2_12_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char indicesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (indicesMessageType) {
            case 'I':
                indexMessage.wrap(buffer, offset, end);
                return indexMessage;
            case 'Q':
                bidAndOfferIndexMessage.wrap(buffer, offset, end);
                return bidAndOfferIndexMessage;
            default:
                return null;
        }
    }
}
