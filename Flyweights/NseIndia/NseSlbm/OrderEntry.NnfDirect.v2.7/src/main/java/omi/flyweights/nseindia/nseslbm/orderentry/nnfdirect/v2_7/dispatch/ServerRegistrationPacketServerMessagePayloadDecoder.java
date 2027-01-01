package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.dispatch;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoardLotOutMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOffMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancelNegotiatedOrderMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.CancellationOfOrdersInBatchMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ControlMessageToTraderMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.ErrorResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MarketPriceConfirmationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadDataMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderEnteredByCounterPartyMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.NegotiatedOrderToRegularLotMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationConfirmationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationErrorResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderConfirmationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderErrorResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderFreezeResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationConfirmationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationErrorResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.PartialSystemInformationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.StopLossOrderTriggeringMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SystemInformationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationConfirmationResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationErrorMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRejectionMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestedResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeConfirmationMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationConfirmationMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRejectionMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestedResponseMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseDataMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final SystemInformationResponseMessage systemInformationResponseMessage = new SystemInformationResponseMessage();

    private final PartialSystemInformationResponseMessage partialSystemInformationResponseMessage = new PartialSystemInformationResponseMessage();

    private final UpdateLocalDatabaseHeaderMessage updateLocalDatabaseHeaderMessage = new UpdateLocalDatabaseHeaderMessage();

    private final UpdateLocalDatabaseDataMessage updateLocalDatabaseDataMessage = new UpdateLocalDatabaseDataMessage();

    private final UpdateLocalDatabaseTrailerMessage updateLocalDatabaseTrailerMessage = new UpdateLocalDatabaseTrailerMessage();

    private final MessageDownloadDataMessage messageDownloadDataMessage = new MessageDownloadDataMessage();

    private final BoardLotOutMessage boardLotOutMessage = new BoardLotOutMessage();

    private final OrderConfirmationResponseMessage orderConfirmationResponseMessage = new OrderConfirmationResponseMessage();

    private final MarketPriceConfirmationResponseMessage marketPriceConfirmationResponseMessage = new MarketPriceConfirmationResponseMessage();

    private final OrderFreezeResponseMessage orderFreezeResponseMessage = new OrderFreezeResponseMessage();

    private final OrderErrorResponseMessage orderErrorResponseMessage = new OrderErrorResponseMessage();

    private final OrderModificationResponseMessage orderModificationResponseMessage = new OrderModificationResponseMessage();

    private final OrderModificationConfirmationResponseMessage orderModificationConfirmationResponseMessage = new OrderModificationConfirmationResponseMessage();

    private final OrderModificationErrorResponseMessage orderModificationErrorResponseMessage = new OrderModificationErrorResponseMessage();

    private final OrderCancellationResponseMessage orderCancellationResponseMessage = new OrderCancellationResponseMessage();

    private final OrderCancellationConfirmationResponseMessage orderCancellationConfirmationResponseMessage = new OrderCancellationConfirmationResponseMessage();

    private final OrderCancellationErrorResponseMessage orderCancellationErrorResponseMessage = new OrderCancellationErrorResponseMessage();

    private final CancellationOfOrdersInBatchMessage cancellationOfOrdersInBatchMessage = new CancellationOfOrdersInBatchMessage();

    private final NegotiatedOrderEnteredByCounterPartyMessage negotiatedOrderEnteredByCounterPartyMessage = new NegotiatedOrderEnteredByCounterPartyMessage();

    private final NegotiatedOrderToRegularLotMessage negotiatedOrderToRegularLotMessage = new NegotiatedOrderToRegularLotMessage();

    private final CancelNegotiatedOrderMessage cancelNegotiatedOrderMessage = new CancelNegotiatedOrderMessage();

    private final TradeCancellationRequestedResponseMessage tradeCancellationRequestedResponseMessage = new TradeCancellationRequestedResponseMessage();

    private final TradeCancellationErrorMessage tradeCancellationErrorMessage = new TradeCancellationErrorMessage();

    private final TradeModificationRequestedResponseMessage tradeModificationRequestedResponseMessage = new TradeModificationRequestedResponseMessage();

    private final TradeConfirmationMessage tradeConfirmationMessage = new TradeConfirmationMessage();

    private final StopLossOrderTriggeringMessage stopLossOrderTriggeringMessage = new StopLossOrderTriggeringMessage();

    private final TradeCancellationConfirmationResponseMessage tradeCancellationConfirmationResponseMessage = new TradeCancellationConfirmationResponseMessage();

    private final TradeCancellationRejectionMessage tradeCancellationRejectionMessage = new TradeCancellationRejectionMessage();

    private final TradeModificationConfirmationMessage tradeModificationConfirmationMessage = new TradeModificationConfirmationMessage();

    private final TradeModificationRejectionMessage tradeModificationRejectionMessage = new TradeModificationRejectionMessage();

    private final ControlMessageToTraderMessage controlMessageToTraderMessage = new ControlMessageToTraderMessage();

    private final ErrorResponseMessage errorResponseMessage = new ErrorResponseMessage();

    private final GatewayRouterResponseMessage gatewayRouterResponseMessage = new GatewayRouterResponseMessage();

    private final BoxSignOnResponseMessage boxSignOnResponseMessage = new BoxSignOnResponseMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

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
     * @throws omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1601L) {
            systemInformationResponseMessage.wrap(buffer, offset, end);
            return systemInformationResponseMessage;
        }
        if (transactionCode == 7321L) {
            partialSystemInformationResponseMessage.wrap(buffer, offset, end);
            return partialSystemInformationResponseMessage;
        }
        if (transactionCode == 7307L) {
            updateLocalDatabaseHeaderMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseHeaderMessage;
        }
        if (transactionCode == 7304L) {
            updateLocalDatabaseDataMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseDataMessage;
        }
        if (transactionCode == 7308L) {
            updateLocalDatabaseTrailerMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseTrailerMessage;
        }
        if (transactionCode == 7021L) {
            messageDownloadDataMessage.wrap(buffer, offset, end);
            return messageDownloadDataMessage;
        }
        if (transactionCode == 2001L) {
            boardLotOutMessage.wrap(buffer, offset, end);
            return boardLotOutMessage;
        }
        if (transactionCode == 2073L) {
            orderConfirmationResponseMessage.wrap(buffer, offset, end);
            return orderConfirmationResponseMessage;
        }
        if (transactionCode == 2012L) {
            marketPriceConfirmationResponseMessage.wrap(buffer, offset, end);
            return marketPriceConfirmationResponseMessage;
        }
        if (transactionCode == 2170L) {
            orderFreezeResponseMessage.wrap(buffer, offset, end);
            return orderFreezeResponseMessage;
        }
        if (transactionCode == 2231L) {
            orderErrorResponseMessage.wrap(buffer, offset, end);
            return orderErrorResponseMessage;
        }
        if (transactionCode == 2041L) {
            orderModificationResponseMessage.wrap(buffer, offset, end);
            return orderModificationResponseMessage;
        }
        if (transactionCode == 2074L) {
            orderModificationConfirmationResponseMessage.wrap(buffer, offset, end);
            return orderModificationConfirmationResponseMessage;
        }
        if (transactionCode == 2042L) {
            orderModificationErrorResponseMessage.wrap(buffer, offset, end);
            return orderModificationErrorResponseMessage;
        }
        if (transactionCode == 2071L) {
            orderCancellationResponseMessage.wrap(buffer, offset, end);
            return orderCancellationResponseMessage;
        }
        if (transactionCode == 2075L) {
            orderCancellationConfirmationResponseMessage.wrap(buffer, offset, end);
            return orderCancellationConfirmationResponseMessage;
        }
        if (transactionCode == 2072L) {
            orderCancellationErrorResponseMessage.wrap(buffer, offset, end);
            return orderCancellationErrorResponseMessage;
        }
        if (transactionCode == 9002L) {
            cancellationOfOrdersInBatchMessage.wrap(buffer, offset, end);
            return cancellationOfOrdersInBatchMessage;
        }
        if (transactionCode == 2009L) {
            negotiatedOrderEnteredByCounterPartyMessage.wrap(buffer, offset, end);
            return negotiatedOrderEnteredByCounterPartyMessage;
        }
        if (transactionCode == 2008L) {
            negotiatedOrderToRegularLotMessage.wrap(buffer, offset, end);
            return negotiatedOrderToRegularLotMessage;
        }
        if (transactionCode == 2076L) {
            cancelNegotiatedOrderMessage.wrap(buffer, offset, end);
            return cancelNegotiatedOrderMessage;
        }
        if (transactionCode == 5441L) {
            tradeCancellationRequestedResponseMessage.wrap(buffer, offset, end);
            return tradeCancellationRequestedResponseMessage;
        }
        if (transactionCode == 2223L) {
            tradeCancellationErrorMessage.wrap(buffer, offset, end);
            return tradeCancellationErrorMessage;
        }
        if (transactionCode == 5446L) {
            tradeModificationRequestedResponseMessage.wrap(buffer, offset, end);
            return tradeModificationRequestedResponseMessage;
        }
        if (transactionCode == 2222L) {
            tradeConfirmationMessage.wrap(buffer, offset, end);
            return tradeConfirmationMessage;
        }
        if (transactionCode == 2212L) {
            stopLossOrderTriggeringMessage.wrap(buffer, offset, end);
            return stopLossOrderTriggeringMessage;
        }
        if (transactionCode == 2282L) {
            tradeCancellationConfirmationResponseMessage.wrap(buffer, offset, end);
            return tradeCancellationConfirmationResponseMessage;
        }
        if (transactionCode == 2286L) {
            tradeCancellationRejectionMessage.wrap(buffer, offset, end);
            return tradeCancellationRejectionMessage;
        }
        if (transactionCode == 2287L) {
            tradeModificationConfirmationMessage.wrap(buffer, offset, end);
            return tradeModificationConfirmationMessage;
        }
        if (transactionCode == 2288L) {
            tradeModificationRejectionMessage.wrap(buffer, offset, end);
            return tradeModificationRejectionMessage;
        }
        if (transactionCode == 5295L) {
            controlMessageToTraderMessage.wrap(buffer, offset, end);
            return controlMessageToTraderMessage;
        }
        if (transactionCode == 2302L) {
            errorResponseMessage.wrap(buffer, offset, end);
            return errorResponseMessage;
        }
        if (transactionCode == 2401L) {
            gatewayRouterResponseMessage.wrap(buffer, offset, end);
            return gatewayRouterResponseMessage;
        }
        if (transactionCode == 23001L) {
            boxSignOnResponseMessage.wrap(buffer, offset, end);
            return boxSignOnResponseMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        return null;
    }
}
