package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.dispatch;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.CancelOrderJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.ModifyOrderJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.NewOrderJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderJpEquitiesV newOrderJpEquitiesV = new NewOrderJpEquitiesV();

    private final ModifyOrderJpEquitiesV modifyOrderJpEquitiesV = new ModifyOrderJpEquitiesV();

    private final CancelOrderJpEquitiesV cancelOrderJpEquitiesV = new CancelOrderJpEquitiesV();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public FirmMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param firmMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 5001L) {
            newOrderJpEquitiesV.wrap(buffer, offset, end);
            return newOrderJpEquitiesV;
        }
        if (firmMessageType == 5002L) {
            modifyOrderJpEquitiesV.wrap(buffer, offset, end);
            return modifyOrderJpEquitiesV;
        }
        if (firmMessageType == 5003L) {
            cancelOrderJpEquitiesV.wrap(buffer, offset, end);
            return cancelOrderJpEquitiesV;
        }
        return null;
    }
}
