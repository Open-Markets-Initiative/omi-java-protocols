package omi.binance.binancespot.marketdata.sbe.v1_0.dispatch;

import java.util.Optional;
import omi.binance.binancespot.marketdata.sbe.v1_0.messages.application.BestBidAskStreamEventMessage;
import omi.binance.binancespot.marketdata.sbe.v1_0.messages.application.DepthDiffStreamEventMessage;
import omi.binance.binancespot.marketdata.sbe.v1_0.messages.application.DepthSnapshotStreamEventMessage;
import omi.binance.binancespot.marketdata.sbe.v1_0.messages.application.TradesStreamEventMessage;
import omi.binance.binancespot.marketdata.sbe.v1_0.types.Message;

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
        if (templateId == 10000L) {
            message = new TradesStreamEventMessage();
        } else if (templateId == 10001L) {
            message = new BestBidAskStreamEventMessage();
        } else if (templateId == 10002L) {
            message = new DepthSnapshotStreamEventMessage();
        } else if (templateId == 10003L) {
            message = new DepthDiffStreamEventMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
