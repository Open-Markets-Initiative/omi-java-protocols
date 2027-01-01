package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.dispatch;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.BoxSignOnResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.BranchOrderValueLimitUpdateOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.CancelOnLogoutStatusResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.ControlMessageToTraderMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.ErrorResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.GatewayRouterResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.OrderLimitUpdateOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.PasswordResetOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.SecureBoxRegistrationRequestMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.SignOnRequestOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.SignOnResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.SystemInformationMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.TradeInquiryOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.TradeModificationCancellationStatusResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.UserOrderValueLimitUpdateOutMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.UserUnlockApprovalRejectionMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application.UserUnlockRequestedResponseMessage;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final BranchOrderValueLimitUpdateOutMessage branchOrderValueLimitUpdateOutMessage = new BranchOrderValueLimitUpdateOutMessage();

    private final CancelOnLogoutStatusResponseMessage cancelOnLogoutStatusResponseMessage = new CancelOnLogoutStatusResponseMessage();

    private final ErrorResponseMessage errorResponseMessage = new ErrorResponseMessage();

    private final SecureBoxRegistrationRequestMessage secureBoxRegistrationRequestMessage = new SecureBoxRegistrationRequestMessage();

    private final BoxSignOnResponseMessage boxSignOnResponseMessage = new BoxSignOnResponseMessage();

    private final GatewayRouterResponseMessage gatewayRouterResponseMessage = new GatewayRouterResponseMessage();

    private final ControlMessageToTraderMessage controlMessageToTraderMessage = new ControlMessageToTraderMessage();

    private final OrderLimitUpdateOutMessage orderLimitUpdateOutMessage = new OrderLimitUpdateOutMessage();

    private final PasswordResetOutMessage passwordResetOutMessage = new PasswordResetOutMessage();

    private final SignOnRequestOutMessage signOnRequestOutMessage = new SignOnRequestOutMessage();

    private final SignOnResponseMessage signOnResponseMessage = new SignOnResponseMessage();

    private final SystemInformationMessage systemInformationMessage = new SystemInformationMessage();

    private final TradeInquiryOutMessage tradeInquiryOutMessage = new TradeInquiryOutMessage();

    private final UpdateLocalDatabaseHeaderMessage updateLocalDatabaseHeaderMessage = new UpdateLocalDatabaseHeaderMessage();

    private final UpdateLocalDatabaseTrailerMessage updateLocalDatabaseTrailerMessage = new UpdateLocalDatabaseTrailerMessage();

    private final UserUnlockApprovalRejectionMessage userUnlockApprovalRejectionMessage = new UserUnlockApprovalRejectionMessage();

    private final UserUnlockRequestedResponseMessage userUnlockRequestedResponseMessage = new UserUnlockRequestedResponseMessage();

    private final UserOrderValueLimitUpdateOutMessage userOrderValueLimitUpdateOutMessage = new UserOrderValueLimitUpdateOutMessage();

    private final TradeModificationCancellationStatusResponseMessage tradeModificationCancellationStatusResponseMessage = new TradeModificationCancellationStatusResponseMessage();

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
     * @throws omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 5717L) {
            branchOrderValueLimitUpdateOutMessage.wrap(buffer, offset, end);
            return branchOrderValueLimitUpdateOutMessage;
        }
        if (transactionCode == 5791L) {
            cancelOnLogoutStatusResponseMessage.wrap(buffer, offset, end);
            return cancelOnLogoutStatusResponseMessage;
        }
        if (transactionCode == 2302L) {
            errorResponseMessage.wrap(buffer, offset, end);
            return errorResponseMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestMessage;
        }
        if (transactionCode == 23001L) {
            boxSignOnResponseMessage.wrap(buffer, offset, end);
            return boxSignOnResponseMessage;
        }
        if (transactionCode == 2401L) {
            gatewayRouterResponseMessage.wrap(buffer, offset, end);
            return gatewayRouterResponseMessage;
        }
        if (transactionCode == 5295L) {
            controlMessageToTraderMessage.wrap(buffer, offset, end);
            return controlMessageToTraderMessage;
        }
        if (transactionCode == 5722L) {
            orderLimitUpdateOutMessage.wrap(buffer, offset, end);
            return orderLimitUpdateOutMessage;
        }
        if (transactionCode == 5739L) {
            passwordResetOutMessage.wrap(buffer, offset, end);
            return passwordResetOutMessage;
        }
        if (transactionCode == 5724L) {
            signOnRequestOutMessage.wrap(buffer, offset, end);
            return signOnRequestOutMessage;
        }
        if (transactionCode == 2301L) {
            signOnResponseMessage.wrap(buffer, offset, end);
            return signOnResponseMessage;
        }
        if (transactionCode == 1601L) {
            systemInformationMessage.wrap(buffer, offset, end);
            return systemInformationMessage;
        }
        if (transactionCode == 7321L) {
            systemInformationMessage.wrap(buffer, offset, end);
            return systemInformationMessage;
        }
        if (transactionCode == 2223L) {
            tradeInquiryOutMessage.wrap(buffer, offset, end);
            return tradeInquiryOutMessage;
        }
        if (transactionCode == 5441L) {
            tradeInquiryOutMessage.wrap(buffer, offset, end);
            return tradeInquiryOutMessage;
        }
        if (transactionCode == 7307L) {
            updateLocalDatabaseHeaderMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseHeaderMessage;
        }
        if (transactionCode == 7308L) {
            updateLocalDatabaseTrailerMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseTrailerMessage;
        }
        if (transactionCode == 5575L) {
            userUnlockApprovalRejectionMessage.wrap(buffer, offset, end);
            return userUnlockApprovalRejectionMessage;
        }
        if (transactionCode == 5579L) {
            userUnlockApprovalRejectionMessage.wrap(buffer, offset, end);
            return userUnlockApprovalRejectionMessage;
        }
        if (transactionCode == 5425L) {
            userUnlockRequestedResponseMessage.wrap(buffer, offset, end);
            return userUnlockRequestedResponseMessage;
        }
        if (transactionCode == 5720L) {
            userOrderValueLimitUpdateOutMessage.wrap(buffer, offset, end);
            return userOrderValueLimitUpdateOutMessage;
        }
        if (transactionCode == 5793L) {
            tradeModificationCancellationStatusResponseMessage.wrap(buffer, offset, end);
            return tradeModificationCancellationStatusResponseMessage;
        }
        return null;
    }
}
