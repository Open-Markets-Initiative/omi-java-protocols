package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.dispatch;

import java.util.Optional;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.CancelRejectedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.DoneForDayEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.ModifyRejectedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderAcknowledgementEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderCancelledEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderExecutionEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderModifiedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderRejectedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderRestatedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeAcknowledgementEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeRejectedEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeResetAcknowledgementEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.TradeCancelCorrectEuEquitiesV;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LoginResponseMessage;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LogoutResponseMessage;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.ReplayComplete;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.ServerHeartbeat;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.Message;

/**
 * Selects the message a Exchange Message branch holds by its Exchange Message Type.
 */
public final class ExchangeMessageDispatch {

    private ExchangeMessageDispatch() {
    }

    /**
     * Decodes the message a Exchange Message Type selects.
     *
     * @param exchangeMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long exchangeMessageType, byte[] data, int offset, int end) {
        Message message;
        if (exchangeMessageType == 501L) {
            message = new LoginResponseMessage();
        } else if (exchangeMessageType == 502L) {
            message = new ReplayComplete();
        } else if (exchangeMessageType == 503L) {
            message = new LogoutResponseMessage();
        } else if (exchangeMessageType == 504L) {
            message = new ServerHeartbeat();
        } else if (exchangeMessageType == 7501L) {
            message = new OrderAcknowledgementEuEquitiesV();
        } else if (exchangeMessageType == 7502L) {
            message = new OrderRejectedEuEquitiesV();
        } else if (exchangeMessageType == 7506L) {
            message = new OrderCancelledEuEquitiesV();
        } else if (exchangeMessageType == 7507L) {
            message = new CancelRejectedEuEquitiesV();
        } else if (exchangeMessageType == 7503L) {
            message = new OrderModifiedEuEquitiesV();
        } else if (exchangeMessageType == 7504L) {
            message = new ModifyRejectedEuEquitiesV();
        } else if (exchangeMessageType == 7505L) {
            message = new OrderExecutionEuEquitiesV();
        } else if (exchangeMessageType == 7509L) {
            message = new PurgeAcknowledgementEuEquitiesV();
        } else if (exchangeMessageType == 7510L) {
            message = new PurgeRejectedEuEquitiesV();
        } else if (exchangeMessageType == 7511L) {
            message = new OrderRestatedEuEquitiesV();
        } else if (exchangeMessageType == 7508L) {
            message = new TradeCancelCorrectEuEquitiesV();
        } else if (exchangeMessageType == 7512L) {
            message = new DoneForDayEuEquitiesV();
        } else if (exchangeMessageType == 7513L) {
            message = new PurgeResetAcknowledgementEuEquitiesV();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
