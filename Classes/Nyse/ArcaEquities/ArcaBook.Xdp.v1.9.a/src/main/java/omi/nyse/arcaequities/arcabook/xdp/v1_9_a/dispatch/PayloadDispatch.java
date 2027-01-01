package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.dispatch;

import java.util.Optional;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AddOrderMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AddOrderRefreshMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AttributedAddOrderMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.AttributedAddOrderRefreshMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.DeleteOrderMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ExecutionMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.HeartbeatResponseMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ImbalanceMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.MessageUnavailableMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.ModifyOrderMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RefreshHeaderMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RefreshRequestMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RequestResponseMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.RetransmissionRequestMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SecurityStatusMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SequenceNumberResetMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SourceTimeReferenceMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolClearMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolIndexMappingMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.SymbolIndexMappingRequestMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.TradingSessionChangeMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application.VendorMappingMessage;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 1L) {
            message = new SequenceNumberResetMessage();
        } else if (messageType == 2L) {
            message = new SourceTimeReferenceMessage();
        } else if (messageType == 12L) {
            message = new HeartbeatResponseMessage();
        } else if (messageType == 10L) {
            message = new RetransmissionRequestMessage();
        } else if (messageType == 15L) {
            message = new RefreshRequestMessage();
        } else if (messageType == 11L) {
            message = new RequestResponseMessage();
        } else if (messageType == 13L) {
            message = new SymbolIndexMappingRequestMessage();
        } else if (messageType == 3L) {
            message = new SymbolIndexMappingMessage();
        } else if (messageType == 4L) {
            message = new VendorMappingMessage();
        } else if (messageType == 31L) {
            message = new MessageUnavailableMessage();
        } else if (messageType == 32L) {
            message = new SymbolClearMessage();
        } else if (messageType == 33L) {
            message = new TradingSessionChangeMessage();
        } else if (messageType == 34L) {
            message = new SecurityStatusMessage();
        } else if (messageType == 35L) {
            message = new RefreshHeaderMessage();
        } else if (messageType == 100L) {
            message = new AddOrderMessage();
        } else if (messageType == 107L) {
            message = new AttributedAddOrderMessage();
        } else if (messageType == 101L) {
            message = new ModifyOrderMessage();
        } else if (messageType == 102L) {
            message = new DeleteOrderMessage();
        } else if (messageType == 103L) {
            message = new ExecutionMessage();
        } else if (messageType == 106L) {
            message = new AddOrderRefreshMessage();
        } else if (messageType == 108L) {
            message = new AttributedAddOrderRefreshMessage();
        } else if (messageType == 105L) {
            message = new ImbalanceMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
