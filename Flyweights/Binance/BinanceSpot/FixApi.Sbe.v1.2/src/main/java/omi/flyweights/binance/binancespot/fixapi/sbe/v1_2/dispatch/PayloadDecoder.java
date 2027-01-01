package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.dispatch;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.ExecutionReportAckMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.HeartbeatMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.InstrumentListRequestMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitQueryMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.LimitResponseMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonAckMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogonMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.LogoutMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalBookTickerMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataIncrementalDepthMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataRequestRejectMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.MarketDataSnapshotMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewOrderSingleMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.NewsMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendKeepPriorityRequestMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderAmendRejectMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRejectMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestAndNewOrderSingleMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderCancelRequestMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.RejectMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application.TestRequestMessage;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final TestRequestMessage testRequestMessage = new TestRequestMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final ExecutionReportAckMessage executionReportAckMessage = new ExecutionReportAckMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderCancelRequestAndNewOrderSingleMessage orderCancelRequestAndNewOrderSingleMessage = new OrderCancelRequestAndNewOrderSingleMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonAckMessage logonAckMessage = new LogonAckMessage();

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final OrderMassCancelRequestMessage orderMassCancelRequestMessage = new OrderMassCancelRequestMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

    private final OrderAmendKeepPriorityRequestMessage orderAmendKeepPriorityRequestMessage = new OrderAmendKeepPriorityRequestMessage();

    private final OrderAmendRejectMessage orderAmendRejectMessage = new OrderAmendRejectMessage();

    private final LimitQueryMessage limitQueryMessage = new LimitQueryMessage();

    private final LimitResponseMessage limitResponseMessage = new LimitResponseMessage();

    private final InstrumentListRequestMessage instrumentListRequestMessage = new InstrumentListRequestMessage();

    private final MarketDataRequestRejectMessage marketDataRequestRejectMessage = new MarketDataRequestRejectMessage();

    private final MarketDataSnapshotMessage marketDataSnapshotMessage = new MarketDataSnapshotMessage();

    private final MarketDataIncrementalBookTickerMessage marketDataIncrementalBookTickerMessage = new MarketDataIncrementalBookTickerMessage();

    private final MarketDataIncrementalDepthMessage marketDataIncrementalDepthMessage = new MarketDataIncrementalDepthMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 20001L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 20002L) {
            testRequestMessage.wrap(buffer, offset, end);
            return testRequestMessage;
        }
        if (templateId == 20003L) {
            rejectMessage.wrap(buffer, offset, end);
            return rejectMessage;
        }
        if (templateId == 20004L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (templateId == 198L) {
            executionReportAckMessage.wrap(buffer, offset, end);
            return executionReportAckMessage;
        }
        if (templateId == 96L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (templateId == 97L) {
            orderCancelRequestAndNewOrderSingleMessage.wrap(buffer, offset, end);
            return orderCancelRequestAndNewOrderSingleMessage;
        }
        if (templateId == 20008L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (templateId == 20009L) {
            logonAckMessage.wrap(buffer, offset, end);
            return logonAckMessage;
        }
        if (templateId == 99L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 101L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 103L) {
            orderMassCancelRequestMessage.wrap(buffer, offset, end);
            return orderMassCancelRequestMessage;
        }
        if (templateId == 104L) {
            orderMassCancelReportMessage.wrap(buffer, offset, end);
            return orderMassCancelReportMessage;
        }
        if (templateId == 105L) {
            orderAmendKeepPriorityRequestMessage.wrap(buffer, offset, end);
            return orderAmendKeepPriorityRequestMessage;
        }
        if (templateId == 106L) {
            orderAmendRejectMessage.wrap(buffer, offset, end);
            return orderAmendRejectMessage;
        }
        if (templateId == 120L) {
            limitQueryMessage.wrap(buffer, offset, end);
            return limitQueryMessage;
        }
        if (templateId == 121L) {
            limitResponseMessage.wrap(buffer, offset, end);
            return limitResponseMessage;
        }
        if (templateId == 200L) {
            instrumentListRequestMessage.wrap(buffer, offset, end);
            return instrumentListRequestMessage;
        }
        if (templateId == 203L) {
            marketDataRequestRejectMessage.wrap(buffer, offset, end);
            return marketDataRequestRejectMessage;
        }
        if (templateId == 204L) {
            marketDataSnapshotMessage.wrap(buffer, offset, end);
            return marketDataSnapshotMessage;
        }
        if (templateId == 206L) {
            marketDataIncrementalBookTickerMessage.wrap(buffer, offset, end);
            return marketDataIncrementalBookTickerMessage;
        }
        if (templateId == 207L) {
            marketDataIncrementalDepthMessage.wrap(buffer, offset, end);
            return marketDataIncrementalDepthMessage;
        }
        if (templateId == 20100L) {
            newsMessage.wrap(buffer, offset, end);
            return newsMessage;
        }
        return null;
    }
}
