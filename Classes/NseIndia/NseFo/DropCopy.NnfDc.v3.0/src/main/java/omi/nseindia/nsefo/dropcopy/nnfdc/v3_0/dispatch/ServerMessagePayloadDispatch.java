package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.BatchOrderCancelMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.BatchSpreadCxlOutMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseOrderMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseTradeMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignOffMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignonOutMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.FreezeToControlMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.GiveupAppConfirmMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.GiveupRejConfirmMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OnStopNotificationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderCancelConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderCancelRejectMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderErrorMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderModConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderModRejectMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.PriceConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderCxlConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderCxlRejectedMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderModConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderModRejectMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderRejectedMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderCxlConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderErrorMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeCancelConfirmMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeCancelRejectMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeModifyConfirmMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeModifyRejectedMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderCxlConfirmationMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderErrorMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.session.GrSecureUserRegistrationResponseMessage;
import omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: GrResponseMessage.</p>
 */
public final class ServerMessagePayloadDispatch {

    private ServerMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Transaction Code selects.
     *
     * @param transactionCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long transactionCode, byte[] data, int offset, int end) {
        Message message;
        if (transactionCode == 23009L) {
            message = new GrSecureUserRegistrationResponseMessage();
        } else if (transactionCode == 2501L) {
            message = new DcSignonOutMessage();
        } else if (transactionCode == 2320L) {
            message = new DcSignOffMessage();
        } else if (transactionCode == 8006L) {
            message = new DcErrorResponseTradeMessage();
        } else if (transactionCode == 9006L) {
            message = new DcErrorResponseOrderMessage();
        } else if (transactionCode == 2222L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2282L) {
            message = new TradeCancelConfirmMessage();
        } else if (transactionCode == 2286L) {
            message = new TradeCancelRejectMessage();
        } else if (transactionCode == 2287L) {
            message = new TradeModifyConfirmMessage();
        } else if (transactionCode == 2288L) {
            message = new TradeModifyRejectedMessage();
        } else if (transactionCode == 4506L) {
            message = new GiveupAppConfirmMessage();
        } else if (transactionCode == 4507L) {
            message = new GiveupRejConfirmMessage();
        } else if (transactionCode == 2012L) {
            message = new PriceConfirmationMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderModRejectMessage();
        } else if (transactionCode == 2072L) {
            message = new OrderCancelRejectMessage();
        } else if (transactionCode == 2073L) {
            message = new OrderConfirmationMessage();
        } else if (transactionCode == 2074L) {
            message = new OrderModConfirmationMessage();
        } else if (transactionCode == 2075L) {
            message = new OrderCancelConfirmationMessage();
        } else if (transactionCode == 2170L) {
            message = new FreezeToControlMessage();
        } else if (transactionCode == 2212L) {
            message = new OnStopNotificationMessage();
        } else if (transactionCode == 2231L) {
            message = new OrderErrorMessage();
        } else if (transactionCode == 9002L) {
            message = new BatchOrderCancelMessage();
        } else if (transactionCode == 2124L) {
            message = new SpOrderConfirmationMessage();
        } else if (transactionCode == 2125L) {
            message = new TwolOrderConfirmationMessage();
        } else if (transactionCode == 2126L) {
            message = new ThrlOrderConfirmationMessage();
        } else if (transactionCode == 2127L) {
            message = new SpOrderCxlRejectedMessage();
        } else if (transactionCode == 2130L) {
            message = new SpOrderCxlConfirmationMessage();
        } else if (transactionCode == 2131L) {
            message = new TwolOrderCxlConfirmationMessage();
        } else if (transactionCode == 2132L) {
            message = new ThrlOrderCxlConfirmationMessage();
        } else if (transactionCode == 2133L) {
            message = new SpOrderModRejectMessage();
        } else if (transactionCode == 2136L) {
            message = new SpOrderModConfirmationMessage();
        } else if (transactionCode == 2154L) {
            message = new SpOrderRejectedMessage();
        } else if (transactionCode == 2155L) {
            message = new TwolOrderErrorMessage();
        } else if (transactionCode == 2156L) {
            message = new ThrlOrderErrorMessage();
        } else if (transactionCode == 9004L) {
            message = new BatchSpreadCxlOutMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
