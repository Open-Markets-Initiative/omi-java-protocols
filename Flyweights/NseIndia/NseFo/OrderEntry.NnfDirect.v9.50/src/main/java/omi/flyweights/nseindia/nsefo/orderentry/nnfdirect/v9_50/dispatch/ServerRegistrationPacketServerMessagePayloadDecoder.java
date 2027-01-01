package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOffMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOnRequestOutMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ContingencyBroadcastMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ControlMessageToTraderMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.DealerLimitUpdateMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ErrorResponseMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.GiveupConfirmationMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.GlobalContractsMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.GlobalIndicesMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.MarketIndexReportMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ResetUserPasswordResponseMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOffRequestOutMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOnRequestOutMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SpreadOrderLimitUpdateMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SystemInformationOutMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeInquiryMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockApproveMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockConfirmMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Message Payload selects by Transaction Code, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerRegistrationPacketServerMessagePayloadDecoder {

    private final SignOnRequestOutMessage signOnRequestOutMessage = new SignOnRequestOutMessage();

    private final SignOffRequestOutMessage signOffRequestOutMessage = new SignOffRequestOutMessage();

    private final SystemInformationOutMessage systemInformationOutMessage = new SystemInformationOutMessage();

    private final UpdateLocalDatabaseHeaderMessage updateLocalDatabaseHeaderMessage = new UpdateLocalDatabaseHeaderMessage();

    private final UpdateLocalDatabaseTrailerMessage updateLocalDatabaseTrailerMessage = new UpdateLocalDatabaseTrailerMessage();

    private final DealerLimitUpdateMessage dealerLimitUpdateMessage = new DealerLimitUpdateMessage();

    private final SpreadOrderLimitUpdateMessage spreadOrderLimitUpdateMessage = new SpreadOrderLimitUpdateMessage();

    private final ControlMessageToTraderMessage controlMessageToTraderMessage = new ControlMessageToTraderMessage();

    private final MarketIndexReportMessage marketIndexReportMessage = new MarketIndexReportMessage();

    private final GlobalIndicesMessage globalIndicesMessage = new GlobalIndicesMessage();

    private final GlobalContractsMessage globalContractsMessage = new GlobalContractsMessage();

    private final BoxSignOnRequestOutMessage boxSignOnRequestOutMessage = new BoxSignOnRequestOutMessage();

    private final ContingencyBroadcastMessage contingencyBroadcastMessage = new ContingencyBroadcastMessage();

    private final CollateralUserStatusChangeResponseMessage collateralUserStatusChangeResponseMessage = new CollateralUserStatusChangeResponseMessage();

    private final UserTradeModifyCancelStatusChangeResponseMessage userTradeModifyCancelStatusChangeResponseMessage = new UserTradeModifyCancelStatusChangeResponseMessage();

    private final UserAddressUnlockConfirmMessage userAddressUnlockConfirmMessage = new UserAddressUnlockConfirmMessage();

    private final UserAddressUnlockApproveMessage userAddressUnlockApproveMessage = new UserAddressUnlockApproveMessage();

    private final GiveupConfirmationMessage giveupConfirmationMessage = new GiveupConfirmationMessage();

    private final ErrorResponseMessage errorResponseMessage = new ErrorResponseMessage();

    private final ResetUserPasswordResponseMessage resetUserPasswordResponseMessage = new ResetUserPasswordResponseMessage();

    private final TradeInquiryMessage tradeInquiryMessage = new TradeInquiryMessage();

    private final BoxSignOffMessage boxSignOffMessage = new BoxSignOffMessage();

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
     * @throws omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long transactionCode, DirectBuffer buffer, int offset, int end) {
        if (transactionCode == 2301L) {
            signOnRequestOutMessage.wrap(buffer, offset, end);
            return signOnRequestOutMessage;
        }
        if (transactionCode == 5585L) {
            signOnRequestOutMessage.wrap(buffer, offset, end);
            return signOnRequestOutMessage;
        }
        if (transactionCode == 2321L) {
            signOffRequestOutMessage.wrap(buffer, offset, end);
            return signOffRequestOutMessage;
        }
        if (transactionCode == 1601L) {
            systemInformationOutMessage.wrap(buffer, offset, end);
            return systemInformationOutMessage;
        }
        if (transactionCode == 7321L) {
            systemInformationOutMessage.wrap(buffer, offset, end);
            return systemInformationOutMessage;
        }
        if (transactionCode == 7307L) {
            updateLocalDatabaseHeaderMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseHeaderMessage;
        }
        if (transactionCode == 7308L) {
            updateLocalDatabaseTrailerMessage.wrap(buffer, offset, end);
            return updateLocalDatabaseTrailerMessage;
        }
        if (transactionCode == 5733L) {
            dealerLimitUpdateMessage.wrap(buffer, offset, end);
            return dealerLimitUpdateMessage;
        }
        if (transactionCode == 5772L) {
            spreadOrderLimitUpdateMessage.wrap(buffer, offset, end);
            return spreadOrderLimitUpdateMessage;
        }
        if (transactionCode == 5295L) {
            controlMessageToTraderMessage.wrap(buffer, offset, end);
            return controlMessageToTraderMessage;
        }
        if (transactionCode == 1836L) {
            marketIndexReportMessage.wrap(buffer, offset, end);
            return marketIndexReportMessage;
        }
        if (transactionCode == 7732L) {
            globalIndicesMessage.wrap(buffer, offset, end);
            return globalIndicesMessage;
        }
        if (transactionCode == 7733L) {
            globalContractsMessage.wrap(buffer, offset, end);
            return globalContractsMessage;
        }
        if (transactionCode == 23001L) {
            boxSignOnRequestOutMessage.wrap(buffer, offset, end);
            return boxSignOnRequestOutMessage;
        }
        if (transactionCode == 5294L) {
            contingencyBroadcastMessage.wrap(buffer, offset, end);
            return contingencyBroadcastMessage;
        }
        if (transactionCode == 5745L) {
            collateralUserStatusChangeResponseMessage.wrap(buffer, offset, end);
            return collateralUserStatusChangeResponseMessage;
        }
        if (transactionCode == 5739L) {
            userTradeModifyCancelStatusChangeResponseMessage.wrap(buffer, offset, end);
            return userTradeModifyCancelStatusChangeResponseMessage;
        }
        if (transactionCode == 5428L) {
            userAddressUnlockConfirmMessage.wrap(buffer, offset, end);
            return userAddressUnlockConfirmMessage;
        }
        if (transactionCode == 5483L) {
            userAddressUnlockApproveMessage.wrap(buffer, offset, end);
            return userAddressUnlockApproveMessage;
        }
        if (transactionCode == 5484L) {
            userAddressUnlockApproveMessage.wrap(buffer, offset, end);
            return userAddressUnlockApproveMessage;
        }
        if (transactionCode == 4506L) {
            giveupConfirmationMessage.wrap(buffer, offset, end);
            return giveupConfirmationMessage;
        }
        if (transactionCode == 4507L) {
            giveupConfirmationMessage.wrap(buffer, offset, end);
            return giveupConfirmationMessage;
        }
        if (transactionCode == 2302L) {
            errorResponseMessage.wrap(buffer, offset, end);
            return errorResponseMessage;
        }
        if (transactionCode == 5741L) {
            resetUserPasswordResponseMessage.wrap(buffer, offset, end);
            return resetUserPasswordResponseMessage;
        }
        if (transactionCode == 5441L) {
            tradeInquiryMessage.wrap(buffer, offset, end);
            return tradeInquiryMessage;
        }
        if (transactionCode == 2223L) {
            tradeInquiryMessage.wrap(buffer, offset, end);
            return tradeInquiryMessage;
        }
        if (transactionCode == 20322L) {
            boxSignOffMessage.wrap(buffer, offset, end);
            return boxSignOffMessage;
        }
        return null;
    }
}
