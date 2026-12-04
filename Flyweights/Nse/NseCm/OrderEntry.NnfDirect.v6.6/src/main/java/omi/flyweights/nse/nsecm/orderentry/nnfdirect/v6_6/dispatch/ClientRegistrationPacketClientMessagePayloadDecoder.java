package omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.dispatch;

import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.AuctionInquiryRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.BoxSignOffMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.BoxSignOnRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.GatewayRouterRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.PasswordResetInMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.SecureBoxRegistrationRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeInquiryInMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.messages.application.UserUnlockRequestMessage;
import omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientRegistrationPacketClientMessagePayloadDecoder {

    private final CancelOnLogoutStatusRequestMessage cancelOnLogoutStatusRequestMessage = new CancelOnLogoutStatusRequestMessage();

    private final SecureBoxRegistrationRequestMessage secureBoxRegistrationRequestMessage = new SecureBoxRegistrationRequestMessage();

    private final AuctionInquiryRequestMessage auctionInquiryRequestMessage = new AuctionInquiryRequestMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    private final BoxSignOnRequestMessage boxSignOnRequestMessage = new BoxSignOnRequestMessage();

    private final GatewayRouterRequestMessage gatewayRouterRequestMessage = new GatewayRouterRequestMessage();

    private final PasswordResetInMessage passwordResetInMessage = new PasswordResetInMessage();

    private final TradeInquiryInMessage tradeInquiryInMessage = new TradeInquiryInMessage();

    private final UpdateLocalDatabaseRequestMessage updateLocalDatabaseRequestMessage = new UpdateLocalDatabaseRequestMessage();

    private final TradeModificationCancellationStatusRequestMessage tradeModificationCancellationStatusRequestMessage = new TradeModificationCancellationStatusRequestMessage();

    private final UserUnlockRequestMessage userUnlockRequestMessage = new UserUnlockRequestMessage();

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
     * @throws omi.flyweights.nse.nsecm.orderentry.nnfdirect.v6_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 5790L) {
            cancelOnLogoutStatusRequestMessage.wrap(buffer, offset, end);
            return cancelOnLogoutStatusRequestMessage;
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
        if (transactionCode == 5738L) {
            passwordResetInMessage.wrap(buffer, offset, end);
            return passwordResetInMessage;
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
        return null;
    }
}
