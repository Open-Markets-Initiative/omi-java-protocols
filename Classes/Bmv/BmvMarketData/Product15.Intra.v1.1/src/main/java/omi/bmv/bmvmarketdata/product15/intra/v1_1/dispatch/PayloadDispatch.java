package omi.bmv.bmvmarketdata.product15.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ContinuousAuctionsBeginningMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.EventsSystemMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.MiddlePriceExistingQuotesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.MutualFundTradesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderAdditionMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderChangeMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ProbableAllocationPriceMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.StatusChangesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.TradabilityMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.VirtualTradesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;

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
        } else if (messageType == 80L) {
            message = new CapitalTradesMessage();
        } else if (messageType == 50L) {
            message = new ProbableAllocationPriceMessage();
        } else if (messageType == 51L) {
            message = new ContinuousAuctionsBeginningMessage();
        } else if (messageType == 53L) {
            message = new MiddlePriceExistingQuotesMessage();
        } else if (messageType == 90L) {
            message = new RegistryOperationsMessage();
        } else if (messageType == 89L) {
            message = new MutualFundTradesMessage();
        } else if (messageType == 69L) {
            message = new TradabilityMessage();
        } else if (messageType == 86L) {
            message = new VirtualTradesMessage();
        } else if (messageType == 65L) {
            message = new OrderAdditionMessage();
        } else if (messageType == 67L) {
            message = new ExecutionOfOrdersMessage();
        } else if (messageType == 68L) {
            message = new OrderCancellationMessage();
        } else if (messageType == 70L) {
            message = new OrderChangeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
