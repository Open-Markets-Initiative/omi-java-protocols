package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.dispatch;

import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.CancelByOrderId;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.CancelOrder;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.EnterMmOrder;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.EnterOrder;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.MassCancel;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.messages.application.ReplaceOrder;
import omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final EnterOrder enterOrder = new EnterOrder();

    private final EnterMmOrder enterMmOrder = new EnterMmOrder();

    private final ReplaceOrder replaceOrder = new ReplaceOrder();

    private final CancelOrder cancelOrder = new CancelOrder();

    private final CancelByOrderId cancelByOrderId = new CancelByOrderId();

    private final MassCancel massCancel = new MassCancel();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param unsequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'O':
                enterOrder.wrap(buffer, offset, end);
                return enterOrder;
            case 'P':
                enterMmOrder.wrap(buffer, offset, end);
                return enterMmOrder;
            case 'U':
                replaceOrder.wrap(buffer, offset, end);
                return replaceOrder;
            case 'X':
                cancelOrder.wrap(buffer, offset, end);
                return cancelOrder;
            case 'Y':
                cancelByOrderId.wrap(buffer, offset, end);
                return cancelByOrderId;
            case 'M':
                massCancel.wrap(buffer, offset, end);
                return massCancel;
            default:
                return null;
        }
    }
}
