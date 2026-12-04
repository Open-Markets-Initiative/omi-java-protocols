package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.dispatch;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AddOrder;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AggregateImpliedOrder;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AggregateOrderBookUpdateMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CalculatedOpeningPriceMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ClassDefinition;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CombinationDefinition;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CommodityAndClassStatus;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CommodityDefinition;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.DeleteOrder;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.DisasterRecoverySignalMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ImpliedVolatilityMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.InstrumentDefinition;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.InstrumentStatus;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.Logon;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.LogonResponse;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.MarketStatus;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ModifyOrder;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.OpenInterestMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.OrderbookClearMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.QuoteRequest;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RefreshComplete;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RetransmissionRequest;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RetransmissionResponse;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.SequenceReset;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ThmTrigger;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.Trade;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.TradeAmendmentMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.TradeStatisticsMessage;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.VcmEnd;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.VcmTrigger;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AddOrder addOrder = new AddOrder();

    private final AggregateImpliedOrder aggregateImpliedOrder = new AggregateImpliedOrder();

    private final AggregateOrderBookUpdateMessage aggregateOrderBookUpdateMessage = new AggregateOrderBookUpdateMessage();

    private final CalculatedOpeningPriceMessage calculatedOpeningPriceMessage = new CalculatedOpeningPriceMessage();

    private final SequenceReset sequenceReset = new SequenceReset();

    private final DisasterRecoverySignalMessage disasterRecoverySignalMessage = new DisasterRecoverySignalMessage();

    private final DeleteOrder deleteOrder = new DeleteOrder();

    private final ImpliedVolatilityMessage impliedVolatilityMessage = new ImpliedVolatilityMessage();

    private final ModifyOrder modifyOrder = new ModifyOrder();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final OrderbookClearMessage orderbookClearMessage = new OrderbookClearMessage();

    private final QuoteRequest quoteRequest = new QuoteRequest();

    private final CommodityDefinition commodityDefinition = new CommodityDefinition();

    private final ClassDefinition classDefinition = new ClassDefinition();

    private final InstrumentDefinition instrumentDefinition = new InstrumentDefinition();

    private final CombinationDefinition combinationDefinition = new CombinationDefinition();

    private final RefreshComplete refreshComplete = new RefreshComplete();

    private final Logon logon = new Logon();

    private final LogonResponse logonResponse = new LogonResponse();

    private final RetransmissionRequest retransmissionRequest = new RetransmissionRequest();

    private final RetransmissionResponse retransmissionResponse = new RetransmissionResponse();

    private final MarketStatus marketStatus = new MarketStatus();

    private final InstrumentStatus instrumentStatus = new InstrumentStatus();

    private final CommodityAndClassStatus commodityAndClassStatus = new CommodityAndClassStatus();

    private final VcmTrigger vcmTrigger = new VcmTrigger();

    private final VcmEnd vcmEnd = new VcmEnd();

    private final ThmTrigger thmTrigger = new ThmTrigger();

    private final Trade trade = new Trade();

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
     * @throws omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 330L) {
            addOrder.wrap(buffer, offset, end);
            return addOrder;
        }
        if (msgType == 337L) {
            aggregateImpliedOrder.wrap(buffer, offset, end);
            return aggregateImpliedOrder;
        }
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
        if (msgType == 332L) {
            deleteOrder.wrap(buffer, offset, end);
            return deleteOrder;
        }
        if (msgType == 367L) {
            impliedVolatilityMessage.wrap(buffer, offset, end);
            return impliedVolatilityMessage;
        }
        if (msgType == 331L) {
            modifyOrder.wrap(buffer, offset, end);
            return modifyOrder;
        }
        if (msgType == 366L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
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
            commodityDefinition.wrap(buffer, offset, end);
            return commodityDefinition;
        }
        if (msgType == 302L) {
            classDefinition.wrap(buffer, offset, end);
            return classDefinition;
        }
        if (msgType == 304L) {
            instrumentDefinition.wrap(buffer, offset, end);
            return instrumentDefinition;
        }
        if (msgType == 305L) {
            combinationDefinition.wrap(buffer, offset, end);
            return combinationDefinition;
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
        if (msgType == 320L) {
            marketStatus.wrap(buffer, offset, end);
            return marketStatus;
        }
        if (msgType == 321L) {
            instrumentStatus.wrap(buffer, offset, end);
            return instrumentStatus;
        }
        if (msgType == 322L) {
            commodityAndClassStatus.wrap(buffer, offset, end);
            return commodityAndClassStatus;
        }
        if (msgType == 324L) {
            vcmTrigger.wrap(buffer, offset, end);
            return vcmTrigger;
        }
        if (msgType == 325L) {
            vcmEnd.wrap(buffer, offset, end);
            return vcmEnd;
        }
        if (msgType == 326L) {
            thmTrigger.wrap(buffer, offset, end);
            return thmTrigger;
        }
        if (msgType == 350L) {
            trade.wrap(buffer, offset, end);
            return trade;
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
