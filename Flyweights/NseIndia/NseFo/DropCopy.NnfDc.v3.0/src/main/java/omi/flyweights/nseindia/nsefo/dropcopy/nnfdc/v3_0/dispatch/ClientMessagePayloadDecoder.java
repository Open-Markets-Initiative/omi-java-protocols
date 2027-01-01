package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.dispatch;

import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcOntSubscriptionRequestMessage;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignonInMessage;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcTrdSubscriptionRequestMessage;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessagePayloadDecoder {

    private final DcSignonInMessage dcSignonInMessage = new DcSignonInMessage();

    private final DcTrdSubscriptionRequestMessage dcTrdSubscriptionRequestMessage = new DcTrdSubscriptionRequestMessage();

    private final DcOntSubscriptionRequestMessage dcOntSubscriptionRequestMessage = new DcOntSubscriptionRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2500L) {
            dcSignonInMessage.wrap(buffer, offset, end);
            return dcSignonInMessage;
        }
        if (transactionCode == 8000L) {
            dcTrdSubscriptionRequestMessage.wrap(buffer, offset, end);
            return dcTrdSubscriptionRequestMessage;
        }
        if (transactionCode == 9000L) {
            dcOntSubscriptionRequestMessage.wrap(buffer, offset, end);
            return dcOntSubscriptionRequestMessage;
        }
        return null;
    }
}
