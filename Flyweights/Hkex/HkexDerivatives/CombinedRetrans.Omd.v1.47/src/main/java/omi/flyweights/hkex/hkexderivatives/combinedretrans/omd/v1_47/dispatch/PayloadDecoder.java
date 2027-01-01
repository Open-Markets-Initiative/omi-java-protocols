package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.dispatch;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.AddOrderMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.AggregateOrderBookUpdateMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.CalculatedOpeningPriceMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.ClassDefinitionMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.CombinationDefinitionMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.CommodityDefinitionMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.CommodityStatusMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.DeleteOrderMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.ImpliedVolatilityMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.Logon;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.LogonResponse;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.MarketStatusMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.ModifyOrderMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.OpenInterestMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.OrderbookClearMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.QuoteRequest;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.RefreshComplete;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.RetransmissionRequest;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.RetransmissionResponse;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.SequenceReset;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.SeriesDefinitionBaseMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.SeriesDefinitionExtendedMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.SeriesStatisticsMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.SeriesStatusMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.TradeAmendmentMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.TradeMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application.TradeStatisticsMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AggregateOrderBookUpdateMessage aggregateOrderBookUpdateMessage = new AggregateOrderBookUpdateMessage();

    private final CalculatedOpeningPriceMessage calculatedOpeningPriceMessage = new CalculatedOpeningPriceMessage();

    private final SequenceReset sequenceReset = new SequenceReset();

    private final DisasterRecoverySignalMessage disasterRecoverySignalMessage = new DisasterRecoverySignalMessage();

    private final ImpliedVolatilityMessage impliedVolatilityMessage = new ImpliedVolatilityMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final OrderbookClearMessage orderbookClearMessage = new OrderbookClearMessage();

    private final QuoteRequest quoteRequest = new QuoteRequest();

    private final CommodityDefinitionMessage commodityDefinitionMessage = new CommodityDefinitionMessage();

    private final ClassDefinitionMessage classDefinitionMessage = new ClassDefinitionMessage();

    private final SeriesDefinitionBaseMessage seriesDefinitionBaseMessage = new SeriesDefinitionBaseMessage();

    private final SeriesDefinitionExtendedMessage seriesDefinitionExtendedMessage = new SeriesDefinitionExtendedMessage();

    private final CombinationDefinitionMessage combinationDefinitionMessage = new CombinationDefinitionMessage();

    private final RefreshComplete refreshComplete = new RefreshComplete();

    private final Logon logon = new Logon();

    private final LogonResponse logonResponse = new LogonResponse();

    private final RetransmissionRequest retransmissionRequest = new RetransmissionRequest();

    private final RetransmissionResponse retransmissionResponse = new RetransmissionResponse();

    private final SeriesStatisticsMessage seriesStatisticsMessage = new SeriesStatisticsMessage();

    private final MarketStatusMessage marketStatusMessage = new MarketStatusMessage();

    private final SeriesStatusMessage seriesStatusMessage = new SeriesStatusMessage();

    private final CommodityStatusMessage commodityStatusMessage = new CommodityStatusMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeAmendmentMessage tradeAmendmentMessage = new TradeAmendmentMessage();

    private final TradeStatisticsMessage tradeStatisticsMessage = new TradeStatisticsMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 353L) {
            aggregateOrderBookUpdateMessage.wrap(buffer, offset, end);
            return aggregateOrderBookUpdateMessage;
        }
        if (msgType == 364L) {
            calculatedOpeningPriceMessage.wrap(buffer, offset, end);
            return calculatedOpeningPriceMessage;
        }
        if (msgType == 100L) {
            sequenceReset.wrap(buffer, offset, end);
            return sequenceReset;
        }
        if (msgType == 105L) {
            disasterRecoverySignalMessage.wrap(buffer, offset, end);
            return disasterRecoverySignalMessage;
        }
        if (msgType == 367L) {
            impliedVolatilityMessage.wrap(buffer, offset, end);
            return impliedVolatilityMessage;
        }
        if (msgType == 366L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (msgType == 330L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (msgType == 331L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (msgType == 332L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (msgType == 335L) {
            orderbookClearMessage.wrap(buffer, offset, end);
            return orderbookClearMessage;
        }
        if (msgType == 336L) {
            quoteRequest.wrap(buffer, offset, end);
            return quoteRequest;
        }
        if (msgType == 301L) {
            commodityDefinitionMessage.wrap(buffer, offset, end);
            return commodityDefinitionMessage;
        }
        if (msgType == 302L) {
            classDefinitionMessage.wrap(buffer, offset, end);
            return classDefinitionMessage;
        }
        if (msgType == 303L) {
            seriesDefinitionBaseMessage.wrap(buffer, offset, end);
            return seriesDefinitionBaseMessage;
        }
        if (msgType == 304L) {
            seriesDefinitionExtendedMessage.wrap(buffer, offset, end);
            return seriesDefinitionExtendedMessage;
        }
        if (msgType == 305L) {
            combinationDefinitionMessage.wrap(buffer, offset, end);
            return combinationDefinitionMessage;
        }
        if (msgType == 203L) {
            refreshComplete.wrap(buffer, offset, end);
            return refreshComplete;
        }
        if (msgType == 101L) {
            logon.wrap(buffer, offset, end);
            return logon;
        }
        if (msgType == 102L) {
            logonResponse.wrap(buffer, offset, end);
            return logonResponse;
        }
        if (msgType == 201L) {
            retransmissionRequest.wrap(buffer, offset, end);
            return retransmissionRequest;
        }
        if (msgType == 202L) {
            retransmissionResponse.wrap(buffer, offset, end);
            return retransmissionResponse;
        }
        if (msgType == 363L) {
            seriesStatisticsMessage.wrap(buffer, offset, end);
            return seriesStatisticsMessage;
        }
        if (msgType == 320L) {
            marketStatusMessage.wrap(buffer, offset, end);
            return marketStatusMessage;
        }
        if (msgType == 321L) {
            seriesStatusMessage.wrap(buffer, offset, end);
            return seriesStatusMessage;
        }
        if (msgType == 322L) {
            commodityStatusMessage.wrap(buffer, offset, end);
            return commodityStatusMessage;
        }
        if (msgType == 350L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (msgType == 356L) {
            tradeAmendmentMessage.wrap(buffer, offset, end);
            return tradeAmendmentMessage;
        }
        if (msgType == 360L) {
            tradeStatisticsMessage.wrap(buffer, offset, end);
            return tradeStatisticsMessage;
        }
        return null;
    }
}
