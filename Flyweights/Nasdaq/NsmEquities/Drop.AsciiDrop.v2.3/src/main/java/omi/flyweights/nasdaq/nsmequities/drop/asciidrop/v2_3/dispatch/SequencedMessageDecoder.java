package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.dispatch;

import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.ExistingOrderCanceledMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.ExistingOrderCancelledAiqMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.ExistingOrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.ExistingOrderModifiedMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.ExistingOrderReplacedMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.NewOrderAcceptedMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.PreviousExecutionBrokenMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final NewOrderAcceptedMessage newOrderAcceptedMessage = new NewOrderAcceptedMessage();

    private final ExistingOrderExecutedMessage existingOrderExecutedMessage = new ExistingOrderExecutedMessage();

    private final ExistingOrderCanceledMessage existingOrderCanceledMessage = new ExistingOrderCanceledMessage();

    private final PreviousExecutionBrokenMessage previousExecutionBrokenMessage = new PreviousExecutionBrokenMessage();

    private final ExistingOrderReplacedMessage existingOrderReplacedMessage = new ExistingOrderReplacedMessage();

    private final ExistingOrderModifiedMessage existingOrderModifiedMessage = new ExistingOrderModifiedMessage();

    private final ExistingOrderCancelledAiqMessage existingOrderCancelledAiqMessage = new ExistingOrderCancelledAiqMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                newOrderAcceptedMessage.wrap(buffer, offset, end);
                return newOrderAcceptedMessage;
            case 'E':
                existingOrderExecutedMessage.wrap(buffer, offset, end);
                return existingOrderExecutedMessage;
            case 'X':
                existingOrderCanceledMessage.wrap(buffer, offset, end);
                return existingOrderCanceledMessage;
            case 'B':
                previousExecutionBrokenMessage.wrap(buffer, offset, end);
                return previousExecutionBrokenMessage;
            case 'U':
                existingOrderReplacedMessage.wrap(buffer, offset, end);
                return existingOrderReplacedMessage;
            case 'M':
                existingOrderModifiedMessage.wrap(buffer, offset, end);
                return existingOrderModifiedMessage;
            case 'Y':
                existingOrderCancelledAiqMessage.wrap(buffer, offset, end);
                return existingOrderCancelledAiqMessage;
            case 'C':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            default:
                return null;
        }
    }
}
