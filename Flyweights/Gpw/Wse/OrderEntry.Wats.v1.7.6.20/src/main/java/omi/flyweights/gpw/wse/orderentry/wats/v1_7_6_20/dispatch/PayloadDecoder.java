package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.dispatch;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.BidOfferUpdate;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.ConnectionClose;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Login;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.LoginResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommand;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommandResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAdd;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAddResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancel;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancelResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderExecute;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancel;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancelResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModify;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModifyResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Reject;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.RequestForExecution;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Test;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TestEvent;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeBust;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportResponse;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportSingle;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradingSessionStatus;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final Login login = new Login();

    private final LoginResponse loginResponse = new LoginResponse();

    private final ConnectionClose connectionClose = new ConnectionClose();

    private final Reject reject = new Reject();

    private final Test test = new Test();

    private final TestEvent testEvent = new TestEvent();

    private final TradingSessionStatus tradingSessionStatus = new TradingSessionStatus();

    private final OrderAdd orderAdd = new OrderAdd();

    private final OrderAddResponse orderAddResponse = new OrderAddResponse();

    private final OrderCancel orderCancel = new OrderCancel();

    private final OrderCancelResponse orderCancelResponse = new OrderCancelResponse();

    private final OrderModify orderModify = new OrderModify();

    private final OrderModifyResponse orderModifyResponse = new OrderModifyResponse();

    private final OrderMassCancel orderMassCancel = new OrderMassCancel();

    private final OrderMassCancelResponse orderMassCancelResponse = new OrderMassCancelResponse();

    private final OrderExecute orderExecute = new OrderExecute();

    private final MarketMakerCommand marketMakerCommand = new MarketMakerCommand();

    private final MarketMakerCommandResponse marketMakerCommandResponse = new MarketMakerCommandResponse();

    private final RequestForExecution requestForExecution = new RequestForExecution();

    private final BidOfferUpdate bidOfferUpdate = new BidOfferUpdate();

    private final TradeCaptureReportSingle tradeCaptureReportSingle = new TradeCaptureReportSingle();

    private final TradeCaptureReportResponse tradeCaptureReportResponse = new TradeCaptureReportResponse();

    private final TradeBust tradeBust = new TradeBust();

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
     * @throws omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 2L) {
            login.wrap(buffer, offset, end);
            return login;
        }
        if (messageType == 3L) {
            loginResponse.wrap(buffer, offset, end);
            return loginResponse;
        }
        if (messageType == 12L) {
            connectionClose.wrap(buffer, offset, end);
            return connectionClose;
        }
        if (messageType == 15L) {
            reject.wrap(buffer, offset, end);
            return reject;
        }
        if (messageType == 1L) {
            test.wrap(buffer, offset, end);
            return test;
        }
        if (messageType == 255L) {
            testEvent.wrap(buffer, offset, end);
            return testEvent;
        }
        if (messageType == 35L) {
            tradingSessionStatus.wrap(buffer, offset, end);
            return tradingSessionStatus;
        }
        if (messageType == 4L) {
            orderAdd.wrap(buffer, offset, end);
            return orderAdd;
        }
        if (messageType == 5L) {
            orderAddResponse.wrap(buffer, offset, end);
            return orderAddResponse;
        }
        if (messageType == 6L) {
            orderCancel.wrap(buffer, offset, end);
            return orderCancel;
        }
        if (messageType == 7L) {
            orderCancelResponse.wrap(buffer, offset, end);
            return orderCancelResponse;
        }
        if (messageType == 8L) {
            orderModify.wrap(buffer, offset, end);
            return orderModify;
        }
        if (messageType == 9L) {
            orderModifyResponse.wrap(buffer, offset, end);
            return orderModifyResponse;
        }
        if (messageType == 29L) {
            orderMassCancel.wrap(buffer, offset, end);
            return orderMassCancel;
        }
        if (messageType == 30L) {
            orderMassCancelResponse.wrap(buffer, offset, end);
            return orderMassCancelResponse;
        }
        if (messageType == 10L) {
            orderExecute.wrap(buffer, offset, end);
            return orderExecute;
        }
        if (messageType == 32L) {
            marketMakerCommand.wrap(buffer, offset, end);
            return marketMakerCommand;
        }
        if (messageType == 33L) {
            marketMakerCommandResponse.wrap(buffer, offset, end);
            return marketMakerCommandResponse;
        }
        if (messageType == 28L) {
            requestForExecution.wrap(buffer, offset, end);
            return requestForExecution;
        }
        if (messageType == 31L) {
            bidOfferUpdate.wrap(buffer, offset, end);
            return bidOfferUpdate;
        }
        if (messageType == 18L) {
            tradeCaptureReportSingle.wrap(buffer, offset, end);
            return tradeCaptureReportSingle;
        }
        if (messageType == 20L) {
            tradeCaptureReportResponse.wrap(buffer, offset, end);
            return tradeCaptureReportResponse;
        }
        if (messageType == 23L) {
            tradeBust.wrap(buffer, offset, end);
            return tradeBust;
        }
        return null;
    }
}
