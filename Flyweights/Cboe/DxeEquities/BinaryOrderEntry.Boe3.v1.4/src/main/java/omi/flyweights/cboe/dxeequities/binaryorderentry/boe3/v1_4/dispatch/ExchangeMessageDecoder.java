package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.dispatch;

import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.CancelRejectedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.DoneForDayEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.ModifyRejectedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderAcknowledgementEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderCancelledEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderExecutionEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderModifiedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderRejectedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.OrderRestatedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeAcknowledgementEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeRejectedEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.PurgeResetAcknowledgementEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.application.TradeCancelCorrectEuEquitiesV;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Exchange Message selects by Exchange Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ExchangeMessageDecoder {

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final LogoutResponseMessage logoutResponseMessage = new LogoutResponseMessage();

    private final OrderAcknowledgementEuEquitiesV orderAcknowledgementEuEquitiesV = new OrderAcknowledgementEuEquitiesV();

    private final OrderRejectedEuEquitiesV orderRejectedEuEquitiesV = new OrderRejectedEuEquitiesV();

    private final OrderCancelledEuEquitiesV orderCancelledEuEquitiesV = new OrderCancelledEuEquitiesV();

    private final CancelRejectedEuEquitiesV cancelRejectedEuEquitiesV = new CancelRejectedEuEquitiesV();

    private final OrderModifiedEuEquitiesV orderModifiedEuEquitiesV = new OrderModifiedEuEquitiesV();

    private final ModifyRejectedEuEquitiesV modifyRejectedEuEquitiesV = new ModifyRejectedEuEquitiesV();

    private final OrderExecutionEuEquitiesV orderExecutionEuEquitiesV = new OrderExecutionEuEquitiesV();

    private final PurgeAcknowledgementEuEquitiesV purgeAcknowledgementEuEquitiesV = new PurgeAcknowledgementEuEquitiesV();

    private final PurgeRejectedEuEquitiesV purgeRejectedEuEquitiesV = new PurgeRejectedEuEquitiesV();

    private final OrderRestatedEuEquitiesV orderRestatedEuEquitiesV = new OrderRestatedEuEquitiesV();

    private final TradeCancelCorrectEuEquitiesV tradeCancelCorrectEuEquitiesV = new TradeCancelCorrectEuEquitiesV();

    private final DoneForDayEuEquitiesV doneForDayEuEquitiesV = new DoneForDayEuEquitiesV();

    private final PurgeResetAcknowledgementEuEquitiesV purgeResetAcknowledgementEuEquitiesV = new PurgeResetAcknowledgementEuEquitiesV();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ExchangeMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param exchangeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long exchangeMessageType, DirectBuffer buffer, int offset, int end) {
        if (exchangeMessageType == 501L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (exchangeMessageType == 503L) {
            logoutResponseMessage.wrap(buffer, offset, end);
            return logoutResponseMessage;
        }
        if (exchangeMessageType == 7501L) {
            orderAcknowledgementEuEquitiesV.wrap(buffer, offset, end);
            return orderAcknowledgementEuEquitiesV;
        }
        if (exchangeMessageType == 7502L) {
            orderRejectedEuEquitiesV.wrap(buffer, offset, end);
            return orderRejectedEuEquitiesV;
        }
        if (exchangeMessageType == 7506L) {
            orderCancelledEuEquitiesV.wrap(buffer, offset, end);
            return orderCancelledEuEquitiesV;
        }
        if (exchangeMessageType == 7507L) {
            cancelRejectedEuEquitiesV.wrap(buffer, offset, end);
            return cancelRejectedEuEquitiesV;
        }
        if (exchangeMessageType == 7503L) {
            orderModifiedEuEquitiesV.wrap(buffer, offset, end);
            return orderModifiedEuEquitiesV;
        }
        if (exchangeMessageType == 7504L) {
            modifyRejectedEuEquitiesV.wrap(buffer, offset, end);
            return modifyRejectedEuEquitiesV;
        }
        if (exchangeMessageType == 7505L) {
            orderExecutionEuEquitiesV.wrap(buffer, offset, end);
            return orderExecutionEuEquitiesV;
        }
        if (exchangeMessageType == 7509L) {
            purgeAcknowledgementEuEquitiesV.wrap(buffer, offset, end);
            return purgeAcknowledgementEuEquitiesV;
        }
        if (exchangeMessageType == 7510L) {
            purgeRejectedEuEquitiesV.wrap(buffer, offset, end);
            return purgeRejectedEuEquitiesV;
        }
        if (exchangeMessageType == 7511L) {
            orderRestatedEuEquitiesV.wrap(buffer, offset, end);
            return orderRestatedEuEquitiesV;
        }
        if (exchangeMessageType == 7508L) {
            tradeCancelCorrectEuEquitiesV.wrap(buffer, offset, end);
            return tradeCancelCorrectEuEquitiesV;
        }
        if (exchangeMessageType == 7512L) {
            doneForDayEuEquitiesV.wrap(buffer, offset, end);
            return doneForDayEuEquitiesV;
        }
        if (exchangeMessageType == 7513L) {
            purgeResetAcknowledgementEuEquitiesV.wrap(buffer, offset, end);
            return purgeResetAcknowledgementEuEquitiesV;
        }
        return null;
    }
}
