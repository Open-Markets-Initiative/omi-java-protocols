package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.dispatch;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.CancelOrderCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.ModifyOrderCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.NewOrderCaEquitiesV1;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.NewOrderCaEquitiesV2;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.NewOrderCrossCaEquitiesV1;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.NewOrderCrossCaEquitiesV2;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.session.LoginRequestMessage;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Firm Message selects by Firm Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class FirmMessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final NewOrderCaEquitiesV1 newOrderCaEquitiesV1 = new NewOrderCaEquitiesV1();

    private final NewOrderCaEquitiesV2 newOrderCaEquitiesV2 = new NewOrderCaEquitiesV2();

    private final ModifyOrderCaEquitiesV modifyOrderCaEquitiesV = new ModifyOrderCaEquitiesV();

    private final CancelOrderCaEquitiesV cancelOrderCaEquitiesV = new CancelOrderCaEquitiesV();

    private final NewOrderCrossCaEquitiesV1 newOrderCrossCaEquitiesV1 = new NewOrderCrossCaEquitiesV1();

    private final NewOrderCrossCaEquitiesV2 newOrderCrossCaEquitiesV2 = new NewOrderCrossCaEquitiesV2();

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
     * @throws omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long firmMessageType, DirectBuffer buffer, int offset, int end) {
        if (firmMessageType == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (firmMessageType == 6001L) {
            newOrderCaEquitiesV1.wrap(buffer, offset, end);
            return newOrderCaEquitiesV1;
        }
        if (firmMessageType == 6006L) {
            newOrderCaEquitiesV2.wrap(buffer, offset, end);
            return newOrderCaEquitiesV2;
        }
        if (firmMessageType == 6002L) {
            modifyOrderCaEquitiesV.wrap(buffer, offset, end);
            return modifyOrderCaEquitiesV;
        }
        if (firmMessageType == 6003L) {
            cancelOrderCaEquitiesV.wrap(buffer, offset, end);
            return cancelOrderCaEquitiesV;
        }
        if (firmMessageType == 6004L) {
            newOrderCrossCaEquitiesV1.wrap(buffer, offset, end);
            return newOrderCrossCaEquitiesV1;
        }
        if (firmMessageType == 6005L) {
            newOrderCrossCaEquitiesV2.wrap(buffer, offset, end);
            return newOrderCrossCaEquitiesV2;
        }
        return null;
    }
}
