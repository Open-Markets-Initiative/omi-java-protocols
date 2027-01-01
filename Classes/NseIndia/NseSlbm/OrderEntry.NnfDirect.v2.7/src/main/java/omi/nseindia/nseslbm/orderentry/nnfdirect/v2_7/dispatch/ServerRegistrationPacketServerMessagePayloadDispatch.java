package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.dispatch;

import java.util.Optional;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoardLotOutMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOffMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancelNegotiatedOrderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancellationOfOrdersInBatchMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MarketPriceConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadDataMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderEnteredByCounterPartyMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderToRegularLotMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderFreezeResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationErrorResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.PartialSystemInformationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.StopLossOrderTriggeringMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SystemInformationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationErrorMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRejectionMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestedResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeConfirmationMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationConfirmationMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRejectionMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestedResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseDataMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.LogoffConfirmationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.MessageDownloadHeaderMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.MessageDownloadTrailerMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: LogonResponseMessage.</p>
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
        if (transactionCode == 1601L) {
            message = new SystemInformationResponseMessage();
        } else if (transactionCode == 7321L) {
            message = new PartialSystemInformationResponseMessage();
        } else if (transactionCode == 7307L) {
            message = new UpdateLocalDatabaseHeaderMessage();
        } else if (transactionCode == 7304L) {
            message = new UpdateLocalDatabaseDataMessage();
        } else if (transactionCode == 7308L) {
            message = new UpdateLocalDatabaseTrailerMessage();
        } else if (transactionCode == 7011L) {
            message = new MessageDownloadHeaderMessage();
        } else if (transactionCode == 7021L) {
            message = new MessageDownloadDataMessage();
        } else if (transactionCode == 7031L) {
            message = new MessageDownloadTrailerMessage();
        } else if (transactionCode == 2321L) {
            message = new LogoffConfirmationResponseMessage();
        } else if (transactionCode == 2001L) {
            message = new BoardLotOutMessage();
        } else if (transactionCode == 2073L) {
            message = new OrderConfirmationResponseMessage();
        } else if (transactionCode == 2012L) {
            message = new MarketPriceConfirmationResponseMessage();
        } else if (transactionCode == 2170L) {
            message = new OrderFreezeResponseMessage();
        } else if (transactionCode == 2231L) {
            message = new OrderErrorResponseMessage();
        } else if (transactionCode == 2041L) {
            message = new OrderModificationResponseMessage();
        } else if (transactionCode == 2074L) {
            message = new OrderModificationConfirmationResponseMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderModificationErrorResponseMessage();
        } else if (transactionCode == 2071L) {
            message = new OrderCancellationResponseMessage();
        } else if (transactionCode == 2075L) {
            message = new OrderCancellationConfirmationResponseMessage();
        } else if (transactionCode == 2072L) {
            message = new OrderCancellationErrorResponseMessage();
        } else if (transactionCode == 9002L) {
            message = new CancellationOfOrdersInBatchMessage();
        } else if (transactionCode == 2009L) {
            message = new NegotiatedOrderEnteredByCounterPartyMessage();
        } else if (transactionCode == 2008L) {
            message = new NegotiatedOrderToRegularLotMessage();
        } else if (transactionCode == 2076L) {
            message = new CancelNegotiatedOrderMessage();
        } else if (transactionCode == 5441L) {
            message = new TradeCancellationRequestedResponseMessage();
        } else if (transactionCode == 2223L) {
            message = new TradeCancellationErrorMessage();
        } else if (transactionCode == 5446L) {
            message = new TradeModificationRequestedResponseMessage();
        } else if (transactionCode == 2222L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2212L) {
            message = new StopLossOrderTriggeringMessage();
        } else if (transactionCode == 2282L) {
            message = new TradeCancellationConfirmationResponseMessage();
        } else if (transactionCode == 2286L) {
            message = new TradeCancellationRejectionMessage();
        } else if (transactionCode == 2287L) {
            message = new TradeModificationConfirmationMessage();
        } else if (transactionCode == 2288L) {
            message = new TradeModificationRejectionMessage();
        } else if (transactionCode == 5295L) {
            message = new ControlMessageToTraderMessage();
        } else if (transactionCode == 2302L) {
            message = new ErrorResponseMessage();
        } else if (transactionCode == 2401L) {
            message = new GatewayRouterResponseMessage();
        } else if (transactionCode == 23009L) {
            message = new SecureBoxRegistrationResponseMessage();
        } else if (transactionCode == 23001L) {
            message = new BoxSignOnResponseMessage();
        } else if (transactionCode == 20322L) {
            message = new BoxSignOffMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
