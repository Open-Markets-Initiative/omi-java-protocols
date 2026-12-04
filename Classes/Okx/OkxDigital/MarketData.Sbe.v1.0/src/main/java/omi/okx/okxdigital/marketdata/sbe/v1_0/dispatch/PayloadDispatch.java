package omi.okx.okxdigital.marketdata.sbe.v1_0.dispatch;

import java.util.Optional;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BboTbtChannelEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtChannelEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtElpChannelEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtElpExponentUpdateEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.BooksL2TbtExponentUpdateEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.SnapshotDepthResponseEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.messages.application.TradesChannelEventMessage;
import omi.okx.okxdigital.marketdata.sbe.v1_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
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
        if (templateId == 1000L) {
            message = new BboTbtChannelEventMessage();
        } else if (templateId == 1001L) {
            message = new BooksL2TbtChannelEventMessage();
        } else if (templateId == 1002L) {
            message = new BooksL2TbtExponentUpdateEventMessage();
        } else if (templateId == 1003L) {
            message = new BooksL2TbtElpChannelEventMessage();
        } else if (templateId == 1004L) {
            message = new BooksL2TbtElpExponentUpdateEventMessage();
        } else if (templateId == 1005L) {
            message = new TradesChannelEventMessage();
        } else if (templateId == 1006L) {
            message = new SnapshotDepthResponseEventMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
