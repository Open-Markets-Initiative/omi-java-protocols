package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.dispatch;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.messages.application.MassCancelDoneMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.messages.application.MassCancelRejectMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.messages.application.OrderCancelRejectMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.messages.application.PendingMassCancelMessage;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final PendingMassCancelMessage pendingMassCancelMessage = new PendingMassCancelMessage();

    private final MassCancelDoneMessage massCancelDoneMessage = new MassCancelDoneMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final MassCancelRejectMessage massCancelRejectMessage = new MassCancelRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10L) {
            pendingMassCancelMessage.wrap(buffer, offset, end);
            return pendingMassCancelMessage;
        }
        if (templateId == 12L) {
            massCancelDoneMessage.wrap(buffer, offset, end);
            return massCancelDoneMessage;
        }
        if (templateId == 18L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (templateId == 20L) {
            massCancelRejectMessage.wrap(buffer, offset, end);
            return massCancelRejectMessage;
        }
        return null;
    }
}
