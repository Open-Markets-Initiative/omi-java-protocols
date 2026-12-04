package omi.bmv.bmvmarketdata.product40.intra.v1_1.dispatch;

import java.util.Optional;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.UnderlyingValueOnWarrantsCatalogMessage;
import omi.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;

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
        if (messageType == 25441L) {
            message = new CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage();
        } else if (messageType == 25442L) {
            message = new CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage();
        } else if (messageType == 25443L) {
            message = new CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage();
        } else if (messageType == 25444L) {
            message = new OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage();
        } else if (messageType == 25445L) {
            message = new CatalogSentForInstrumentsBelongingToCapitalTracsMessage();
        } else if (messageType == 25446L) {
            message = new CatalogSentForInstrumentsBelongingToMutualFundsMessage();
        } else if (messageType == 25447L) {
            message = new CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage();
        } else if (messageType == 25465L) {
            message = new UnderlyingValueOnWarrantsCatalogMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
