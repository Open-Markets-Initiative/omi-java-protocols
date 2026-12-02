package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.dispatch;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.AddOrderMpidAttribution;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.AddOrderNoMpidAttribution;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.CombinationOrderBookDirectory;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.EndOfSnapshotMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.OrderBookDirectory;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.OrderBookStateMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application.TickSizeTableEntry;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;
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

    private final CombinationOrderBookDirectory combinationOrderBookDirectory = new CombinationOrderBookDirectory();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderNoMpidAttribution addOrderNoMpidAttribution = new AddOrderNoMpidAttribution();

    private final AddOrderMpidAttribution addOrderMpidAttribution = new AddOrderMpidAttribution();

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
     * @throws omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.DecodeException when the bytes are too few for the message selected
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
                combinationOrderBookDirectory.wrap(buffer, offset, end);
                return combinationOrderBookDirectory;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderNoMpidAttribution.wrap(buffer, offset, end);
                return addOrderNoMpidAttribution;
            case 'F':
                addOrderMpidAttribution.wrap(buffer, offset, end);
                return addOrderMpidAttribution;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
