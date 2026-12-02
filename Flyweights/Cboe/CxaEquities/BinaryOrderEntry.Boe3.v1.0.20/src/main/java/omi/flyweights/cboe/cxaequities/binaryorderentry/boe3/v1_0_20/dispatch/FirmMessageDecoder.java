package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.dispatch;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.CancelOrderAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.ModifyOrderAuEquitiesV1;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.ModifyOrderAuEquitiesV2;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.NewOrderAuEquitiesV1;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.NewOrderAuEquitiesV2;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderAuEquitiesV1 newOrderAuEquitiesV1 = new NewOrderAuEquitiesV1();

    private final NewOrderAuEquitiesV2 newOrderAuEquitiesV2 = new NewOrderAuEquitiesV2();

    private final ModifyOrderAuEquitiesV1 modifyOrderAuEquitiesV1 = new ModifyOrderAuEquitiesV1();

    private final ModifyOrderAuEquitiesV2 modifyOrderAuEquitiesV2 = new ModifyOrderAuEquitiesV2();

    private final CancelOrderAuEquitiesV cancelOrderAuEquitiesV = new CancelOrderAuEquitiesV();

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
     * @throws omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 3001L) {
            newOrderAuEquitiesV1.wrap(buffer, offset, end);
            return newOrderAuEquitiesV1;
        }
        if (firmMessageType == 3005L) {
            newOrderAuEquitiesV2.wrap(buffer, offset, end);
            return newOrderAuEquitiesV2;
        }
        if (firmMessageType == 3002L) {
            modifyOrderAuEquitiesV1.wrap(buffer, offset, end);
            return modifyOrderAuEquitiesV1;
        }
        if (firmMessageType == 3006L) {
            modifyOrderAuEquitiesV2.wrap(buffer, offset, end);
            return modifyOrderAuEquitiesV2;
        }
        if (firmMessageType == 3003L) {
            cancelOrderAuEquitiesV.wrap(buffer, offset, end);
            return cancelOrderAuEquitiesV;
        }
        return null;
    }
}
