package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchOrderCancelMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchSpreadOrderCancelMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BoardLotOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.FreezeToControlMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupAppConfirmTmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupRejConfirmTmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTradeConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SignOnOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelConfirmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyConfirmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 */
public final class ServerRegistrationPacketServerMessagePayloadDispatch {

    private ServerRegistrationPacketServerMessagePayloadDispatch() {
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
        if (transactionCode == 2301L) {
            message = new SignOnOutMessage();
        } else if (transactionCode == 2222L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2287L) {
            message = new TradeModifyConfirmMessage();
        } else if (transactionCode == 2288L) {
            message = new TradeModifyRejectMessage();
        } else if (transactionCode == 2282L) {
            message = new TradeCancelConfirmMessage();
        } else if (transactionCode == 2286L) {
            message = new TradeCancelRejectMessage();
        } else if (transactionCode == 2090L) {
            message = new NltTradeConfirmationMessage();
        } else if (transactionCode == 5449L) {
            message = new NltTrdModConfirmationMessage();
        } else if (transactionCode == 5450L) {
            message = new NltTrdModRejectMessage();
        } else if (transactionCode == 5452L) {
            message = new NltTrdCxlConfirmationMessage();
        } else if (transactionCode == 5453L) {
            message = new NltTrdCxlRejectMessage();
        } else if (transactionCode == 4506L) {
            message = new GiveupAppConfirmTmMessage();
        } else if (transactionCode == 4507L) {
            message = new GiveupRejConfirmTmMessage();
        } else if (transactionCode == 2001L) {
            message = new BoardLotOutMessage();
        } else if (transactionCode == 2041L) {
            message = new OrderModOutMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderModRejectMessage();
        } else if (transactionCode == 2071L) {
            message = new OrderCancelOutMessage();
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
        } else if (transactionCode == 2231L) {
            message = new OrderErrorMessage();
        } else if (transactionCode == 9002L) {
            message = new BatchOrderCancelMessage();
        } else if (transactionCode == 27100L) {
            message = new NetOrderErrorMessage();
        } else if (transactionCode == 2083L) {
            message = new NltConfirmationMessage();
        } else if (transactionCode == 2085L) {
            message = new NltModConfirmationMessage();
        } else if (transactionCode == 2087L) {
            message = new NltCxlConfirmationMessage();
        } else if (transactionCode == 2088L) {
            message = new NltModRejectMessage();
        } else if (transactionCode == 2089L) {
            message = new NltCxlRejectMessage();
        } else if (transactionCode == 2124L) {
            message = new SpreadOrderConfirmationMessage();
        } else if (transactionCode == 2154L) {
            message = new SpOrderErrorMessage();
        } else if (transactionCode == 27102L) {
            message = new SpNetOrderErrorMessage();
        } else if (transactionCode == 2130L) {
            message = new SpreadCxlConfirmationMessage();
        } else if (transactionCode == 2136L) {
            message = new SpreadModConfirmationMessage();
        } else if (transactionCode == 2133L) {
            message = new SpreadModRejectMessage();
        } else if (transactionCode == 2127L) {
            message = new SpreadCxlRejectMessage();
        } else if (transactionCode == 9004L) {
            message = new BatchSpreadOrderCancelMessage();
        } else if (transactionCode == 2125L) {
            message = new TwolOrderConfirmationMessage();
        } else if (transactionCode == 2126L) {
            message = new ThrlOrderConfirmationMessage();
        } else if (transactionCode == 2155L) {
            message = new TwolOrderErrorMessage();
        } else if (transactionCode == 2156L) {
            message = new ThrlOrderErrorMessage();
        } else if (transactionCode == 27103L) {
            message = new TwolNetOrderErrorMessage();
        } else if (transactionCode == 27104L) {
            message = new ThrlNetOrderErrorMessage();
        } else if (transactionCode == 2131L) {
            message = new TwolOrderCxlConfirmationMessage();
        } else if (transactionCode == 2132L) {
            message = new ThrlOrderCxlConfirmationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
