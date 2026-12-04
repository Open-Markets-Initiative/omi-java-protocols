package omi.bmv.bmvmarketdata.product19.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.DepthMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.DerivativesMarketTradesMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.EventsSystemMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.OpenInterestMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.StatisticsOfInstrumentsMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.StatusChangesMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.bmv.bmvmarketdata.product19.intra.v1_1.types.Message;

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
        if (messageType == 83L) {
            message = new EventsSystemMessage();
        } else if (messageType == 72L) {
            message = new TradeCancellationMessage();
        } else if (messageType == 52L) {
            message = new StatusChangesMessage();
        } else if (messageType == 77L) {
            message = new WeightedAveragePriceSettlementPricesMessage();
        } else if (messageType == 49L) {
            message = new DepthMessage();
        } else if (messageType == 73L) {
            message = new OpenInterestMessage();
        } else if (messageType == 81L) {
            message = new DerivativesMarketTradesMessage();
        } else if (messageType == 82L) {
            message = new StatisticsOfInstrumentsMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
