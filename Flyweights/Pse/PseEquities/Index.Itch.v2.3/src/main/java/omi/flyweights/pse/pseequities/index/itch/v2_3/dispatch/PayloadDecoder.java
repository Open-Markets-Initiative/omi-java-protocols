package omi.flyweights.pse.pseequities.index.itch.v2_3.dispatch;

import omi.flyweights.pse.pseequities.index.itch.v2_3.messages.application.IndexMemberDirectoryMessage;
import omi.flyweights.pse.pseequities.index.itch.v2_3.messages.application.IndexValueMessage;
import omi.flyweights.pse.pseequities.index.itch.v2_3.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.pse.pseequities.index.itch.v2_3.messages.application.SystemEventMessage;
import omi.flyweights.pse.pseequities.index.itch.v2_3.messages.application.TimeStampSecondsMessage;
import omi.flyweights.pse.pseequities.index.itch.v2_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeStampSecondsMessage timeStampSecondsMessage = new TimeStampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final IndexMemberDirectoryMessage indexMemberDirectoryMessage = new IndexMemberDirectoryMessage();

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.pse.pseequities.index.itch.v2_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timeStampSecondsMessage.wrap(buffer, offset, end);
                return timeStampSecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                orderbookDirectoryMessage.wrap(buffer, offset, end);
                return orderbookDirectoryMessage;
            case 'Y':
                indexMemberDirectoryMessage.wrap(buffer, offset, end);
                return indexMemberDirectoryMessage;
            case 'Z':
                indexValueMessage.wrap(buffer, offset, end);
                return indexValueMessage;
            default:
                return null;
        }
    }
}
