package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.BranchOrderValueLimitUpdateRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.DownloadRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.KillSwitchRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.NormalOrderLimitUpdateMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderCancellationRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderEntryRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.OrderModificationRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.PriceModificationMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOnRequestInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderEntryRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.HeartbeatMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.session.SignOffRequestInMessage;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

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
        } else if (transactionCode == 2320L) {
            message = new SignOffRequestInMessage();
        } else if (transactionCode == 1600L) {
            message = new SystemInformationInMessage();
        } else if (transactionCode == 7300L) {
            message = new UpdateLocalDatabaseInMessage();
        } else if (transactionCode == 7000L) {
            message = new DownloadRequestMessage();
        } else if (transactionCode == 2000L) {
            message = new OrderEntryRequestMessage();
        } else if (transactionCode == 2082L) {
            message = new OrderEntryRequestMessage();
        } else if (transactionCode == 2040L) {
            message = new OrderModificationRequestMessage();
        } else if (transactionCode == 2084L) {
            message = new OrderModificationRequestMessage();
        } else if (transactionCode == 2070L) {
            message = new OrderCancellationRequestMessage();
        } else if (transactionCode == 2086L) {
            message = new OrderCancellationRequestMessage();
        } else if (transactionCode == 2062L) {
            message = new KillSwitchRequestMessage();
        } else if (transactionCode == 2013L) {
            message = new PriceModificationMessage();
        } else if (transactionCode == 5440L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 5445L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 5448L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 5451L) {
            message = new TradeInquiryMessage();
        } else if (transactionCode == 2100L) {
            message = new SpreadOrderEntryRequestMessage();
        } else if (transactionCode == 2102L) {
            message = new SpreadOrderEntryRequestMessage();
        } else if (transactionCode == 2104L) {
            message = new SpreadOrderEntryRequestMessage();
        } else if (transactionCode == 2106L) {
            message = new SpreadOrderEntryRequestMessage();
        } else if (transactionCode == 2118L) {
            message = new SpreadOrderEntryRequestMessage();
        } else if (transactionCode == 1684L) {
            message = new MbaInquiryRequestMessage();
        } else if (transactionCode == 1686L) {
            message = new MbaInquiryRequestMessage();
        } else if (transactionCode == 1688L) {
            message = new MbaInquiryRequestMessage();
        } else if (transactionCode == 2400L) {
            message = new GatewayRouterRequestMessage();
        } else if (transactionCode == 23008L) {
            message = new SecureBoxRegistrationRequestInMessage();
        } else if (transactionCode == 23000L) {
            message = new BoxSignOnRequestInMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else if (transactionCode == 5716L) {
            message = new BranchOrderValueLimitUpdateRequestMessage();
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
        } else if (transactionCode == 1242L) {
            message = new NltOrderInquiryRequestMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
