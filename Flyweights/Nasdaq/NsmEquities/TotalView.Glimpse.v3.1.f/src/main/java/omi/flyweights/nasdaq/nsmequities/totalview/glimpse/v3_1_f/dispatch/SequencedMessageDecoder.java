package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.AddOrderMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.AddOrderMpidAttributionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.EndOfSnapshotMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.MillisecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final MillisecondsMessage millisecondsMessage = new MillisecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderMpidAttributionMessage addOrderMpidAttributionMessage = new AddOrderMpidAttributionMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'M':
                millisecondsMessage.wrap(buffer, offset, end);
                return millisecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'F':
                addOrderMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderMpidAttributionMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
