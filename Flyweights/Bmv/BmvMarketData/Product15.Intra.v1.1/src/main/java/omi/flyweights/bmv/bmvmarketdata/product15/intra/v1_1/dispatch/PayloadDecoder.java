package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ContinuousAuctionsBeginningMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.EventsSystemMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.MiddlePriceExistingQuotesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.MutualFundTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderAdditionMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.OrderChangeMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.ProbableAllocationPriceMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.StatusChangesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.TradabilityMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.VirtualTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final EventsSystemMessage eventsSystemMessage = new EventsSystemMessage();

    private final TradeCancellationMessage tradeCancellationMessage = new TradeCancellationMessage();

    private final StatusChangesMessage statusChangesMessage = new StatusChangesMessage();

    private final WeightedAveragePriceSettlementPricesMessage weightedAveragePriceSettlementPricesMessage = new WeightedAveragePriceSettlementPricesMessage();

    private final CapitalTradesMessage capitalTradesMessage = new CapitalTradesMessage();

    private final ProbableAllocationPriceMessage probableAllocationPriceMessage = new ProbableAllocationPriceMessage();

    private final ContinuousAuctionsBeginningMessage continuousAuctionsBeginningMessage = new ContinuousAuctionsBeginningMessage();

    private final MiddlePriceExistingQuotesMessage middlePriceExistingQuotesMessage = new MiddlePriceExistingQuotesMessage();

    private final RegistryOperationsMessage registryOperationsMessage = new RegistryOperationsMessage();

    private final MutualFundTradesMessage mutualFundTradesMessage = new MutualFundTradesMessage();

    private final TradabilityMessage tradabilityMessage = new TradabilityMessage();

    private final VirtualTradesMessage virtualTradesMessage = new VirtualTradesMessage();

    private final OrderAdditionMessage orderAdditionMessage = new OrderAdditionMessage();

    private final ExecutionOfOrdersMessage executionOfOrdersMessage = new ExecutionOfOrdersMessage();

    private final OrderCancellationMessage orderCancellationMessage = new OrderCancellationMessage();

    private final OrderChangeMessage orderChangeMessage = new OrderChangeMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 83L) {
            eventsSystemMessage.wrap(buffer, offset, end);
            return eventsSystemMessage;
        }
        if (messageType == 72L) {
            tradeCancellationMessage.wrap(buffer, offset, end);
            return tradeCancellationMessage;
        }
        if (messageType == 52L) {
            statusChangesMessage.wrap(buffer, offset, end);
            return statusChangesMessage;
        }
        if (messageType == 77L) {
            weightedAveragePriceSettlementPricesMessage.wrap(buffer, offset, end);
            return weightedAveragePriceSettlementPricesMessage;
        }
        if (messageType == 80L) {
            capitalTradesMessage.wrap(buffer, offset, end);
            return capitalTradesMessage;
        }
        if (messageType == 50L) {
            probableAllocationPriceMessage.wrap(buffer, offset, end);
            return probableAllocationPriceMessage;
        }
        if (messageType == 51L) {
            continuousAuctionsBeginningMessage.wrap(buffer, offset, end);
            return continuousAuctionsBeginningMessage;
        }
        if (messageType == 53L) {
            middlePriceExistingQuotesMessage.wrap(buffer, offset, end);
            return middlePriceExistingQuotesMessage;
        }
        if (messageType == 90L) {
            registryOperationsMessage.wrap(buffer, offset, end);
            return registryOperationsMessage;
        }
        if (messageType == 89L) {
            mutualFundTradesMessage.wrap(buffer, offset, end);
            return mutualFundTradesMessage;
        }
        if (messageType == 69L) {
            tradabilityMessage.wrap(buffer, offset, end);
            return tradabilityMessage;
        }
        if (messageType == 86L) {
            virtualTradesMessage.wrap(buffer, offset, end);
            return virtualTradesMessage;
        }
        if (messageType == 65L) {
            orderAdditionMessage.wrap(buffer, offset, end);
            return orderAdditionMessage;
        }
        if (messageType == 67L) {
            executionOfOrdersMessage.wrap(buffer, offset, end);
            return executionOfOrdersMessage;
        }
        if (messageType == 68L) {
            orderCancellationMessage.wrap(buffer, offset, end);
            return orderCancellationMessage;
        }
        if (messageType == 70L) {
            orderChangeMessage.wrap(buffer, offset, end);
            return orderChangeMessage;
        }
        return null;
    }
}
