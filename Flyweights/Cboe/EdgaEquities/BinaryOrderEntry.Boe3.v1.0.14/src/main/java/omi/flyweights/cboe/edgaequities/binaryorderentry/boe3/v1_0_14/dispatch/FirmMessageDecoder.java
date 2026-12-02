package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.dispatch;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application.CancelOrderUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application.ModifyOrderUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application.NewOrderShortUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application.NewOrderUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.application.ResetRiskUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderUsEquitiesV newOrderUsEquitiesV = new NewOrderUsEquitiesV();

    private final NewOrderShortUsEquitiesV newOrderShortUsEquitiesV = new NewOrderShortUsEquitiesV();

    private final CancelOrderUsEquitiesV cancelOrderUsEquitiesV = new CancelOrderUsEquitiesV();

    private final ModifyOrderUsEquitiesV modifyOrderUsEquitiesV = new ModifyOrderUsEquitiesV();

    private final ResetRiskUsEquitiesV resetRiskUsEquitiesV = new ResetRiskUsEquitiesV();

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
     * @throws omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 4001L) {
            newOrderUsEquitiesV.wrap(buffer, offset, end);
            return newOrderUsEquitiesV;
        }
        if (firmMessageType == 4006L) {
            newOrderShortUsEquitiesV.wrap(buffer, offset, end);
            return newOrderShortUsEquitiesV;
        }
        if (firmMessageType == 4003L) {
            cancelOrderUsEquitiesV.wrap(buffer, offset, end);
            return cancelOrderUsEquitiesV;
        }
        if (firmMessageType == 4002L) {
            modifyOrderUsEquitiesV.wrap(buffer, offset, end);
            return modifyOrderUsEquitiesV;
        }
        if (firmMessageType == 4004L) {
            resetRiskUsEquitiesV.wrap(buffer, offset, end);
            return resetRiskUsEquitiesV;
        }
        return null;
    }
}
