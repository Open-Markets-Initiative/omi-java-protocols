package omi.nse.nseix.orderentry.nnfdirect.v1_12.dispatch;

import java.util.Optional;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BranchOrderValueLimitUpdateRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.DownloadRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NormalOrderLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.PriceModificationMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOnRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderEntryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.HeartbeatMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.SignOffRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Selects the message a Client Message Payload branch holds by its Transaction Code.
 *
 * <p>Messages it may select that this library does not decode: OrderEntryRequestMessage, OrderModificationRequestMessage, OrderCancellationRequestMessage, KillSwitchRequestMessage.</p>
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
