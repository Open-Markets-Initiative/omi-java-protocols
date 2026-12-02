package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.dispatch;

import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.BookRefreshRequestMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.ExtendedBookRefreshRequestMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application.UnavailableMessage;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final UnavailableMessage unavailableMessage = new UnavailableMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final BookRefreshRequestMessage bookRefreshRequestMessage = new BookRefreshRequestMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final ExtendedBookRefreshRequestMessage extendedBookRefreshRequestMessage = new ExtendedBookRefreshRequestMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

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
     * @throws omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (messageType == 5L) {
            unavailableMessage.wrap(buffer, offset, end);
            return unavailableMessage;
        }
        if (messageType == 10L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 20L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 22L) {
            bookRefreshRequestMessage.wrap(buffer, offset, end);
            return bookRefreshRequestMessage;
        }
        if (messageType == 24L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 27L) {
            extendedBookRefreshRequestMessage.wrap(buffer, offset, end);
            return extendedBookRefreshRequestMessage;
        }
        if (messageType == 34L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        return null;
    }
}
