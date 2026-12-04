package omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOffMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOnRequestInMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ExchangePortfolioRequestMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.GatewayRouterRequestMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ResetUserPasswordMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SystemInformationInMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeInquiryMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseInMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockRequestMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientRegistrationPacketClientMessagePayloadDecoder {

    private final SystemInformationInMessage systemInformationInMessage = new SystemInformationInMessage();

    private final GatewayRouterRequestMessage gatewayRouterRequestMessage = new GatewayRouterRequestMessage();

    private final UpdateLocalDatabaseInMessage updateLocalDatabaseInMessage = new UpdateLocalDatabaseInMessage();

    private final TradeInquiryMessage tradeInquiryMessage = new TradeInquiryMessage();

    private final SecureBoxRegistrationRequestInMessage secureBoxRegistrationRequestInMessage = new SecureBoxRegistrationRequestInMessage();

    private final BoxSignOnRequestInMessage boxSignOnRequestInMessage = new BoxSignOnRequestInMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    private final ResetUserPasswordMessage resetUserPasswordMessage = new ResetUserPasswordMessage();

    private final CollateralUserStatusChangeRequestMessage collateralUserStatusChangeRequestMessage = new CollateralUserStatusChangeRequestMessage();

    private final UserTradeModifyCancelStatusChangeRequestMessage userTradeModifyCancelStatusChangeRequestMessage = new UserTradeModifyCancelStatusChangeRequestMessage();

    private final UserAddressUnlockRequestMessage userAddressUnlockRequestMessage = new UserAddressUnlockRequestMessage();

    private final ExchangePortfolioRequestMessage exchangePortfolioRequestMessage = new ExchangePortfolioRequestMessage();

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
     * @throws omi.flyweights.nse.nsefo.orderentry.nnfdirect.v9_50.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 1600L) {
            systemInformationInMessage.wrap(buffer, offset, end);
            return systemInformationInMessage;
        }
        if (transactionCode == 2400L) {
            gatewayRouterRequestMessage.wrap(buffer, offset, end);
            return gatewayRouterRequestMessage;
        }
        if (transactionCode == 7300L) {
            updateLocalDatabaseInMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseInMessage;
        }
        if (transactionCode == 5445L) {
            tradeInquiryMessage.wrap(buffer, offset, end);
            return tradeInquiryMessage;
        }
        if (transactionCode == 5440L) {
            tradeInquiryMessage.wrap(buffer, offset, end);
            return tradeInquiryMessage;
        }
        if (transactionCode == 23008L) {
            secureBoxRegistrationRequestInMessage.wrap(buffer, offset, end);
            return secureBoxRegistrationRequestInMessage;
        }
        if (transactionCode == 23000L) {
            boxSignOnRequestInMessage.wrap(buffer, offset, end);
            return boxSignOnRequestInMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        if (transactionCode == 5740L) {
            resetUserPasswordMessage.wrap(buffer, offset, end);
            return resetUserPasswordMessage;
        }
        if (transactionCode == 5744L) {
            collateralUserStatusChangeRequestMessage.wrap(buffer, offset, end);
            return collateralUserStatusChangeRequestMessage;
        }
        if (transactionCode == 5738L) {
            userTradeModifyCancelStatusChangeRequestMessage.wrap(buffer, offset, end);
            return userTradeModifyCancelStatusChangeRequestMessage;
        }
        if (transactionCode == 5427L) {
            userAddressUnlockRequestMessage.wrap(buffer, offset, end);
            return userAddressUnlockRequestMessage;
        }
        if (transactionCode == 1775L) {
            exchangePortfolioRequestMessage.wrap(buffer, offset, end);
            return exchangePortfolioRequestMessage;
        }
        return null;
    }
}
