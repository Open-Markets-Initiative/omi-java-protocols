package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.dispatch;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.AuctionInquiryRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BoxSignOffMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BoxSignOnRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.BranchOrderValueLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.GatewayRouterRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.MessageDownloadRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.OrderLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.PasswordResetInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SecureBoxRegistrationRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.SignOnRequestInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeInquiryInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserOrderValueLimitUpdateInMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application.UserUnlockRequestMessage;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientRegistrationPacketClientMessagePayloadDecoder {

    private final BranchOrderValueLimitUpdateInMessage branchOrderValueLimitUpdateInMessage = new BranchOrderValueLimitUpdateInMessage();

    private final CancelOnLogoutStatusRequestMessage cancelOnLogoutStatusRequestMessage = new CancelOnLogoutStatusRequestMessage();

    private final MessageDownloadRequestMessage messageDownloadRequestMessage = new MessageDownloadRequestMessage();

    private final SecureBoxRegistrationRequestMessage secureBoxRegistrationRequestMessage = new SecureBoxRegistrationRequestMessage();

    private final AuctionInquiryRequestMessage auctionInquiryRequestMessage = new AuctionInquiryRequestMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    private final BoxSignOnRequestMessage boxSignOnRequestMessage = new BoxSignOnRequestMessage();

    private final GatewayRouterRequestMessage gatewayRouterRequestMessage = new GatewayRouterRequestMessage();

    private final OrderLimitUpdateInMessage orderLimitUpdateInMessage = new OrderLimitUpdateInMessage();

    private final PasswordResetInMessage passwordResetInMessage = new PasswordResetInMessage();

    private final SignOnRequestInMessage signOnRequestInMessage = new SignOnRequestInMessage();

    private final TradeInquiryInMessage tradeInquiryInMessage = new TradeInquiryInMessage();

    private final UpdateLocalDatabaseRequestMessage updateLocalDatabaseRequestMessage = new UpdateLocalDatabaseRequestMessage();

    private final TradeModificationCancellationStatusRequestMessage tradeModificationCancellationStatusRequestMessage = new TradeModificationCancellationStatusRequestMessage();

    private final UserUnlockRequestMessage userUnlockRequestMessage = new UserUnlockRequestMessage();

    private final UserOrderValueLimitUpdateInMessage userOrderValueLimitUpdateInMessage = new UserOrderValueLimitUpdateInMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientRegistrationPacketClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 5716L) {
            branchOrderValueLimitUpdateInMessage.wrap(buffer, offset, end);
            return branchOrderValueLimitUpdateInMessage;
        }
        if (transactionCode == 5790L) {
            cancelOnLogoutStatusRequestMessage.wrap(buffer, offset, end);
            return cancelOnLogoutStatusRequestMessage;
        }
        if (transactionCode == 7000L) {
            messageDownloadRequestMessage.wrap(buffer, offset, end);
            return messageDownloadRequestMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestMessage;
        }
        if (transactionCode == 18016L) {
            auctionInquiryRequestMessage.wrap(buffer, offset, end);
            return auctionInquiryRequestMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        if (transactionCode == 23000L) {
            boxSignOnRequestMessage.wrap(buffer, offset, end);
            return boxSignOnRequestMessage;
        }
        if (transactionCode == 2400L) {
            gatewayRouterRequestMessage.wrap(buffer, offset, end);
            return gatewayRouterRequestMessage;
        }
        if (transactionCode == 5721L) {
            orderLimitUpdateInMessage.wrap(buffer, offset, end);
            return orderLimitUpdateInMessage;
        }
        if (transactionCode == 5738L) {
            passwordResetInMessage.wrap(buffer, offset, end);
            return passwordResetInMessage;
        }
        if (transactionCode == 2300L) {
            signOnRequestInMessage.wrap(buffer, offset, end);
            return signOnRequestInMessage;
        }
        if (transactionCode == 5723L) {
            signOnRequestInMessage.wrap(buffer, offset, end);
            return signOnRequestInMessage;
        }
        if (transactionCode == 5440L) {
            tradeInquiryInMessage.wrap(buffer, offset, end);
            return tradeInquiryInMessage;
        }
        if (transactionCode == 5445L) {
            tradeInquiryInMessage.wrap(buffer, offset, end);
            return tradeInquiryInMessage;
        }
        if (transactionCode == 7300L) {
            updateLocalDatabaseRequestMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseRequestMessage;
        }
        if (transactionCode == 5792L) {
            tradeModificationCancellationStatusRequestMessage.wrap(buffer, offset, end);
            return tradeModificationCancellationStatusRequestMessage;
        }
        if (transactionCode == 5424L) {
            userUnlockRequestMessage.wrap(buffer, offset, end);
            return userUnlockRequestMessage;
        }
        if (transactionCode == 5719L) {
            userOrderValueLimitUpdateInMessage.wrap(buffer, offset, end);
            return userOrderValueLimitUpdateInMessage;
        }
        return null;
    }
}
