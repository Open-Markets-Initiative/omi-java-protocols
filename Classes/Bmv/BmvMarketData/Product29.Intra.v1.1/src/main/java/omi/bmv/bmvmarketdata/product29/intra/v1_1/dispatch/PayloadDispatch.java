package omi.bmv.bmvmarketdata.product29.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.BenchmarkTradeMessage;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.DepthAtBestPricesMessage;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.LastQuoteMessage;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.PriceLeaderboardMessage;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.messages.application.TradingSniperMessage;
import omi.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;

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
        if (messageType == 109L) {
            message = new LastQuoteMessage();
        } else if (messageType == 58L) {
            message = new BenchmarkTradeMessage();
        } else if (messageType == 64L) {
            message = new PriceLeaderboardMessage();
        } else if (messageType == 60L) {
            message = new TradingSniperMessage();
        } else if (messageType == 94L) {
            message = new DepthAtBestPricesMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
