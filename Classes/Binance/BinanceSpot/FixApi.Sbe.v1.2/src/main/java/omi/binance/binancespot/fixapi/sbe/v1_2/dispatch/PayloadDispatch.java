package omi.binance.binancespot.fixapi.sbe.v1_2.dispatch;

import java.util.Optional;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.ExecutionReportAckMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.HeartbeatMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.InstrumentListRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitQueryMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitResponseMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonAckMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogoutMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalBookTickerMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalDepthMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalTradeMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataRequestRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataSnapshotMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewOrderSingleMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewsMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendKeepPriorityRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestAndNewOrderSingleMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.RejectMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.messages.application.TestRequestMessage;
import omi.binance.binancespot.fixapi.sbe.v1_2.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: ExecutionReportMessage, NewOrderListMessage, ListStatusMessage, InstrumentListMessage, MarketDataRequestMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 20001L) {
            message = new HeartbeatMessage();
        } else if (templateId == 20002L) {
            message = new TestRequestMessage();
        } else if (templateId == 20003L) {
            message = new RejectMessage();
        } else if (templateId == 20004L) {
            message = new LogoutMessage();
        } else if (templateId == 198L) {
            message = new ExecutionReportAckMessage();
        } else if (templateId == 96L) {
            message = new OrderCancelRejectMessage();
        } else if (templateId == 97L) {
            message = new OrderCancelRequestAndNewOrderSingleMessage();
        } else if (templateId == 20008L) {
            message = new LogonMessage();
        } else if (templateId == 20009L) {
            message = new LogonAckMessage();
        } else if (templateId == 99L) {
            message = new NewOrderSingleMessage();
        } else if (templateId == 101L) {
            message = new OrderCancelRequestMessage();
        } else if (templateId == 103L) {
            message = new OrderMassCancelRequestMessage();
        } else if (templateId == 104L) {
            message = new OrderMassCancelReportMessage();
        } else if (templateId == 105L) {
            message = new OrderAmendKeepPriorityRequestMessage();
        } else if (templateId == 106L) {
            message = new OrderAmendRejectMessage();
        } else if (templateId == 120L) {
            message = new LimitQueryMessage();
        } else if (templateId == 121L) {
            message = new LimitResponseMessage();
        } else if (templateId == 200L) {
            message = new InstrumentListRequestMessage();
        } else if (templateId == 203L) {
            message = new MarketDataRequestRejectMessage();
        } else if (templateId == 204L) {
            message = new MarketDataSnapshotMessage();
        } else if (templateId == 205L) {
            message = new MarketDataIncrementalTradeMessage();
        } else if (templateId == 206L) {
            message = new MarketDataIncrementalBookTickerMessage();
        } else if (templateId == 207L) {
            message = new MarketDataIncrementalDepthMessage();
        } else if (templateId == 20100L) {
            message = new NewsMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
