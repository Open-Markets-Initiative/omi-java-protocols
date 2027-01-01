package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOffMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOnRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.BranchOrderValueLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.DownloadRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ExchangePortfolioRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.KillSwitchRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.NormalOrderLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderCancellationRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderEntryRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderModificationRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.PriceModificationMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.ResetUserPasswordMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOnRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SpreadOrderEntryMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.SystemInformationInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeInquiryMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.session.HeartbeatMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.messages.session.SignOffRequestInMessage;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50.types.Message;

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
        if (transactionCode == 2300L) {
            message = new SignOnRequestInMessage();
        } else if (transactionCode == 5584L) {
            message = new SignOnRequestInMessage();
        } else if (transactionCode == 1600L) {
            message = new SystemInformationInMessage();
        } else if (transactionCode == 2400L) {
            message = new GatewayRouterRequestMessage();
        } else if (transactionCode == 2320L) {
            message = new SignOffRequestInMessage();
        } else if (transactionCode == 7300L) {
            message = new UpdateLocalDatabaseInMessage();
        } else if (transactionCode == 7000L) {
            message = new DownloadRequestMessage();
        } else if (transactionCode == 2000L) {
            message = new OrderEntryRequestMessage();
        } else if (transactionCode == 2040L) {
            message = new OrderModificationRequestMessage();
        } else if (transactionCode == 2070L) {
            message = new OrderCancellationRequestMessage();
        } else if (transactionCode == 2062L) {
            message = new KillSwitchRequestMessage();
        } else if (transactionCode == 2013L) {
            message = new PriceModificationMessage();
        } else if (transactionCode == 20406L) {
            message = new PriceModificationMessage();
        } else if (transactionCode == 5445L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 5440L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 2100L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 2102L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 2104L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 2106L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 2118L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 20408L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 20410L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 20412L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 20414L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 20416L) {
            message = new SpreadOrderEntryMessage();
        } else if (transactionCode == 23008L) {
            message = new SecureBoxRegistrationRequestInMessage();
        } else if (transactionCode == 23000L) {
            message = new BoxSignOnRequestInMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else if (transactionCode == 20322L) {
            message = new BoxSignOffMessage();
        } else if (transactionCode == 5716L) {
            message = new BranchOrderValueLimitUpdateMessage();
        } else if (transactionCode == 5730L) {
            message = new UserOrderValueLimitUpdateMessage();
        } else if (transactionCode == 5732L) {
            message = new NormalOrderLimitUpdateMessage();
        } else if (transactionCode == 5771L) {
            message = new NormalOrderLimitUpdateMessage();
        } else if (transactionCode == 5740L) {
            message = new ResetUserPasswordMessage();
        } else if (transactionCode == 5744L) {
            message = new CollateralUserStatusChangeRequestMessage();
        } else if (transactionCode == 5738L) {
            message = new UserTradeModifyCancelStatusChangeRequestMessage();
        } else if (transactionCode == 5427L) {
            message = new UserAddressUnlockRequestMessage();
        } else if (transactionCode == 1775L) {
            message = new ExchangePortfolioRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
