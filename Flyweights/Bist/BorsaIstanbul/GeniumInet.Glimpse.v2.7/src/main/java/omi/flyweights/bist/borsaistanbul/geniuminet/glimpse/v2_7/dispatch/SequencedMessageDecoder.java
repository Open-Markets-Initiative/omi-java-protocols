package omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.dispatch;

import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.AddOrderNoMpidAttribution;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.AddOrderWithMpidAttribution;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.CombinationOrderBookLeg;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.EndOfSnapshotMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.OrderBookDirectory;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.OrderBookStateMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.SecondsMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.ShortSellStatus;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.messages.application.TickSizeTableEntry;
import omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectory orderBookDirectory = new OrderBookDirectory();

    private final CombinationOrderBookLeg combinationOrderBookLeg = new CombinationOrderBookLeg();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final ShortSellStatus shortSellStatus = new ShortSellStatus();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderNoMpidAttribution addOrderNoMpidAttribution = new AddOrderNoMpidAttribution();

    private final AddOrderWithMpidAttribution addOrderWithMpidAttribution = new AddOrderWithMpidAttribution();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectory.wrap(buffer, offset, end);
                return orderBookDirectory;
            case 'M':
                combinationOrderBookLeg.wrap(buffer, offset, end);
                return combinationOrderBookLeg;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'V':
                shortSellStatus.wrap(buffer, offset, end);
                return shortSellStatus;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderNoMpidAttribution.wrap(buffer, offset, end);
                return addOrderNoMpidAttribution;
            case 'F':
                addOrderWithMpidAttribution.wrap(buffer, offset, end);
                return addOrderWithMpidAttribution;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
