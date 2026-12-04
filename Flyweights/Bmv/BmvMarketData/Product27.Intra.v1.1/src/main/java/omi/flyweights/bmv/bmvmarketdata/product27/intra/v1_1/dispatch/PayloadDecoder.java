package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.SystemEventsMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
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
        return null;
    }
}
