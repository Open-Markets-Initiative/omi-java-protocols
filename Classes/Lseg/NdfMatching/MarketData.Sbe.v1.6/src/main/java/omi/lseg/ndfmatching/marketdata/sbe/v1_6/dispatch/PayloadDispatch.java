package omi.lseg.ndfmatching.marketdata.sbe.v1_6.dispatch;

import java.util.Optional;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.ContextMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.EncryptedWrapMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.EndOfConflationMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.EstablishMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.FinishedSendingMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.HeartbeatMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.MarketDataRequestMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.MarketDataRequestRejectionMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.NegotiateMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityDefinitionMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityDefinitionRequestMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SecurityStatusMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.SessionRejectMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.TerminateMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application.TopicMessage;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: MarketDataSnapshotFullRefreshMessage, MarketDataIncrementalRefreshMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 500L) {
            message = new NegotiateMessage();
        } else if (templateId == 501L) {
            message = new EstablishMessage();
        } else if (templateId == 502L) {
            message = new SessionRejectMessage();
        } else if (templateId == 503L) {
            message = new TerminateMessage();
        } else if (templateId == 504L) {
            message = new HeartbeatMessage();
        } else if (templateId == 510L) {
            message = new TopicMessage();
        } else if (templateId == 511L) {
            message = new ContextMessage();
        } else if (templateId == 512L) {
            message = new FinishedSendingMessage();
        } else if (templateId == 2L) {
            message = new SecurityDefinitionRequestMessage();
        } else if (templateId == 3L) {
            message = new MarketDataRequestMessage();
        } else if (templateId == 6L) {
            message = new MarketDataRequestRejectionMessage();
        } else if (templateId == 7L) {
            message = new SecurityDefinitionMessage();
        } else if (templateId == 10L) {
            message = new SecurityStatusMessage();
        } else if (templateId == 11L) {
            message = new EndOfConflationMessage();
        } else if (templateId == 12L) {
            message = new EncryptedWrapMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
