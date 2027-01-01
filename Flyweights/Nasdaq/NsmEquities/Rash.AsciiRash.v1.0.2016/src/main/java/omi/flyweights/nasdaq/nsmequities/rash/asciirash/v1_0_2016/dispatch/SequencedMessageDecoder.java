package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.dispatch;

import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.AcceptedOrderMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.AcceptedOrderMessageWithCrossFunctionality;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.CanceledOrderMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.ExecutedOrderMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.ExecutedWithReferencePriceMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.RejectedOrderMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.messages.application.TradeCorrectionMessage;
import omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AcceptedOrderMessage acceptedOrderMessage = new AcceptedOrderMessage();

    private final AcceptedOrderMessageWithCrossFunctionality acceptedOrderMessageWithCrossFunctionality = new AcceptedOrderMessageWithCrossFunctionality();

    private final CanceledOrderMessage canceledOrderMessage = new CanceledOrderMessage();

    private final RejectedOrderMessage rejectedOrderMessage = new RejectedOrderMessage();

    private final ExecutedOrderMessage executedOrderMessage = new ExecutedOrderMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final ExecutedWithReferencePriceMessage executedWithReferencePriceMessage = new ExecutedWithReferencePriceMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                acceptedOrderMessage.wrap(buffer, offset, end);
                return acceptedOrderMessage;
            case 'R':
                acceptedOrderMessageWithCrossFunctionality.wrap(buffer, offset, end);
                return acceptedOrderMessageWithCrossFunctionality;
            case 'C':
                canceledOrderMessage.wrap(buffer, offset, end);
                return canceledOrderMessage;
            case 'J':
                rejectedOrderMessage.wrap(buffer, offset, end);
                return rejectedOrderMessage;
            case 'E':
                executedOrderMessage.wrap(buffer, offset, end);
                return executedOrderMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'G':
                executedWithReferencePriceMessage.wrap(buffer, offset, end);
                return executedWithReferencePriceMessage;
            case 'F':
                tradeCorrectionMessage.wrap(buffer, offset, end);
                return tradeCorrectionMessage;
            default:
                return null;
        }
    }
}
