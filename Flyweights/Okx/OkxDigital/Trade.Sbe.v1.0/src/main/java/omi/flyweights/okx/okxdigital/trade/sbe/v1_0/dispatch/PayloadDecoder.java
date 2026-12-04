package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.dispatch;

import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrderMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrderResponseMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrderMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrderResponseMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrderMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrderResponseMessage;
import omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final PlaceOrderMessage placeOrderMessage = new PlaceOrderMessage();

    private final PlaceOrderResponseMessage placeOrderResponseMessage = new PlaceOrderResponseMessage();

    private final AmendOrderMessage amendOrderMessage = new AmendOrderMessage();

    private final AmendOrderResponseMessage amendOrderResponseMessage = new AmendOrderResponseMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final CancelOrderResponseMessage cancelOrderResponseMessage = new CancelOrderResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.okx.okxdigital.trade.sbe.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            placeOrderMessage.wrap(buffer, offset, end);
            return placeOrderMessage;
        }
        if (templateId == 2L) {
            placeOrderResponseMessage.wrap(buffer, offset, end);
            return placeOrderResponseMessage;
        }
        if (templateId == 5L) {
            amendOrderMessage.wrap(buffer, offset, end);
            return amendOrderMessage;
        }
        if (templateId == 6L) {
            amendOrderResponseMessage.wrap(buffer, offset, end);
            return amendOrderResponseMessage;
        }
        if (templateId == 9L) {
            cancelOrderMessage.wrap(buffer, offset, end);
            return cancelOrderMessage;
        }
        if (templateId == 10L) {
            cancelOrderResponseMessage.wrap(buffer, offset, end);
            return cancelOrderResponseMessage;
        }
        return null;
    }
}
