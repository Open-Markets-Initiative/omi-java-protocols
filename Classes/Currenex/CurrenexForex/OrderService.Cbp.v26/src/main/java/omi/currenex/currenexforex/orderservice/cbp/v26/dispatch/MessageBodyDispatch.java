package omi.currenex.currenexforex.orderservice.cbp.v26.dispatch;

import java.util.Optional;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.GapFill;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Heartbeat;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfo;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfoRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logon;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logout;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderAck;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelReject;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCanceledOrExpired;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelAck;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFill;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFillCancel;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.ResendRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Trade;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.TradePending;
import omi.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Selects the message a Message Body branch holds by its Message Type.
 */
public final class MessageBodyDispatch {

    private MessageBodyDispatch() {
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
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'A') {
            message = new Logon();
        } else if (messageType == 'B') {
            message = new Logout();
        } else if (messageType == 'C') {
            message = new Heartbeat();
        } else if (messageType == 'E') {
            message = new InstrumentInfoRequest();
        } else if (messageType == 'D') {
            message = new InstrumentInfo();
        } else if (messageType == 'L') {
            message = new NewOrderRequest();
        } else if (messageType == 'M') {
            message = new NewOrderAck();
        } else if (messageType == 'N') {
            message = new OrderCancelRequest();
        } else if (messageType == 'O') {
            message = new OrderCancelReject();
        } else if (messageType == 'P') {
            message = new OrderReplaceOrCancelRequest();
        } else if (messageType == 'Q') {
            message = new OrderReplaceOrCancelAck();
        } else if (messageType == 'R') {
            message = new OrderCanceledOrExpired();
        } else if (messageType == 'T') {
            message = new Trade();
        } else if (messageType == 'U') {
            message = new PendingFill();
        } else if (messageType == 'V') {
            message = new PendingFillCancel();
        } else if (messageType == 't') {
            message = new TradePending();
        } else if (messageType == '2') {
            message = new ResendRequest();
        } else if (messageType == '4') {
            message = new GapFill();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
