package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.dispatch;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.AcceptedMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.AiqCancelledMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.CancelPendingMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.CancelRejectMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.CanceledMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.ExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.ExecutedWithReferencePriceMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.OrderModifiedMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.OrderPriorityUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.RejectedOrderMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.ReplacedMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.SequencedTradeNowMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AcceptedMessage acceptedMessage = new AcceptedMessage();

    private final ReplacedMessage replacedMessage = new ReplacedMessage();

    private final CanceledMessage canceledMessage = new CanceledMessage();

    private final AiqCancelledMessage aiqCancelledMessage = new AiqCancelledMessage();

    private final ExecutedMessage executedMessage = new ExecutedMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final ExecutedWithReferencePriceMessage executedWithReferencePriceMessage = new ExecutedWithReferencePriceMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

    private final CancelPendingMessage cancelPendingMessage = new CancelPendingMessage();

    private final CancelRejectMessage cancelRejectMessage = new CancelRejectMessage();

    private final OrderPriorityUpdateMessage orderPriorityUpdateMessage = new OrderPriorityUpdateMessage();

    private final OrderModifiedMessage orderModifiedMessage = new OrderModifiedMessage();

    private final SequencedTradeNowMessage sequencedTradeNowMessage = new SequencedTradeNowMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                acceptedMessage.wrap(buffer, offset, end);
                return acceptedMessage;
            case 'U':
                replacedMessage.wrap(buffer, offset, end);
                return replacedMessage;
            case 'C':
                canceledMessage.wrap(buffer, offset, end);
                return canceledMessage;
            case 'D':
                aiqCancelledMessage.wrap(buffer, offset, end);
                return aiqCancelledMessage;
            case 'E':
                executedMessage.wrap(buffer, offset, end);
                return executedMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'G':
                executedWithReferencePriceMessage.wrap(buffer, offset, end);
                return executedWithReferencePriceMessage;
            case 'F':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            case 'P':
                cancelPendingMessage.wrap(buffer, offset, end);
                return cancelPendingMessage;
            case 'I':
                cancelRejectMessage.wrap(buffer, offset, end);
                return cancelRejectMessage;
            case 'T':
                orderPriorityUpdateMessage.wrap(buffer, offset, end);
                return orderPriorityUpdateMessage;
            case 'M':
                orderModifiedMessage.wrap(buffer, offset, end);
                return orderModifiedMessage;
            case 'N':
                sequencedTradeNowMessage.wrap(buffer, offset, end);
                return sequencedTradeNowMessage;
            default:
                return null;
        }
    }
}
