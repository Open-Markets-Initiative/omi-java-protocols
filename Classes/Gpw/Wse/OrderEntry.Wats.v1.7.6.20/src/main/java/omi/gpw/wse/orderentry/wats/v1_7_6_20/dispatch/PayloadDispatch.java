package omi.gpw.wse.orderentry.wats.v1_7_6_20.dispatch;

import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.BidOfferUpdate;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.ConnectionClose;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.GapFill;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Heartbeat;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Login;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.LoginResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Logout;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.LogoutResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommand;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommandResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MassQuote;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MassQuoteResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAdd;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAddResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancel;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancelResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderExecute;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancel;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancelResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModify;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModifyResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Reject;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.RequestForExecution;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Test;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TestEvent;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeBust;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportDual;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportSingle;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradingSessionStatus;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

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
        if (messageType == 2L) {
            message = new Login();
        } else if (messageType == 3L) {
            message = new LoginResponse();
        } else if (messageType == 11L) {
            message = new Logout();
        } else if (messageType == 14L) {
            message = new LogoutResponse();
        } else if (messageType == 12L) {
            message = new ConnectionClose();
        } else if (messageType == 13L) {
            message = new Heartbeat();
        } else if (messageType == 15L) {
            message = new Reject();
        } else if (messageType == 34L) {
            message = new GapFill();
        } else if (messageType == 1L) {
            message = new Test();
        } else if (messageType == 255L) {
            message = new TestEvent();
        } else if (messageType == 35L) {
            message = new TradingSessionStatus();
        } else if (messageType == 4L) {
            message = new OrderAdd();
        } else if (messageType == 5L) {
            message = new OrderAddResponse();
        } else if (messageType == 6L) {
            message = new OrderCancel();
        } else if (messageType == 7L) {
            message = new OrderCancelResponse();
        } else if (messageType == 8L) {
            message = new OrderModify();
        } else if (messageType == 9L) {
            message = new OrderModifyResponse();
        } else if (messageType == 29L) {
            message = new OrderMassCancel();
        } else if (messageType == 30L) {
            message = new OrderMassCancelResponse();
        } else if (messageType == 10L) {
            message = new OrderExecute();
        } else if (messageType == 24L) {
            message = new MassQuote();
        } else if (messageType == 25L) {
            message = new MassQuoteResponse();
        } else if (messageType == 32L) {
            message = new MarketMakerCommand();
        } else if (messageType == 33L) {
            message = new MarketMakerCommandResponse();
        } else if (messageType == 28L) {
            message = new RequestForExecution();
        } else if (messageType == 31L) {
            message = new BidOfferUpdate();
        } else if (messageType == 18L) {
            message = new TradeCaptureReportSingle();
        } else if (messageType == 19L) {
            message = new TradeCaptureReportDual();
        } else if (messageType == 20L) {
            message = new TradeCaptureReportResponse();
        } else if (messageType == 23L) {
            message = new TradeBust();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
