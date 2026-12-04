package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.dispatch;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.ReRequestMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.RequestDataRetrievalMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application.SubscribingToIndicesServiceMessage;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Client Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessagePayloadDecoder {

    private final ReRequestMessage reRequestMessage = new ReRequestMessage();

    private final RequestDataRetrievalMessage requestDataRetrievalMessage = new RequestDataRetrievalMessage();

    private final SubscribingToIndicesServiceMessage subscribingToIndicesServiceMessage = new SubscribingToIndicesServiceMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param clientMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long clientMessageType, DirectBuffer buffer, int offset, int end) {
        if (clientMessageType == 3L) {
            reRequestMessage.wrap(buffer, offset, end);
            return reRequestMessage;
        }
        if (clientMessageType == 36L) {
            requestDataRetrievalMessage.wrap(buffer, offset, end);
            return requestDataRetrievalMessage;
        }
        if (clientMessageType == 37L) {
            requestDataRetrievalMessage.wrap(buffer, offset, end);
            return requestDataRetrievalMessage;
        }
        if (clientMessageType == 98L) {
            subscribingToIndicesServiceMessage.wrap(buffer, offset, end);
            return subscribingToIndicesServiceMessage;
        }
        return null;
    }
}
