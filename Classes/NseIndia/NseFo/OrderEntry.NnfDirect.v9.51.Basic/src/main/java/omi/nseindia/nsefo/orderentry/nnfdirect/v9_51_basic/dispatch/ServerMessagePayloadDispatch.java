package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.BoxSignOnRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.BranchOrderValueLimitUpdateResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.DealerLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.EnhancedMarketStatisticsReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ErrorResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ExchangePortfolioResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.GiveupConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.GlobalContractsMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.GlobalIndicesMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.IndustryIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.MarketIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.OrderConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.OrderModificationConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.OrderResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ResetUserPasswordResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SectorIndexReportMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SignOffRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SpreadBhavcopyMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SpreadOrderResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SystemInformationOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.TradeInquiryMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserAddressUnlockApproveMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserAddressUnlockConfirmMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.session.HeaderRecordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.session.HeartbeatMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.session.TrailerRecordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: GatewayRouterResponseMessage, UpdateLocalDatabaseDataMessage, MessageRecordMessage, OrderCancellationConfirmationMessage, InvalidMessageLengthResponseMessage.</p>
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
        if (transactionCode == 2301L) {
            message = new SignOnRequestOutMessage();
        } else if (transactionCode == 5585L) {
            message = new SignOnRequestOutMessage();
        } else if (transactionCode == 2321L) {
            message = new SignOffRequestOutMessage();
        } else if (transactionCode == 1601L) {
            message = new SystemInformationOutMessage();
        } else if (transactionCode == 7321L) {
            message = new SystemInformationOutMessage();
        } else if (transactionCode == 7307L) {
            message = new UpdateLocalDatabaseHeaderMessage();
        } else if (transactionCode == 7308L) {
            message = new UpdateLocalDatabaseTrailerMessage();
        } else if (transactionCode == 7011L) {
            message = new HeaderRecordMessage();
        } else if (transactionCode == 7031L) {
            message = new TrailerRecordMessage();
        } else if (transactionCode == 2073L) {
            message = new OrderConfirmationMessage();
        } else if (transactionCode == 2074L) {
            message = new OrderModificationConfirmationMessage();
        } else if (transactionCode == 2012L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2072L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2170L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2231L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 9002L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2008L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2009L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2076L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2124L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2125L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2126L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2127L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2130L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2131L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2132L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2133L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2136L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2154L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2155L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2156L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 9004L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2222L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2212L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2282L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2286L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2287L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2288L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 5731L) {
            message = new UserOrderLimitUpdateMessage();
        } else if (transactionCode == 5733L) {
            message = new DealerLimitUpdateMessage();
        } else if (transactionCode == 5772L) {
            message = new SpreadOrderLimitUpdateMessage();
        } else if (transactionCode == 5295L) {
            message = new ControlMessageToTraderMessage();
        } else if (transactionCode == 1833L) {
            message = new MarketStatisticsReportMessage();
        } else if (transactionCode == 11833L) {
            message = new EnhancedMarketStatisticsReportMessage();
        } else if (transactionCode == 1836L) {
            message = new MarketIndexReportMessage();
        } else if (transactionCode == 1837L) {
            message = new IndustryIndexReportMessage();
        } else if (transactionCode == 1838L) {
            message = new SectorIndexReportMessage();
        } else if (transactionCode == 1862L) {
            message = new SpreadBhavcopyMessage();
        } else if (transactionCode == 7732L) {
            message = new GlobalIndicesMessage();
        } else if (transactionCode == 7733L) {
            message = new GlobalContractsMessage();
        } else if (transactionCode == 23009L) {
            message = new SecureBoxRegistrationResponseOutMessage();
        } else if (transactionCode == 23001L) {
            message = new BoxSignOnRequestOutMessage();
        } else if (transactionCode == 5294L) {
            message = new ContingencyBroadcastMessage();
        } else if (transactionCode == 5745L) {
            message = new CollateralUserStatusChangeResponseMessage();
        } else if (transactionCode == 5739L) {
            message = new UserTradeModifyCancelStatusChangeResponseMessage();
        } else if (transactionCode == 5428L) {
            message = new UserAddressUnlockConfirmMessage();
        } else if (transactionCode == 5483L) {
            message = new UserAddressUnlockApproveMessage();
        } else if (transactionCode == 5484L) {
            message = new UserAddressUnlockApproveMessage();
        } else if (transactionCode == 4506L) {
            message = new GiveupConfirmationMessage();
        } else if (transactionCode == 4507L) {
            message = new GiveupConfirmationMessage();
        } else if (transactionCode == 1776L) {
            message = new ExchangePortfolioResponseMessage();
        } else if (transactionCode == 2302L) {
            message = new ErrorResponseMessage();
        } else if (transactionCode == 5717L) {
            message = new BranchOrderValueLimitUpdateResponseMessage();
        } else if (transactionCode == 5741L) {
            message = new ResetUserPasswordResponseMessage();
        } else if (transactionCode == 5441L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 2223L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
