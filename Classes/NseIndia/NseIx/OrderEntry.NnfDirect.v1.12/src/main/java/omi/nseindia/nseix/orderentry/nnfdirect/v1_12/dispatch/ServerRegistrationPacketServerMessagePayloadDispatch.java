package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOffMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestOutMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.DealerLimitUpdateMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.GiveupConfirmationMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderMessageToTraderMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderConfirmationMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderModificationConfirmationMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOffRequestOutMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadBhavcopyMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationOutMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeConfirmationMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockApproveMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockConfirmMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.HeaderRecordMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.NltTrailerRecordMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.TrailerRecordMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: SignOnRequestOutMessage, UpdateLocalDatabaseDataMessage, MessageRecordMessage, OrderCancellationConfirmationMessage, UserOrderLimitUpdateMessage, BranchOrderValueLimitUpdateResponseMessage.</p>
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
        if (transactionCode == 2321L) {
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
        } else if (transactionCode == 2083L) {
            message = new OrderConfirmationMessage();
        } else if (transactionCode == 2074L) {
            message = new OrderModificationConfirmationMessage();
        } else if (transactionCode == 2085L) {
            message = new OrderModificationConfirmationMessage();
        } else if (transactionCode == 2001L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2008L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2009L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2012L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2041L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2071L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2072L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2076L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2087L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2088L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2089L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2170L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2231L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 9002L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 27100L) {
            message = new OrderResponseMessage();
        } else if (transactionCode == 2223L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 2288L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 5441L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 5450L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 5452L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 5453L) {
            message = new TradeInquiryResponseMessage();
        } else if (transactionCode == 2090L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2212L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2222L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2282L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2286L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2287L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 5449L) {
            message = new TradeConfirmationMessage();
        } else if (transactionCode == 2101L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2103L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2105L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2107L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 2119L) {
            message = new SpreadOrderResponseMessage();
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
        } else if (transactionCode == 27102L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 27103L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 27104L) {
            message = new SpreadOrderResponseMessage();
        } else if (transactionCode == 5733L) {
            message = new DealerLimitUpdateMessage();
        } else if (transactionCode == 5772L) {
            message = new SpreadOrderLimitUpdateMessage();
        } else if (transactionCode == 5295L) {
            message = new ControlMessageToTraderMessage();
        } else if (transactionCode == 1685L) {
            message = new MbaInquiryResponseMessage();
        } else if (transactionCode == 1687L) {
            message = new MbaInquiryResponseMessage();
        } else if (transactionCode == 1689L) {
            message = new MbaInquiryResponseMessage();
        } else if (transactionCode == 1833L) {
            message = new MarketStatisticsReportMessage();
        } else if (transactionCode == 6502L) {
            message = new SpreadBhavcopyMessage();
        } else if (transactionCode == 4506L) {
            message = new GiveupConfirmationMessage();
        } else if (transactionCode == 4507L) {
            message = new GiveupConfirmationMessage();
        } else if (transactionCode == 2401L) {
            message = new GatewayRouterResponseMessage();
        } else if (transactionCode == 23009L) {
            message = new SecureBoxRegistrationResponseOutMessage();
        } else if (transactionCode == 23001L) {
            message = new BoxSignOnRequestOutMessage();
        } else if (transactionCode == 20322L) {
            message = new BoxSignOffMessage();
        } else if (transactionCode == 5294L) {
            message = new ContingencyBroadcastMessage();
        } else if (transactionCode == 5741L) {
            message = new ResetUserPasswordResponseMessage();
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
        } else if (transactionCode == 2093L) {
            message = new NltOrderMessageToTraderMessage();
        } else if (transactionCode == 1243L) {
            message = new NltOrderInquiryResponseMessage();
        } else if (transactionCode == 7032L) {
            message = new NltTrailerRecordMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
