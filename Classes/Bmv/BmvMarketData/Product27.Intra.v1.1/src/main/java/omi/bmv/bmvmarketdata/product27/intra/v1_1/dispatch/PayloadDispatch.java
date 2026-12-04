package omi.bmv.bmvmarketdata.product27.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CancellationsOfOrdersMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.CatalogueOfDebtAndMetalsInstrumentsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ChangesInStatusMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedExecutionOfOrdersMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedInavMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ConsolidatedTradeCancellationMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.EquitiesMarketTradesMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ExistenceOfBidsAtMidPriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.MutualFundsTradesMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.OpeningOfContinuousAuctionsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.PricevolumeIndicatorMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ProbablePriceOfAllocationMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.ReferencePriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RegistrationOfOrderMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.RelationBetweenBmvbivaInstrumentsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.SystemEventsMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.messages.application.WeightedAveragePriceMessage;
import omi.bmv.bmvmarketdata.product27.intra.v1_1.types.Message;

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
        if (messageType == 40L) {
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
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
