package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.dispatch;

import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application.CancelOrderEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application.ModifyOrderEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application.NewOrderEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderEuEquitiesV newOrderEuEquitiesV = new NewOrderEuEquitiesV();

    private final CancelOrderEuEquitiesV cancelOrderEuEquitiesV = new CancelOrderEuEquitiesV();

    private final ModifyOrderEuEquitiesV modifyOrderEuEquitiesV = new ModifyOrderEuEquitiesV();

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
     * @throws omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 7001L) {
            newOrderEuEquitiesV.wrap(buffer, offset, end);
            return newOrderEuEquitiesV;
        }
        if (firmMessageType == 7003L) {
            cancelOrderEuEquitiesV.wrap(buffer, offset, end);
            return cancelOrderEuEquitiesV;
        }
        if (firmMessageType == 7002L) {
            modifyOrderEuEquitiesV.wrap(buffer, offset, end);
            return modifyOrderEuEquitiesV;
        }
        return null;
    }
}
