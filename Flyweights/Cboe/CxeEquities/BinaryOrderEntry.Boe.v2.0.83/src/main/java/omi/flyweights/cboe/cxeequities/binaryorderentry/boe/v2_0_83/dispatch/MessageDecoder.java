package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.dispatch;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.CancelOrderV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.CancelRejectedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.LogoutMessage;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.MassCancelAcknowledgmentV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.ModifyOrderV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.OrderAcknowledgmentV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.OrderCancelledV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.OrderModifiedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.OrderRejectedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.OrderRestatedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.PurgeRejectedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.TradeCancelOrCorrectV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application.UserModifyRejectedV2Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final CancelOrderV2Message cancelOrderV2Message = new CancelOrderV2Message();

    private final ModifyOrderV2Message modifyOrderV2Message = new ModifyOrderV2Message();

    private final OrderAcknowledgmentV2Message orderAcknowledgmentV2Message = new OrderAcknowledgmentV2Message();

    private final OrderRejectedV2Message orderRejectedV2Message = new OrderRejectedV2Message();

    private final OrderModifiedV2Message orderModifiedV2Message = new OrderModifiedV2Message();

    private final OrderRestatedV2Message orderRestatedV2Message = new OrderRestatedV2Message();

    private final UserModifyRejectedV2Message userModifyRejectedV2Message = new UserModifyRejectedV2Message();

    private final OrderCancelledV2Message orderCancelledV2Message = new OrderCancelledV2Message();

    private final CancelRejectedV2Message cancelRejectedV2Message = new CancelRejectedV2Message();

    private final TradeCancelOrCorrectV2Message tradeCancelOrCorrectV2Message = new TradeCancelOrCorrectV2Message();

    private final PurgeRejectedV2Message purgeRejectedV2Message = new PurgeRejectedV2Message();

    private final MassCancelAcknowledgmentV2Message massCancelAcknowledgmentV2Message = new MassCancelAcknowledgmentV2Message();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 57L) {
            cancelOrderV2Message.wrap(buffer, offset, end);
            return cancelOrderV2Message;
        }
        if (messageType == 58L) {
            modifyOrderV2Message.wrap(buffer, offset, end);
            return modifyOrderV2Message;
        }
        if (messageType == 37L) {
            orderAcknowledgmentV2Message.wrap(buffer, offset, end);
            return orderAcknowledgmentV2Message;
        }
        if (messageType == 38L) {
            orderRejectedV2Message.wrap(buffer, offset, end);
            return orderRejectedV2Message;
        }
        if (messageType == 39L) {
            orderModifiedV2Message.wrap(buffer, offset, end);
            return orderModifiedV2Message;
        }
        if (messageType == 40L) {
            orderRestatedV2Message.wrap(buffer, offset, end);
            return orderRestatedV2Message;
        }
        if (messageType == 41L) {
            userModifyRejectedV2Message.wrap(buffer, offset, end);
            return userModifyRejectedV2Message;
        }
        if (messageType == 42L) {
            orderCancelledV2Message.wrap(buffer, offset, end);
            return orderCancelledV2Message;
        }
        if (messageType == 43L) {
            cancelRejectedV2Message.wrap(buffer, offset, end);
            return cancelRejectedV2Message;
        }
        if (messageType == 45L) {
            tradeCancelOrCorrectV2Message.wrap(buffer, offset, end);
            return tradeCancelOrCorrectV2Message;
        }
        if (messageType == 72L) {
            purgeRejectedV2Message.wrap(buffer, offset, end);
            return purgeRejectedV2Message;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentV2Message.wrap(buffer, offset, end);
            return massCancelAcknowledgmentV2Message;
        }
        return null;
    }
}
