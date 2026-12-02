package omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.dispatch;

import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.OrderbookDeltaUpdateMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.OrderbookSnapshotMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final SourceTimeReferenceMessage sourceTimeReferenceMessage = new SourceTimeReferenceMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final OrderbookSnapshotMessage orderbookSnapshotMessage = new OrderbookSnapshotMessage();

    private final OrderbookDeltaUpdateMessage orderbookDeltaUpdateMessage = new OrderbookDeltaUpdateMessage();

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
     * @throws omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
        if (messageType == 2L) {
            sourceTimeReferenceMessage.wrap(buffer, offset, end);
            return sourceTimeReferenceMessage;
        }
        if (messageType == 3L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (messageType == 32L) {
            symbolClearMessage.wrap(buffer, offset, end);
            return symbolClearMessage;
        }
        if (messageType == 34L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 13L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        if (messageType == 15L) {
            refreshRequestMessage.wrap(buffer, offset, end);
            return refreshRequestMessage;
        }
        if (messageType == 31L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 110L) {
            orderbookSnapshotMessage.wrap(buffer, offset, end);
            return orderbookSnapshotMessage;
        }
        if (messageType == 111L) {
            orderbookDeltaUpdateMessage.wrap(buffer, offset, end);
            return orderbookDeltaUpdateMessage;
        }
        return null;
    }
}
