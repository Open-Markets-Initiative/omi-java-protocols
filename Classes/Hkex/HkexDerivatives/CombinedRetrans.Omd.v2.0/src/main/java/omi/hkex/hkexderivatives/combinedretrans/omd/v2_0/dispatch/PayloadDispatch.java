package omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.dispatch;

import java.util.Optional;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AddOrder;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AggregateImpliedOrder;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.AggregateOrderBookUpdateMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CalculatedOpeningPriceMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ClassDefinition;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CombinationDefinition;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CommodityAndClassStatus;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.CommodityDefinition;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.DeleteOrder;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.DisasterRecoverySignalMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ImpliedVolatilityMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.InstrumentDefinition;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.InstrumentStatus;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.Logon;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.LogonResponse;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.MarketAlertMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.MarketStatus;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ModifyOrder;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.OpenInterestMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.OrderbookClearMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.QuoteRequest;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RefreshComplete;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RetransmissionRequest;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.RetransmissionResponse;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.SequenceReset;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.ThmTrigger;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.Trade;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.TradeAmendmentMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.TradeStatisticsMessage;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.VcmEnd;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application.VcmTrigger;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Msg Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 330L) {
            message = new AddOrder();
        } else if (msgType == 337L) {
            message = new AggregateImpliedOrder();
        } else if (msgType == 353L) {
            message = new AggregateOrderBookUpdateMessage();
        } else if (msgType == 364L) {
            message = new CalculatedOpeningPriceMessage();
        } else if (msgType == 100L) {
            message = new SequenceReset();
        } else if (msgType == 105L) {
            message = new DisasterRecoverySignalMessage();
        } else if (msgType == 332L) {
            message = new DeleteOrder();
        } else if (msgType == 367L) {
            message = new ImpliedVolatilityMessage();
        } else if (msgType == 323L) {
            message = new MarketAlertMessage();
        } else if (msgType == 331L) {
            message = new ModifyOrder();
        } else if (msgType == 366L) {
            message = new OpenInterestMessage();
        } else if (msgType == 335L) {
            message = new OrderbookClearMessage();
        } else if (msgType == 336L) {
            message = new QuoteRequest();
        } else if (msgType == 301L) {
            message = new CommodityDefinition();
        } else if (msgType == 302L) {
            message = new ClassDefinition();
        } else if (msgType == 304L) {
            message = new InstrumentDefinition();
        } else if (msgType == 305L) {
            message = new CombinationDefinition();
        } else if (msgType == 203L) {
            message = new RefreshComplete();
        } else if (msgType == 101L) {
            message = new Logon();
        } else if (msgType == 102L) {
            message = new LogonResponse();
        } else if (msgType == 201L) {
            message = new RetransmissionRequest();
        } else if (msgType == 202L) {
            message = new RetransmissionResponse();
        } else if (msgType == 320L) {
            message = new MarketStatus();
        } else if (msgType == 321L) {
            message = new InstrumentStatus();
        } else if (msgType == 322L) {
            message = new CommodityAndClassStatus();
        } else if (msgType == 324L) {
            message = new VcmTrigger();
        } else if (msgType == 325L) {
            message = new VcmEnd();
        } else if (msgType == 326L) {
            message = new ThmTrigger();
        } else if (msgType == 350L) {
            message = new Trade();
        } else if (msgType == 356L) {
            message = new TradeAmendmentMessage();
        } else if (msgType == 360L) {
            message = new TradeStatisticsMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
