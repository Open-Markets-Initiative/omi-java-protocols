package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BenchmarkMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BestOfferMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalMarketMultiplesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalizationRulesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ClosingPriceOriginMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ContinuousAuctionsBeginningMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DepthMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DerivativesMarketTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DollarBuySellMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EventsSystemMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.GeneralIndicesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.InavMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.IndicesComponentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LastQuoteMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MiddlePriceExistingQuotesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpenInterestMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderAdditionMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderChangeMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbableAllocationPriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PublicOfferingsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ShortSalesBalancesPerInstrumentMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotCompleteMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotResponseMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatisticsOfInstrumentsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatusChangesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SystemEventsMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradabilityMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.VirtualTradesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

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
        if (messageType == 38L) {
            message = new LoginResponseMessage();
        } else if (messageType == 42L) {
            message = new ReplayResponseMessage();
        } else if (messageType == 43L) {
            message = new SnapshotResponseMessage();
        } else if (messageType == 63L) {
            message = new SnapshotCompleteMessage();
        } else if (messageType == 83L) {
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
        } else if (messageType == 49L) {
            message = new DepthMessage();
        } else if (messageType == 79L) {
            message = new BestOfferMessage();
        } else if (messageType == 66L) {
            message = new PublicOfferingsMessage();
        } else if (messageType == 73L) {
            message = new OpenInterestMessage();
        } else if (messageType == 81L) {
            message = new DerivativesMarketTradesMessage();
        } else if (messageType == 82L) {
            message = new StatisticsOfInstrumentsMessage();
        } else if (messageType == 85L) {
            message = new GeneralIndicesMessage();
        } else if (messageType == 87L) {
            message = new IndicesComponentsMessage();
        } else if (messageType == 71L) {
            message = new InavMessage();
        } else if (messageType == 114L) {
            message = new DollarBuySellMessage();
        } else if (messageType == 115L) {
            message = new ShortSalesBalancesPerInstrumentMessage();
        } else if (messageType == 116L) {
            message = new CapitalMarketMultiplesMessage();
        } else if (messageType == 120L) {
            message = new BenchmarkMessage();
        } else if (messageType == 122L) {
            message = new CapitalizationRulesMessage();
        } else if (messageType == 126L) {
            message = new ClosingPriceOriginMessage();
        } else if (messageType == 40L) {
            message = new MutualFundsTradesMessage();
        } else if (messageType == 41L) {
            message = new OpeningOfContinuousAuctionsMessage();
        } else if (messageType == 44L) {
            message = new ExistenceOfBidsAtMidPriceMessage();
        } else if (messageType == 46L) {
            message = new CatalogueOfDebtAndMetalsInstrumentsMessage();
        } else if (messageType == 48L) {
            message = new CatalogSentForInstrumentsBelongingToMutualFundsMessage();
        } else if (messageType == 54L) {
            message = new WeightedAveragePriceMessage();
        } else if (messageType == 55L) {
            message = new SystemEventsMessage();
        } else if (messageType == 56L) {
            message = new ReferencePriceMessage();
        } else if (messageType == 57L) {
            message = new ChangesInStatusMessage();
        } else if (messageType == 84L) {
            message = new CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage();
        } else if (messageType == 91L) {
            message = new CatalogSentForInstrumentsBelongingToCapitalTracsMessage();
        } else if (messageType == 93L) {
            message = new ConsolidatedInavMessage();
        } else if (messageType == 104L) {
            message = new CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage();
        } else if (messageType == 105L) {
            message = new ProbablePriceOfAllocationMessage();
        } else if (messageType == 106L) {
            message = new RelationBetweenBmvbivaInstrumentsMessage();
        } else if (messageType == 112L) {
            message = new EquitiesMarketTradesMessage();
        } else if (messageType == 113L) {
            message = new ConsolidatedTradeCancellationMessage();
        } else if (messageType == 92L) {
            message = new PricevolumeIndicatorMessage();
        } else if (messageType == 107L) {
            message = new ConsolidatedExecutionOfOrdersMessage();
        } else if (messageType == 110L) {
            message = new RegistrationOfOrderMessage();
        } else if (messageType == 117L) {
            message = new CancellationsOfOrdersMessage();
        } else if (messageType == 109L) {
            message = new LastQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
