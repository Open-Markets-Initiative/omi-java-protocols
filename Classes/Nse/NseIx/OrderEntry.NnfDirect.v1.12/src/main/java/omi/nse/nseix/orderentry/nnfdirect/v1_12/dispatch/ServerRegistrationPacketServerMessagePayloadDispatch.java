package omi.nse.nseix.orderentry.nnfdirect.v1_12.dispatch;

import java.util.Optional;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOffMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ContingencyBroadcastMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ControlMessageToTraderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.DealerLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GiveupConfirmationMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderMessageToTraderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOffRequestOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockApproveMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockConfirmMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.HeaderRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.NltTrailerRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.TrailerRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: SignOnRequestOutMessage, UpdateLocalDatabaseDataMessage, MessageRecordMessage, OrderConfirmationMessage, OrderModificationConfirmationMessage, OrderResponseMessage, OrderCancellationConfirmationMessage, TradeConfirmationMessage, UserOrderLimitUpdateMessage, MarketStatisticsReportMessage, SpreadBhavcopyMessage, BranchOrderValueLimitUpdateResponseMessage.</p>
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
