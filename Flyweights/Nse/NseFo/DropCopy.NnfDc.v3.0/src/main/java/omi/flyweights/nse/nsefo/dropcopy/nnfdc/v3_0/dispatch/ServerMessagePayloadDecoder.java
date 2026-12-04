package omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.dispatch;

import omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseOrderMessage;
import omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseTradeMessage;
import omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignOffMessage;
import omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignonOutMessage;
import omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerMessagePayloadDecoder {

    private final DcSignonOutMessage dcSignonOutMessage = new DcSignonOutMessage();

    private final DcSignOffMessage dcSignOffMessage = new DcSignOffMessage();

    private final DcErrorResponseTradeMessage dcErrorResponseTradeMessage = new DcErrorResponseTradeMessage();

    private final DcErrorResponseOrderMessage dcErrorResponseOrderMessage = new DcErrorResponseOrderMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nse.nsefo.dropcopy.nnfdc.v3_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2501L) {
            dcSignonOutMessage.wrap(buffer, offset, end);
            return dcSignonOutMessage;
        }
        if (transactionCode == 2320L) {
            dcSignOffMessage.wrap(buffer, offset, end);
            return dcSignOffMessage;
        }
        if (transactionCode == 8006L) {
            dcErrorResponseTradeMessage.wrap(buffer, offset, end);
            return dcErrorResponseTradeMessage;
        }
        if (transactionCode == 9006L) {
            dcErrorResponseOrderMessage.wrap(buffer, offset, end);
            return dcErrorResponseOrderMessage;
        }
        return null;
    }
}
