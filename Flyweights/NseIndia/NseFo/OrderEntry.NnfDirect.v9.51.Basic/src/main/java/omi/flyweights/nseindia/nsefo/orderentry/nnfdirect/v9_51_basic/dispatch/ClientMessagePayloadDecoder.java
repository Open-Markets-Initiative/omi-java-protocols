package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.dispatch;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.BoxSignOffMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.BoxSignOnRequestInMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.DownloadRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ExchangePortfolioRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.GatewayRouterRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.NormalOrderLimitUpdateMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.PriceModificationMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.ResetUserPasswordMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SignOnRequestInMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.SystemInformationInMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.TradeInquiryMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UpdateLocalDatabaseInMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserAddressUnlockRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientMessagePayloadDecoder {

    private final SignOnRequestInMessage signOnRequestInMessage = new SignOnRequestInMessage();

    private final SystemInformationInMessage systemInformationInMessage = new SystemInformationInMessage();

    private final GatewayRouterRequestMessage gatewayRouterRequestMessage = new GatewayRouterRequestMessage();

    private final UpdateLocalDatabaseInMessage updateLocalDatabaseInMessage = new UpdateLocalDatabaseInMessage();

    private final DownloadRequestMessage downloadRequestMessage = new DownloadRequestMessage();

    private final PriceModificationMessage priceModificationMessage = new PriceModificationMessage();

    private final TradeInquiryMessage tradeInquiryMessage = new TradeInquiryMessage();

    private final SecureBoxRegistrationRequestInMessage secureBoxRegistrationRequestInMessage = new SecureBoxRegistrationRequestInMessage();

    private final BoxSignOnRequestInMessage boxSignOnRequestInMessage = new BoxSignOnRequestInMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

    private final NormalOrderLimitUpdateMessage normalOrderLimitUpdateMessage = new NormalOrderLimitUpdateMessage();

    private final ResetUserPasswordMessage resetUserPasswordMessage = new ResetUserPasswordMessage();

    private final CollateralUserStatusChangeRequestMessage collateralUserStatusChangeRequestMessage = new CollateralUserStatusChangeRequestMessage();

    private final UserTradeModifyCancelStatusChangeRequestMessage userTradeModifyCancelStatusChangeRequestMessage = new UserTradeModifyCancelStatusChangeRequestMessage();

    private final UserAddressUnlockRequestMessage userAddressUnlockRequestMessage = new UserAddressUnlockRequestMessage();

    private final ExchangePortfolioRequestMessage exchangePortfolioRequestMessage = new ExchangePortfolioRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param transactionCode the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2300L) {
            signOnRequestInMessage.wrap(buffer, offset, end);
            return signOnRequestInMessage;
        }
        if (transactionCode == 5584L) {
            signOnRequestInMessage.wrap(buffer, offset, end);
            return signOnRequestInMessage;
        }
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
        if (transactionCode == 7000L) {
            downloadRequestMessage.wrap(buffer, offset, end);
            return downloadRequestMessage;
        }
        if (transactionCode == 2013L) {
            priceModificationMessage.wrap(buffer, offset, end);
            return priceModificationMessage;
        }
        if (transactionCode == 20406L) {
            priceModificationMessage.wrap(buffer, offset, end);
            return priceModificationMessage;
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
        if (transactionCode == 5732L) {
            normalOrderLimitUpdateMessage.wrap(buffer, offset, end);
            return normalOrderLimitUpdateMessage;
        }
        if (transactionCode == 5771L) {
            normalOrderLimitUpdateMessage.wrap(buffer, offset, end);
            return normalOrderLimitUpdateMessage;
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
