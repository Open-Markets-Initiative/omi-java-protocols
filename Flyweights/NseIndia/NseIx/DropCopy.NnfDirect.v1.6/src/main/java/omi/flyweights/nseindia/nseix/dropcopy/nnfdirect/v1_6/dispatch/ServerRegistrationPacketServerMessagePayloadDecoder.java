package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.dispatch;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchOrderCancelMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BoardLotOutMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.FreezeToControlMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupAppConfirmTmMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupRejConfirmTmMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NetOrderErrorMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTradeConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelOutMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderErrorMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModOutMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SignOnOutMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelConfirmMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeConfirmationMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyConfirmMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyRejectMessage;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final SignOnOutMessage signOnOutMessage = new SignOnOutMessage();

    private final TradeConfirmationMessage tradeConfirmationMessage = new TradeConfirmationMessage();

    private final TradeModifyConfirmMessage tradeModifyConfirmMessage = new TradeModifyConfirmMessage();

    private final TradeModifyRejectMessage tradeModifyRejectMessage = new TradeModifyRejectMessage();

    private final TradeCancelConfirmMessage tradeCancelConfirmMessage = new TradeCancelConfirmMessage();

    private final TradeCancelRejectMessage tradeCancelRejectMessage = new TradeCancelRejectMessage();

    private final NltTradeConfirmationMessage nltTradeConfirmationMessage = new NltTradeConfirmationMessage();

    private final NltTrdModConfirmationMessage nltTrdModConfirmationMessage = new NltTrdModConfirmationMessage();

    private final NltTrdModRejectMessage nltTrdModRejectMessage = new NltTrdModRejectMessage();

    private final NltTrdCxlConfirmationMessage nltTrdCxlConfirmationMessage = new NltTrdCxlConfirmationMessage();

    private final NltTrdCxlRejectMessage nltTrdCxlRejectMessage = new NltTrdCxlRejectMessage();

    private final GiveupAppConfirmTmMessage giveupAppConfirmTmMessage = new GiveupAppConfirmTmMessage();

    private final GiveupRejConfirmTmMessage giveupRejConfirmTmMessage = new GiveupRejConfirmTmMessage();

    private final BoardLotOutMessage boardLotOutMessage = new BoardLotOutMessage();

    private final OrderModOutMessage orderModOutMessage = new OrderModOutMessage();

    private final OrderModRejectMessage orderModRejectMessage = new OrderModRejectMessage();

    private final OrderCancelOutMessage orderCancelOutMessage = new OrderCancelOutMessage();

    private final OrderCancelRejectMessage orderCancelRejectMessage = new OrderCancelRejectMessage();

    private final OrderConfirmationMessage orderConfirmationMessage = new OrderConfirmationMessage();

    private final OrderModConfirmationMessage orderModConfirmationMessage = new OrderModConfirmationMessage();

    private final OrderCancelConfirmationMessage orderCancelConfirmationMessage = new OrderCancelConfirmationMessage();

    private final FreezeToControlMessage freezeToControlMessage = new FreezeToControlMessage();

    private final OrderErrorMessage orderErrorMessage = new OrderErrorMessage();

    private final BatchOrderCancelMessage batchOrderCancelMessage = new BatchOrderCancelMessage();

    private final NetOrderErrorMessage netOrderErrorMessage = new NetOrderErrorMessage();

    private final NltConfirmationMessage nltConfirmationMessage = new NltConfirmationMessage();

    private final NltModConfirmationMessage nltModConfirmationMessage = new NltModConfirmationMessage();

    private final NltCxlConfirmationMessage nltCxlConfirmationMessage = new NltCxlConfirmationMessage();

    private final NltModRejectMessage nltModRejectMessage = new NltModRejectMessage();

    private final NltCxlRejectMessage nltCxlRejectMessage = new NltCxlRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerRegistrationPacketServerMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2301L) {
            signOnOutMessage.wrap(buffer, offset, end);
            return signOnOutMessage;
        }
        if (transactionCode == 2222L) {
            tradeConfirmationMessage.wrap(buffer, offset, end);
            return tradeConfirmationMessage;
        }
        if (transactionCode == 2287L) {
            tradeModifyConfirmMessage.wrap(buffer, offset, end);
            return tradeModifyConfirmMessage;
        }
        if (transactionCode == 2288L) {
            tradeModifyRejectMessage.wrap(buffer, offset, end);
            return tradeModifyRejectMessage;
        }
        if (transactionCode == 2282L) {
            tradeCancelConfirmMessage.wrap(buffer, offset, end);
            return tradeCancelConfirmMessage;
        }
        if (transactionCode == 2286L) {
            tradeCancelRejectMessage.wrap(buffer, offset, end);
            return tradeCancelRejectMessage;
        }
        if (transactionCode == 2090L) {
            nltTradeConfirmationMessage.wrap(buffer, offset, end);
            return nltTradeConfirmationMessage;
        }
        if (transactionCode == 5449L) {
            nltTrdModConfirmationMessage.wrap(buffer, offset, end);
            return nltTrdModConfirmationMessage;
        }
        if (transactionCode == 5450L) {
            nltTrdModRejectMessage.wrap(buffer, offset, end);
            return nltTrdModRejectMessage;
        }
        if (transactionCode == 5452L) {
            nltTrdCxlConfirmationMessage.wrap(buffer, offset, end);
            return nltTrdCxlConfirmationMessage;
        }
        if (transactionCode == 5453L) {
            nltTrdCxlRejectMessage.wrap(buffer, offset, end);
            return nltTrdCxlRejectMessage;
        }
        if (transactionCode == 4506L) {
            giveupAppConfirmTmMessage.wrap(buffer, offset, end);
            return giveupAppConfirmTmMessage;
        }
        if (transactionCode == 4507L) {
            giveupRejConfirmTmMessage.wrap(buffer, offset, end);
            return giveupRejConfirmTmMessage;
        }
        if (transactionCode == 2001L) {
            boardLotOutMessage.wrap(buffer, offset, end);
            return boardLotOutMessage;
        }
        if (transactionCode == 2041L) {
            orderModOutMessage.wrap(buffer, offset, end);
            return orderModOutMessage;
        }
        if (transactionCode == 2042L) {
            orderModRejectMessage.wrap(buffer, offset, end);
            return orderModRejectMessage;
        }
        if (transactionCode == 2071L) {
            orderCancelOutMessage.wrap(buffer, offset, end);
            return orderCancelOutMessage;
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
        if (transactionCode == 2231L) {
            orderErrorMessage.wrap(buffer, offset, end);
            return orderErrorMessage;
        }
        if (transactionCode == 9002L) {
            batchOrderCancelMessage.wrap(buffer, offset, end);
            return batchOrderCancelMessage;
        }
        if (transactionCode == 27100L) {
            netOrderErrorMessage.wrap(buffer, offset, end);
            return netOrderErrorMessage;
        }
        if (transactionCode == 2083L) {
            nltConfirmationMessage.wrap(buffer, offset, end);
            return nltConfirmationMessage;
        }
        if (transactionCode == 2085L) {
            nltModConfirmationMessage.wrap(buffer, offset, end);
            return nltModConfirmationMessage;
        }
        if (transactionCode == 2087L) {
            nltCxlConfirmationMessage.wrap(buffer, offset, end);
            return nltCxlConfirmationMessage;
        }
        if (transactionCode == 2088L) {
            nltModRejectMessage.wrap(buffer, offset, end);
            return nltModRejectMessage;
        }
        if (transactionCode == 2089L) {
            nltCxlRejectMessage.wrap(buffer, offset, end);
            return nltCxlRejectMessage;
        }
        return null;
    }
}
