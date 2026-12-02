package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.dispatch;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.AcceptedMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.BrokenTradeMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.CanceledMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.ExecutedOrderMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.RejectedOrderMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.ReplacedMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application.SystemEventMessage;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;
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

    private final ExecutedOrderMessage executedOrderMessage = new ExecutedOrderMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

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
     * @throws omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.DecodeException when the bytes are too few for the message selected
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
            case 'E':
                executedOrderMessage.wrap(buffer, offset, end);
                return executedOrderMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            default:
                return null;
        }
    }
}
