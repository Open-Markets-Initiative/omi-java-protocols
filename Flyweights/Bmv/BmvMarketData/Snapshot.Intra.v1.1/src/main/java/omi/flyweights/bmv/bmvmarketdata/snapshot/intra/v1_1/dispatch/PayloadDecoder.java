package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BenchmarkMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.BestOfferMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalMarketMultiplesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CapitalizationRulesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ClosingPriceOriginMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ContinuousAuctionsBeginningMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DepthMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DerivativesMarketTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.DollarBuySellMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.EventsSystemMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExecutionOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.GeneralIndicesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.InavMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.IndicesComponentsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LastQuoteMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.LoginResponseMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MiddlePriceExistingQuotesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpenInterestMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderAdditionMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.OrderChangeMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbableAllocationPriceMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.PublicOfferingsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RegistryOperationsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ReplayResponseMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.ShortSalesBalancesPerInstrumentMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotCompleteMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SnapshotResponseMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatisticsOfInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.StatusChangesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.SystemEventsMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradabilityMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.TradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.VirtualTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application.WeightedAveragePriceSettlementPricesMessage;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final ReplayResponseMessage replayResponseMessage = new ReplayResponseMessage();

    private final SnapshotResponseMessage snapshotResponseMessage = new SnapshotResponseMessage();

    private final SnapshotCompleteMessage snapshotCompleteMessage = new SnapshotCompleteMessage();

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

    private final DepthMessage depthMessage = new DepthMessage();

    private final BestOfferMessage bestOfferMessage = new BestOfferMessage();

    private final PublicOfferingsMessage publicOfferingsMessage = new PublicOfferingsMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final DerivativesMarketTradesMessage derivativesMarketTradesMessage = new DerivativesMarketTradesMessage();

    private final StatisticsOfInstrumentsMessage statisticsOfInstrumentsMessage = new StatisticsOfInstrumentsMessage();

    private final GeneralIndicesMessage generalIndicesMessage = new GeneralIndicesMessage();

    private final IndicesComponentsMessage indicesComponentsMessage = new IndicesComponentsMessage();

    private final InavMessage inavMessage = new InavMessage();

    private final DollarBuySellMessage dollarBuySellMessage = new DollarBuySellMessage();

    private final ShortSalesBalancesPerInstrumentMessage shortSalesBalancesPerInstrumentMessage = new ShortSalesBalancesPerInstrumentMessage();

    private final CapitalMarketMultiplesMessage capitalMarketMultiplesMessage = new CapitalMarketMultiplesMessage();

    private final BenchmarkMessage benchmarkMessage = new BenchmarkMessage();

    private final CapitalizationRulesMessage capitalizationRulesMessage = new CapitalizationRulesMessage();

    private final ClosingPriceOriginMessage closingPriceOriginMessage = new ClosingPriceOriginMessage();

    private final MutualFundsTradesMessage mutualFundsTradesMessage = new MutualFundsTradesMessage();

    private final OpeningOfContinuousAuctionsMessage openingOfContinuousAuctionsMessage = new OpeningOfContinuousAuctionsMessage();

    private final ExistenceOfBidsAtMidPriceMessage existenceOfBidsAtMidPriceMessage = new ExistenceOfBidsAtMidPriceMessage();

    private final CatalogueOfDebtAndMetalsInstrumentsMessage catalogueOfDebtAndMetalsInstrumentsMessage = new CatalogueOfDebtAndMetalsInstrumentsMessage();

    private final CatalogSentForInstrumentsBelongingToMutualFundsMessage catalogSentForInstrumentsBelongingToMutualFundsMessage = new CatalogSentForInstrumentsBelongingToMutualFundsMessage();

    private final WeightedAveragePriceMessage weightedAveragePriceMessage = new WeightedAveragePriceMessage();

    private final SystemEventsMessage systemEventsMessage = new SystemEventsMessage();

    private final ReferencePriceMessage referencePriceMessage = new ReferencePriceMessage();

    private final ChangesInStatusMessage changesInStatusMessage = new ChangesInStatusMessage();

    private final CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage = new CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage();

    private final CatalogSentForInstrumentsBelongingToCapitalTracsMessage catalogSentForInstrumentsBelongingToCapitalTracsMessage = new CatalogSentForInstrumentsBelongingToCapitalTracsMessage();

    private final ConsolidatedInavMessage consolidatedInavMessage = new ConsolidatedInavMessage();

    private final CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage = new CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage();

    private final ProbablePriceOfAllocationMessage probablePriceOfAllocationMessage = new ProbablePriceOfAllocationMessage();

    private final RelationBetweenBmvbivaInstrumentsMessage relationBetweenBmvbivaInstrumentsMessage = new RelationBetweenBmvbivaInstrumentsMessage();

    private final EquitiesMarketTradesMessage equitiesMarketTradesMessage = new EquitiesMarketTradesMessage();

    private final ConsolidatedTradeCancellationMessage consolidatedTradeCancellationMessage = new ConsolidatedTradeCancellationMessage();

    private final PricevolumeIndicatorMessage pricevolumeIndicatorMessage = new PricevolumeIndicatorMessage();

    private final ConsolidatedExecutionOfOrdersMessage consolidatedExecutionOfOrdersMessage = new ConsolidatedExecutionOfOrdersMessage();

    private final RegistrationOfOrderMessage registrationOfOrderMessage = new RegistrationOfOrderMessage();

    private final CancellationsOfOrdersMessage cancellationsOfOrdersMessage = new CancellationsOfOrdersMessage();

    private final LastQuoteMessage lastQuoteMessage = new LastQuoteMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 38L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 42L) {
            replayResponseMessage.wrap(buffer, offset, end);
            return replayResponseMessage;
        }
        if (messageType == 43L) {
            snapshotResponseMessage.wrap(buffer, offset, end);
            return snapshotResponseMessage;
        }
        if (messageType == 63L) {
            snapshotCompleteMessage.wrap(buffer, offset, end);
            return snapshotCompleteMessage;
        }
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
        if (messageType == 49L) {
            depthMessage.wrap(buffer, offset, end);
            return depthMessage;
        }
        if (messageType == 79L) {
            bestOfferMessage.wrap(buffer, offset, end);
            return bestOfferMessage;
        }
        if (messageType == 66L) {
            publicOfferingsMessage.wrap(buffer, offset, end);
            return publicOfferingsMessage;
        }
        if (messageType == 73L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (messageType == 81L) {
            derivativesMarketTradesMessage.wrap(buffer, offset, end);
            return derivativesMarketTradesMessage;
        }
        if (messageType == 82L) {
            statisticsOfInstrumentsMessage.wrap(buffer, offset, end);
            return statisticsOfInstrumentsMessage;
        }
        if (messageType == 85L) {
            generalIndicesMessage.wrap(buffer, offset, end);
            return generalIndicesMessage;
        }
        if (messageType == 87L) {
            indicesComponentsMessage.wrap(buffer, offset, end);
            return indicesComponentsMessage;
        }
        if (messageType == 71L) {
            inavMessage.wrap(buffer, offset, end);
            return inavMessage;
        }
        if (messageType == 114L) {
            dollarBuySellMessage.wrap(buffer, offset, end);
            return dollarBuySellMessage;
        }
        if (messageType == 115L) {
            shortSalesBalancesPerInstrumentMessage.wrap(buffer, offset, end);
            return shortSalesBalancesPerInstrumentMessage;
        }
        if (messageType == 116L) {
            capitalMarketMultiplesMessage.wrap(buffer, offset, end);
            return capitalMarketMultiplesMessage;
        }
        if (messageType == 120L) {
            benchmarkMessage.wrap(buffer, offset, end);
            return benchmarkMessage;
        }
        if (messageType == 122L) {
            capitalizationRulesMessage.wrap(buffer, offset, end);
            return capitalizationRulesMessage;
        }
        if (messageType == 126L) {
            closingPriceOriginMessage.wrap(buffer, offset, end);
            return closingPriceOriginMessage;
        }
        if (messageType == 40L) {
            mutualFundsTradesMessage.wrap(buffer, offset, end);
            return mutualFundsTradesMessage;
        }
        if (messageType == 41L) {
            openingOfContinuousAuctionsMessage.wrap(buffer, offset, end);
            return openingOfContinuousAuctionsMessage;
        }
        if (messageType == 44L) {
            existenceOfBidsAtMidPriceMessage.wrap(buffer, offset, end);
            return existenceOfBidsAtMidPriceMessage;
        }
        if (messageType == 46L) {
            catalogueOfDebtAndMetalsInstrumentsMessage.wrap(buffer, offset, end);
            return catalogueOfDebtAndMetalsInstrumentsMessage;
        }
        if (messageType == 48L) {
            catalogSentForInstrumentsBelongingToMutualFundsMessage.wrap(buffer, offset, end);
            return catalogSentForInstrumentsBelongingToMutualFundsMessage;
        }
        if (messageType == 54L) {
            weightedAveragePriceMessage.wrap(buffer, offset, end);
            return weightedAveragePriceMessage;
        }
        if (messageType == 55L) {
            systemEventsMessage.wrap(buffer, offset, end);
            return systemEventsMessage;
        }
        if (messageType == 56L) {
            referencePriceMessage.wrap(buffer, offset, end);
            return referencePriceMessage;
        }
        if (messageType == 57L) {
            changesInStatusMessage.wrap(buffer, offset, end);
            return changesInStatusMessage;
        }
        if (messageType == 84L) {
            catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage.wrap(buffer, offset, end);
            return catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
        }
        if (messageType == 91L) {
            catalogSentForInstrumentsBelongingToCapitalTracsMessage.wrap(buffer, offset, end);
            return catalogSentForInstrumentsBelongingToCapitalTracsMessage;
        }
        if (messageType == 93L) {
            consolidatedInavMessage.wrap(buffer, offset, end);
            return consolidatedInavMessage;
        }
        if (messageType == 104L) {
            catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage.wrap(buffer, offset, end);
            return catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
        }
        if (messageType == 105L) {
            probablePriceOfAllocationMessage.wrap(buffer, offset, end);
            return probablePriceOfAllocationMessage;
        }
        if (messageType == 106L) {
            relationBetweenBmvbivaInstrumentsMessage.wrap(buffer, offset, end);
            return relationBetweenBmvbivaInstrumentsMessage;
        }
        if (messageType == 112L) {
            equitiesMarketTradesMessage.wrap(buffer, offset, end);
            return equitiesMarketTradesMessage;
        }
        if (messageType == 113L) {
            consolidatedTradeCancellationMessage.wrap(buffer, offset, end);
            return consolidatedTradeCancellationMessage;
        }
        if (messageType == 92L) {
            pricevolumeIndicatorMessage.wrap(buffer, offset, end);
            return pricevolumeIndicatorMessage;
        }
        if (messageType == 107L) {
            consolidatedExecutionOfOrdersMessage.wrap(buffer, offset, end);
            return consolidatedExecutionOfOrdersMessage;
        }
        if (messageType == 110L) {
            registrationOfOrderMessage.wrap(buffer, offset, end);
            return registrationOfOrderMessage;
        }
        if (messageType == 117L) {
            cancellationsOfOrdersMessage.wrap(buffer, offset, end);
            return cancellationsOfOrdersMessage;
        }
        if (messageType == 109L) {
            lastQuoteMessage.wrap(buffer, offset, end);
            return lastQuoteMessage;
        }
        return null;
    }
}
