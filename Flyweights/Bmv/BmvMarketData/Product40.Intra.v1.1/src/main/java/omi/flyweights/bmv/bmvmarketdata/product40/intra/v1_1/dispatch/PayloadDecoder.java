package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.dispatch;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToCapitalTracsMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToMutualFundsMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application.UnderlyingValueOnWarrantsCatalogMessage;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage = new CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage();

    private final CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage catalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage = new CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage();

    private final CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage = new CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage();

    private final OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage optionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage = new OptionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage();

    private final CatalogSentForInstrumentsBelongingToCapitalTracsMessage catalogSentForInstrumentsBelongingToCapitalTracsMessage = new CatalogSentForInstrumentsBelongingToCapitalTracsMessage();

    private final CatalogSentForInstrumentsBelongingToMutualFundsMessage catalogSentForInstrumentsBelongingToMutualFundsMessage = new CatalogSentForInstrumentsBelongingToMutualFundsMessage();

    private final CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage catalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage = new CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage();

    private final UnderlyingValueOnWarrantsCatalogMessage underlyingValueOnWarrantsCatalogMessage = new UnderlyingValueOnWarrantsCatalogMessage();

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
     * @throws omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 25441L) {
            catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage.wrap(buffer, offset, end);
            return catalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage;
        }
        if (messageType == 25442L) {
            catalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage.wrap(buffer, offset, end);
            return catalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage;
        }
        if (messageType == 25443L) {
            catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage.wrap(buffer, offset, end);
            return catalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage;
        }
        if (messageType == 25444L) {
            optionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage.wrap(buffer, offset, end);
            return optionsFuturesAndSwapsDerivativesMarketInstrumentsCatalogMessage;
        }
        if (messageType == 25445L) {
            catalogSentForInstrumentsBelongingToCapitalTracsMessage.wrap(buffer, offset, end);
            return catalogSentForInstrumentsBelongingToCapitalTracsMessage;
        }
        if (messageType == 25446L) {
            catalogSentForInstrumentsBelongingToMutualFundsMessage.wrap(buffer, offset, end);
            return catalogSentForInstrumentsBelongingToMutualFundsMessage;
        }
        if (messageType == 25447L) {
            catalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage.wrap(buffer, offset, end);
            return catalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage;
        }
        if (messageType == 25465L) {
            underlyingValueOnWarrantsCatalogMessage.wrap(buffer, offset, end);
            return underlyingValueOnWarrantsCatalogMessage;
        }
        return null;
    }
}
