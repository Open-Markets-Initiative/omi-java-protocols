package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.dispatch;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcDownloadRequestMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcOrdTrdRequestMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcOrderRequestMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SignonInMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientRegistrationPacketClientMessagePayloadDecoder {

    private final SignonInMessage signonInMessage = new SignonInMessage();

    private final DcDownloadRequestMessage dcDownloadRequestMessage = new DcDownloadRequestMessage();

    private final DcOrderRequestMessage dcOrderRequestMessage = new DcOrderRequestMessage();

    private final DcOrdTrdRequestMessage dcOrdTrdRequestMessage = new DcOrdTrdRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientRegistrationPacketClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2300L) {
            signonInMessage.wrap(buffer, offset, end);
            return signonInMessage;
        }
        if (transactionCode == 8000L) {
            dcDownloadRequestMessage.wrap(buffer, offset, end);
            return dcDownloadRequestMessage;
        }
        if (transactionCode == 8400L) {
            dcOrderRequestMessage.wrap(buffer, offset, end);
            return dcOrderRequestMessage;
        }
        if (transactionCode == 8500L) {
            dcOrdTrdRequestMessage.wrap(buffer, offset, end);
            return dcOrdTrdRequestMessage;
        }
        return null;
    }
}
