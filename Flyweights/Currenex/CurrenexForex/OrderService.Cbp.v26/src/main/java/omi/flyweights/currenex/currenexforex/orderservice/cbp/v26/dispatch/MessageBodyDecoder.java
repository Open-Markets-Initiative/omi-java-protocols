package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.dispatch;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.GapFill;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.Heartbeat;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfo;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfoRequest;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logon;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logout;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderAck;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderRequest;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelReject;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelRequest;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCanceledOrExpired;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelAck;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelRequest;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFill;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFillCancel;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.ResendRequest;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.Trade;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application.TradePending;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Body selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageBodyDecoder {

    private final Logon logon = new Logon();

    private final Logout logout = new Logout();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InstrumentInfoRequest instrumentInfoRequest = new InstrumentInfoRequest();

    private final InstrumentInfo instrumentInfo = new InstrumentInfo();

    private final NewOrderRequest newOrderRequest = new NewOrderRequest();

    private final NewOrderAck newOrderAck = new NewOrderAck();

    private final OrderCancelRequest orderCancelRequest = new OrderCancelRequest();

    private final OrderCancelReject orderCancelReject = new OrderCancelReject();

    private final OrderReplaceOrCancelRequest orderReplaceOrCancelRequest = new OrderReplaceOrCancelRequest();

    private final OrderReplaceOrCancelAck orderReplaceOrCancelAck = new OrderReplaceOrCancelAck();

    private final OrderCanceledOrExpired orderCanceledOrExpired = new OrderCanceledOrExpired();

    private final Trade trade = new Trade();

    private final PendingFill pendingFill = new PendingFill();

    private final PendingFillCancel pendingFillCancel = new PendingFillCancel();

    private final TradePending tradePending = new TradePending();

    private final ResendRequest resendRequest = new ResendRequest();

    private final GapFill gapFill = new GapFill();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageBodyDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                logon.wrap(buffer, offset, end);
                return logon;
            case 'B':
                logout.wrap(buffer, offset, end);
                return logout;
            case 'C':
                heartbeat.wrap(buffer, offset, end);
                return heartbeat;
            case 'E':
                instrumentInfoRequest.wrap(buffer, offset, end);
                return instrumentInfoRequest;
            case 'D':
                instrumentInfo.wrap(buffer, offset, end);
                return instrumentInfo;
            case 'L':
                newOrderRequest.wrap(buffer, offset, end);
                return newOrderRequest;
            case 'M':
                newOrderAck.wrap(buffer, offset, end);
                return newOrderAck;
            case 'N':
                orderCancelRequest.wrap(buffer, offset, end);
                return orderCancelRequest;
            case 'O':
                orderCancelReject.wrap(buffer, offset, end);
                return orderCancelReject;
            case 'P':
                orderReplaceOrCancelRequest.wrap(buffer, offset, end);
                return orderReplaceOrCancelRequest;
            case 'Q':
                orderReplaceOrCancelAck.wrap(buffer, offset, end);
                return orderReplaceOrCancelAck;
            case 'R':
                orderCanceledOrExpired.wrap(buffer, offset, end);
                return orderCanceledOrExpired;
            case 'T':
                trade.wrap(buffer, offset, end);
                return trade;
            case 'U':
                pendingFill.wrap(buffer, offset, end);
                return pendingFill;
            case 'V':
                pendingFillCancel.wrap(buffer, offset, end);
                return pendingFillCancel;
            case 't':
                tradePending.wrap(buffer, offset, end);
                return tradePending;
            case '2':
                resendRequest.wrap(buffer, offset, end);
                return resendRequest;
            case '4':
                gapFill.wrap(buffer, offset, end);
                return gapFill;
            default:
                return null;
        }
    }
}
