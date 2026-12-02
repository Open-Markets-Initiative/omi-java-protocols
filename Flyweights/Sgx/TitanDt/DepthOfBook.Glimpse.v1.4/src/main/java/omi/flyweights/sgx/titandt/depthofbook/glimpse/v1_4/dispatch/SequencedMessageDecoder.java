package omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.dispatch;

import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.AddOrderMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.CombinationOrderBookDirectoryMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.EndOfSnapshotMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.OrderBookStateMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.SecondsMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application.TickSizeTableEntryMessage;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final CombinationOrderBookDirectoryMessage combinationOrderBookDirectoryMessage = new CombinationOrderBookDirectoryMessage();

    private final TickSizeTableEntryMessage tickSizeTableEntryMessage = new TickSizeTableEntryMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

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
     * @throws omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'M':
                combinationOrderBookDirectoryMessage.wrap(buffer, offset, end);
                return combinationOrderBookDirectoryMessage;
            case 'L':
                tickSizeTableEntryMessage.wrap(buffer, offset, end);
                return tickSizeTableEntryMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
