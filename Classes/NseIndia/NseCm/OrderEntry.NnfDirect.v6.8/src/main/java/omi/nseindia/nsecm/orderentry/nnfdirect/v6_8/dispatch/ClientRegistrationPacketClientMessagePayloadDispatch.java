package omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.dispatch;

import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.AuctionInquiryRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOffMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOnRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.BranchOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.MessageDownloadRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.PasswordResetInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeInquiryInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserOrderValueLimitUpdateInMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.HeartbeatMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.SignOffRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.session.SystemInformationRequestMessage;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Message;

/**
 * Selects the message a Client Message Payload branch holds by its Transaction Code.
 */
public final class ClientRegistrationPacketClientMessagePayloadDispatch {

    private ClientRegistrationPacketClientMessagePayloadDispatch() {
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
        if (transactionCode == 5716L) {
            message = new BranchOrderValueLimitUpdateInMessage();
        } else if (transactionCode == 5790L) {
            message = new CancelOnLogoutStatusRequestMessage();
        } else if (transactionCode == 7000L) {
            message = new MessageDownloadRequestMessage();
        } else if (transactionCode == 23008L) {
            message = new SecureBoxRegistrationRequestMessage();
        } else if (transactionCode == 18016L) {
            message = new AuctionInquiryRequestMessage();
        } else if (transactionCode == 20322L) {
            message = new BoxSignOffMessage();
        } else if (transactionCode == 23000L) {
            message = new BoxSignOnRequestMessage();
        } else if (transactionCode == 2400L) {
            message = new GatewayRouterRequestMessage();
        } else if (transactionCode == 2000L) {
            message = new OrderEntryInMessage();
        } else if (transactionCode == 2040L) {
            message = new OrderEntryInMessage();
        } else if (transactionCode == 2062L) {
            message = new OrderEntryInMessage();
        } else if (transactionCode == 2070L) {
            message = new OrderEntryInMessage();
        } else if (transactionCode == 5721L) {
            message = new OrderLimitUpdateInMessage();
        } else if (transactionCode == 5738L) {
            message = new PasswordResetInMessage();
        } else if (transactionCode == 2300L) {
            message = new SignOnRequestInMessage();
        } else if (transactionCode == 5723L) {
            message = new SignOnRequestInMessage();
        } else if (transactionCode == 5440L) {
            message = new TradeInquiryInMessage();
        } else if (transactionCode == 5445L) {
            message = new TradeInquiryInMessage();
        } else if (transactionCode == 7300L) {
            message = new UpdateLocalDatabaseRequestMessage();
        } else if (transactionCode == 5792L) {
            message = new TradeModificationCancellationStatusRequestMessage();
        } else if (transactionCode == 5424L) {
            message = new UserUnlockRequestMessage();
        } else if (transactionCode == 5719L) {
            message = new UserOrderValueLimitUpdateInMessage();
        } else if (transactionCode == 1600L) {
            message = new SystemInformationRequestMessage();
        } else if (transactionCode == 2320L) {
            message = new SignOffRequestMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
