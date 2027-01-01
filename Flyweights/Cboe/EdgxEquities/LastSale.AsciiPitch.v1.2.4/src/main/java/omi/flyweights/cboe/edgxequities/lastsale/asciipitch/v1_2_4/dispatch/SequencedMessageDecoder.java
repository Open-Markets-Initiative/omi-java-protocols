package omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.dispatch;

import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.messages.application.LastSaleExtendedMessage;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.messages.application.LastSaleMessage;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

    private final LastSaleExtendedMessage lastSaleExtendedMessage = new LastSaleExtendedMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.lastsale.asciipitch.v1_2_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'L':
                lastSaleMessage.wrap(buffer, offset, end);
                return lastSaleMessage;
            case '5':
                lastSaleExtendedMessage.wrap(buffer, offset, end);
                return lastSaleExtendedMessage;
            case 'B':
                tradeBreakMessage.wrap(buffer, offset, end);
                return tradeBreakMessage;
            default:
                return null;
        }
    }
}
