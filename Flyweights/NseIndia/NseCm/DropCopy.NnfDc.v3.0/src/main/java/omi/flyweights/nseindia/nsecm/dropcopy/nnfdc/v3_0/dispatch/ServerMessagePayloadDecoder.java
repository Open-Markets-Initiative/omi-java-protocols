package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.dispatch;

import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.BatchOrderCancelMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseOrderMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseTradeMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.DcSignonOutMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.FreezeToControlMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OnStopNotificationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderCancelConfirmationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderCancelRejectMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderConfirmationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderErrorMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderModConfirmationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.OrderModRejectMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.PriceConfirmationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.TradeCancelConfirmMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.TradeCancelRejectMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.TradeConfirmationMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.messages.application.TradeModifyConfirmMessage;
import omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerMessagePayloadDecoder {

    private final DcSignonOutMessage dcSignonOutMessage = new DcSignonOutMessage();

    private final DcErrorResponseTradeMessage dcErrorResponseTradeMessage = new DcErrorResponseTradeMessage();

    private final DcErrorResponseOrderMessage dcErrorResponseOrderMessage = new DcErrorResponseOrderMessage();

    private final TradeConfirmationMessage tradeConfirmationMessage = new TradeConfirmationMessage();

    private final TradeCancelConfirmMessage tradeCancelConfirmMessage = new TradeCancelConfirmMessage();

    private final TradeCancelRejectMessage tradeCancelRejectMessage = new TradeCancelRejectMessage();

    private final TradeModifyConfirmMessage tradeModifyConfirmMessage = new TradeModifyConfirmMessage();

    private final PriceConfirmationMessage priceConfirmationMessage = new PriceConfirmationMessage();

    private final OrderModRejectMessage orderModRejectMessage = new OrderModRejectMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderConfirmationMessage orderConfirmationMessage = new OrderConfirmationMessage();

    private final OrderModConfirmationMessage orderModConfirmationMessage = new OrderModConfirmationMessage();

    private final OrderCancelConfirmationMessage orderCancelConfirmationMessage = new OrderCancelConfirmationMessage();

    private final FreezeToControlMessage freezeToControlMessage = new FreezeToControlMessage();

    private final OnStopNotificationMessage onStopNotificationMessage = new OnStopNotificationMessage();

    private final OrderErrorMessage orderErrorMessage = new OrderErrorMessage();

    private final BatchOrderCancelMessage batchOrderCancelMessage = new BatchOrderCancelMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2501L) {
            dcSignonOutMessage.wrap(buffer, offset, end);
            return dcSignonOutMessage;
        }
        if (transactionCode == 8006L) {
            dcErrorResponseTradeMessage.wrap(buffer, offset, end);
            return dcErrorResponseTradeMessage;
        }
        if (transactionCode == 9006L) {
            dcErrorResponseOrderMessage.wrap(buffer, offset, end);
            return dcErrorResponseOrderMessage;
        }
        if (transactionCode == 2222L) {
            tradeConfirmationMessage.wrap(buffer, offset, end);
            return tradeConfirmationMessage;
        }
        if (transactionCode == 2282L) {
            tradeCancelConfirmMessage.wrap(buffer, offset, end);
            return tradeCancelConfirmMessage;
        }
        if (transactionCode == 2286L) {
            tradeCancelRejectMessage.wrap(buffer, offset, end);
            return tradeCancelRejectMessage;
        }
        if (transactionCode == 2287L) {
            tradeModifyConfirmMessage.wrap(buffer, offset, end);
            return tradeModifyConfirmMessage;
        }
        if (transactionCode == 2012L) {
            priceConfirmationMessage.wrap(buffer, offset, end);
            return priceConfirmationMessage;
        }
        if (transactionCode == 2042L) {
            orderModRejectMessage.wrap(buffer, offset, end);
            return orderModRejectMessage;
        }
        if (transactionCode == 2072L) {
            orderCancelRejectMessage.wrap(buffer, offset, end);
            return orderCancelRejectMessage;
        }
        if (transactionCode == 2073L) {
            orderConfirmationMessage.wrap(buffer, offset, end);
            return orderConfirmationMessage;
        }
        if (transactionCode == 2074L) {
            orderModConfirmationMessage.wrap(buffer, offset, end);
            return orderModConfirmationMessage;
        }
        if (transactionCode == 2075L) {
            orderCancelConfirmationMessage.wrap(buffer, offset, end);
            return orderCancelConfirmationMessage;
        }
        if (transactionCode == 2170L) {
            freezeToControlMessage.wrap(buffer, offset, end);
            return freezeToControlMessage;
        }
        if (transactionCode == 2212L) {
            onStopNotificationMessage.wrap(buffer, offset, end);
            return onStopNotificationMessage;
        }
        if (transactionCode == 2231L) {
            orderErrorMessage.wrap(buffer, offset, end);
            return orderErrorMessage;
        }
        if (transactionCode == 9002L) {
            batchOrderCancelMessage.wrap(buffer, offset, end);
            return batchOrderCancelMessage;
        }
        return null;
    }
}
