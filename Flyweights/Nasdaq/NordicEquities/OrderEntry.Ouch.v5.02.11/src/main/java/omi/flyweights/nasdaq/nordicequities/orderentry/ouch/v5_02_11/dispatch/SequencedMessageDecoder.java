package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.dispatch;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.AccountQueryResponseMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.CancelPendingMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.CancelRejectedMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.CancelledOrderMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.ExecutedOrderMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.GtcCancelledMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.MmoRefreshRequestMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.PendingOrderMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.RejectedOrderMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.ReplacePendingMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.ResponseToMmiNotificationMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.StreamStatusMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final CancelledOrderMessage cancelledOrderMessage = new CancelledOrderMessage();

    private final CancelPendingMessage cancelPendingMessage = new CancelPendingMessage();

    private final ReplacePendingMessage replacePendingMessage = new ReplacePendingMessage();

    private final ExecutedOrderMessage executedOrderMessage = new ExecutedOrderMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

    private final CancelRejectedMessage cancelRejectedMessage = new CancelRejectedMessage();

    private final MmoRefreshRequestMessage mmoRefreshRequestMessage = new MmoRefreshRequestMessage();

    private final AccountQueryResponseMessage accountQueryResponseMessage = new AccountQueryResponseMessage();

    private final GtcCancelledMessage gtcCancelledMessage = new GtcCancelledMessage();

    private final ResponseToMmiNotificationMessage responseToMmiNotificationMessage = new ResponseToMmiNotificationMessage();

    private final PendingOrderMessage pendingOrderMessage = new PendingOrderMessage();

    private final StreamStatusMessage streamStatusMessage = new StreamStatusMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'C':
                cancelledOrderMessage.wrap(buffer, offset, end);
                return cancelledOrderMessage;
            case 'P':
                cancelPendingMessage.wrap(buffer, offset, end);
                return cancelPendingMessage;
            case 'N':
                replacePendingMessage.wrap(buffer, offset, end);
                return replacePendingMessage;
            case 'E':
                executedOrderMessage.wrap(buffer, offset, end);
                return executedOrderMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            case 'I':
                cancelRejectedMessage.wrap(buffer, offset, end);
                return cancelRejectedMessage;
            case 'W':
                mmoRefreshRequestMessage.wrap(buffer, offset, end);
                return mmoRefreshRequestMessage;
            case 'Q':
                accountQueryResponseMessage.wrap(buffer, offset, end);
                return accountQueryResponseMessage;
            case 'G':
                gtcCancelledMessage.wrap(buffer, offset, end);
                return gtcCancelledMessage;
            case 'R':
                responseToMmiNotificationMessage.wrap(buffer, offset, end);
                return responseToMmiNotificationMessage;
            case 'M':
                pendingOrderMessage.wrap(buffer, offset, end);
                return pendingOrderMessage;
            case 'D':
                streamStatusMessage.wrap(buffer, offset, end);
                return streamStatusMessage;
            default:
                return null;
        }
    }
}
