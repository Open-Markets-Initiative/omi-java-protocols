package omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.dispatch;

import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.AuctionInquiryResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.BranchOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.CancelOnLogoutStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.ControlMessageToTraderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.ErrorResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.MarketIndexReportMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryShortMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.PasswordResetOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnRequestOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SystemInformationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeInquiryOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeModificationCancellationStatusResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserOrderValueLimitUpdateOutMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockApprovalRejectionMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockRequestedResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.HeaderRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.MessageRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.SignOffConfirmationMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.TrailerRecordMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Message;

/**
 * Selects the message a Server Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: GatewayRouterResponseMessage, UpdateLocalDatabaseDataMessage.</p>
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
        if (transactionCode == 18017L) {
            message = new AuctionInquiryResponseMessage();
        } else if (transactionCode == 5717L) {
            message = new BranchOrderValueLimitUpdateOutMessage();
        } else if (transactionCode == 5791L) {
            message = new CancelOnLogoutStatusResponseMessage();
        } else if (transactionCode == 2302L) {
            message = new ErrorResponseMessage();
        } else if (transactionCode == 23001L) {
            message = new BoxSignOnResponseMessage();
        } else if (transactionCode == 5295L) {
            message = new ControlMessageToTraderMessage();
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
        } else if (transactionCode == 2012L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2042L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2061L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2072L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2073L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2074L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2075L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2170L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2231L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 9002L) {
            message = new OrderEntryOutMessage();
        } else if (transactionCode == 2001L) {
            message = new OrderEntryShortMessage();
        } else if (transactionCode == 2071L) {
            message = new OrderEntryShortMessage();
        } else if (transactionCode == 5722L) {
            message = new OrderLimitUpdateOutMessage();
        } else if (transactionCode == 5739L) {
            message = new PasswordResetOutMessage();
        } else if (transactionCode == 18130L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 18707L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 18720L) {
            message = new SecurityMasterChangeMessage();
        } else if (transactionCode == 5724L) {
            message = new SignOnRequestOutMessage();
        } else if (transactionCode == 2301L) {
            message = new SignOnResponseMessage();
        } else if (transactionCode == 1601L) {
            message = new SystemInformationMessage();
        } else if (transactionCode == 7321L) {
            message = new SystemInformationMessage();
        } else if (transactionCode == 2223L) {
            message = new TradeInquiryOutMessage();
        } else if (transactionCode == 5441L) {
            message = new TradeInquiryOutMessage();
        } else if (transactionCode == 7307L) {
            message = new UpdateLocalDatabaseHeaderMessage();
        } else if (transactionCode == 7308L) {
            message = new UpdateLocalDatabaseTrailerMessage();
        } else if (transactionCode == 5575L) {
            message = new UserUnlockApprovalRejectionMessage();
        } else if (transactionCode == 5579L) {
            message = new UserUnlockApprovalRejectionMessage();
        } else if (transactionCode == 5425L) {
            message = new UserUnlockRequestedResponseMessage();
        } else if (transactionCode == 5720L) {
            message = new UserOrderValueLimitUpdateOutMessage();
        } else if (transactionCode == 5793L) {
            message = new TradeModificationCancellationStatusResponseMessage();
        } else if (transactionCode == 2321L) {
            message = new SignOffConfirmationMessage();
        } else if (transactionCode == 7011L) {
            message = new HeaderRecordMessage();
        } else if (transactionCode == 7021L) {
            message = new MessageRecordMessage();
        } else if (transactionCode == 7031L) {
            message = new TrailerRecordMessage();
        } else if (transactionCode == 23009L) {
            message = new SecureBoxRegistrationResponseMessage();
        } else if (transactionCode == 5294L) {
            message = new ContingencyBroadcastMessage();
        } else if (transactionCode == 18201L) {
            message = new MarketStatisticsReportMessage();
        } else if (transactionCode == 1836L) {
            message = new MarketIndexReportMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
