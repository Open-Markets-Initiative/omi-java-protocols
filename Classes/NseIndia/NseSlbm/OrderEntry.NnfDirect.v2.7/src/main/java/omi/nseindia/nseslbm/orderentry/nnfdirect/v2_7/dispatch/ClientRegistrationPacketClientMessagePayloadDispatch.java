package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.dispatch;

import java.util.Optional;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.BoxSignOnRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.GatewayRouterRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.LogonRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.MessageDownloadRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderCancellationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderEntryRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.OrderModificationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeCancellationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.TradeModificationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.HeartbeatMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.LogoffRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.session.SystemInformationRequestMessage;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;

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
            message = new LogonRequestMessage();
        } else if (transactionCode == 1600L) {
            message = new SystemInformationRequestMessage();
        } else if (transactionCode == 7300L) {
            message = new UpdateLocalDatabaseRequestMessage();
        } else if (transactionCode == 7000L) {
            message = new MessageDownloadRequestMessage();
        } else if (transactionCode == 2320L) {
            message = new LogoffRequestMessage();
        } else if (transactionCode == 2000L) {
            message = new OrderEntryRequestMessage();
        } else if (transactionCode == 2040L) {
            message = new OrderModificationRequestMessage();
        } else if (transactionCode == 2070L) {
            message = new OrderCancellationRequestMessage();
        } else if (transactionCode == 5440L) {
            message = new TradeCancellationRequestMessage();
        } else if (transactionCode == 5445L) {
            message = new TradeModificationRequestMessage();
        } else if (transactionCode == 2400L) {
            message = new GatewayRouterRequestMessage();
        } else if (transactionCode == 23008L) {
            message = new SecureBoxRegistrationRequestMessage();
        } else if (transactionCode == 23000L) {
            message = new BoxSignOnRequestMessage();
        } else if (transactionCode == 23506L) {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
