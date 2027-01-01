package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.dispatch;

import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AddOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AddOrderRefreshMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AttributedAddOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AttributedAddOrderRefreshMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.DeleteOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ExecutionMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.HeartbeatResponseMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ImbalanceMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.MessageUnavailableMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ModifyOrderMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RefreshRequestMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RequestResponseMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RetransmissionRequestMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SecurityStatusMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SequenceNumberResetMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SourceTimeReferenceMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolClearMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolIndexMappingMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolIndexMappingRequestMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.TradingSessionChangeMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.VendorMappingMessage;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;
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

    private final HeartbeatResponseMessage heartbeatResponseMessage = new HeartbeatResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RefreshRequestMessage refreshRequestMessage = new RefreshRequestMessage();

    private final RequestResponseMessage requestResponseMessage = new RequestResponseMessage();

    private final SymbolIndexMappingRequestMessage symbolIndexMappingRequestMessage = new SymbolIndexMappingRequestMessage();

    private final SymbolIndexMappingMessage symbolIndexMappingMessage = new SymbolIndexMappingMessage();

    private final VendorMappingMessage vendorMappingMessage = new VendorMappingMessage();

    private final MessageUnavailableMessage messageUnavailableMessage = new MessageUnavailableMessage();

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final TradingSessionChangeMessage tradingSessionChangeMessage = new TradingSessionChangeMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AttributedAddOrderMessage attributedAddOrderMessage = new AttributedAddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final ExecutionMessage executionMessage = new ExecutionMessage();

    private final AddOrderRefreshMessage addOrderRefreshMessage = new AddOrderRefreshMessage();

    private final AttributedAddOrderRefreshMessage attributedAddOrderRefreshMessage = new AttributedAddOrderRefreshMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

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
     * @throws omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 12L) {
            heartbeatResponseMessage.wrap(buffer, offset, end);
            return heartbeatResponseMessage;
        }
        if (messageType == 10L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 15L) {
            refreshRequestMessage.wrap(buffer, offset, end);
            return refreshRequestMessage;
        }
        if (messageType == 11L) {
            requestResponseMessage.wrap(buffer, offset, end);
            return requestResponseMessage;
        }
        if (messageType == 13L) {
            symbolIndexMappingRequestMessage.wrap(buffer, offset, end);
            return symbolIndexMappingRequestMessage;
        }
        if (messageType == 3L) {
            symbolIndexMappingMessage.wrap(buffer, offset, end);
            return symbolIndexMappingMessage;
        }
        if (messageType == 4L) {
            vendorMappingMessage.wrap(buffer, offset, end);
            return vendorMappingMessage;
        }
        if (messageType == 31L) {
            messageUnavailableMessage.wrap(buffer, offset, end);
            return messageUnavailableMessage;
        }
        if (messageType == 32L) {
            symbolClearMessage.wrap(buffer, offset, end);
            return symbolClearMessage;
        }
        if (messageType == 33L) {
            tradingSessionChangeMessage.wrap(buffer, offset, end);
            return tradingSessionChangeMessage;
        }
        if (messageType == 34L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (messageType == 100L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 107L) {
            attributedAddOrderMessage.wrap(buffer, offset, end);
            return attributedAddOrderMessage;
        }
        if (messageType == 101L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 102L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 103L) {
            executionMessage.wrap(buffer, offset, end);
            return executionMessage;
        }
        if (messageType == 106L) {
            addOrderRefreshMessage.wrap(buffer, offset, end);
            return addOrderRefreshMessage;
        }
        if (messageType == 108L) {
            attributedAddOrderRefreshMessage.wrap(buffer, offset, end);
            return attributedAddOrderRefreshMessage;
        }
        if (messageType == 105L) {
            imbalanceMessage.wrap(buffer, offset, end);
            return imbalanceMessage;
        }
        return null;
    }
}
