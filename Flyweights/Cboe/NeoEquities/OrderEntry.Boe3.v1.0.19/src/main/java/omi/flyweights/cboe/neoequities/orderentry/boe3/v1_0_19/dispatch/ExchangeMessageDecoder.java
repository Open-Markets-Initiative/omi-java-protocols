package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.dispatch;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.CancelRejectedCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.CarriedRestatementCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.DoneForDayCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.ModifyRejectedCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderAcknowledgementCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderCancelledCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderExecutionCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderModifiedCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderRejectedCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.OrderRestatedCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application.TradeCancelCorrectCaEquitiesV;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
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

    private final OrderAcknowledgementCaEquitiesV orderAcknowledgementCaEquitiesV = new OrderAcknowledgementCaEquitiesV();

    private final OrderRejectedCaEquitiesV orderRejectedCaEquitiesV = new OrderRejectedCaEquitiesV();

    private final OrderModifiedCaEquitiesV orderModifiedCaEquitiesV = new OrderModifiedCaEquitiesV();

    private final ModifyRejectedCaEquitiesV modifyRejectedCaEquitiesV = new ModifyRejectedCaEquitiesV();

    private final OrderRestatedCaEquitiesV orderRestatedCaEquitiesV = new OrderRestatedCaEquitiesV();

    private final OrderExecutionCaEquitiesV orderExecutionCaEquitiesV = new OrderExecutionCaEquitiesV();

    private final OrderCancelledCaEquitiesV orderCancelledCaEquitiesV = new OrderCancelledCaEquitiesV();

    private final CancelRejectedCaEquitiesV cancelRejectedCaEquitiesV = new CancelRejectedCaEquitiesV();

    private final CarriedRestatementCaEquitiesV carriedRestatementCaEquitiesV = new CarriedRestatementCaEquitiesV();

    private final DoneForDayCaEquitiesV doneForDayCaEquitiesV = new DoneForDayCaEquitiesV();

    private final TradeCancelCorrectCaEquitiesV tradeCancelCorrectCaEquitiesV = new TradeCancelCorrectCaEquitiesV();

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
     * @throws omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 6501L) {
            orderAcknowledgementCaEquitiesV.wrap(buffer, offset, end);
            return orderAcknowledgementCaEquitiesV;
        }
        if (exchangeMessageType == 6502L) {
            orderRejectedCaEquitiesV.wrap(buffer, offset, end);
            return orderRejectedCaEquitiesV;
        }
        if (exchangeMessageType == 6503L) {
            orderModifiedCaEquitiesV.wrap(buffer, offset, end);
            return orderModifiedCaEquitiesV;
        }
        if (exchangeMessageType == 6504L) {
            modifyRejectedCaEquitiesV.wrap(buffer, offset, end);
            return modifyRejectedCaEquitiesV;
        }
        if (exchangeMessageType == 6505L) {
            orderRestatedCaEquitiesV.wrap(buffer, offset, end);
            return orderRestatedCaEquitiesV;
        }
        if (exchangeMessageType == 6506L) {
            orderExecutionCaEquitiesV.wrap(buffer, offset, end);
            return orderExecutionCaEquitiesV;
        }
        if (exchangeMessageType == 6507L) {
            orderCancelledCaEquitiesV.wrap(buffer, offset, end);
            return orderCancelledCaEquitiesV;
        }
        if (exchangeMessageType == 6508L) {
            cancelRejectedCaEquitiesV.wrap(buffer, offset, end);
            return cancelRejectedCaEquitiesV;
        }
        if (exchangeMessageType == 6510L) {
            carriedRestatementCaEquitiesV.wrap(buffer, offset, end);
            return carriedRestatementCaEquitiesV;
        }
        if (exchangeMessageType == 6511L) {
            doneForDayCaEquitiesV.wrap(buffer, offset, end);
            return doneForDayCaEquitiesV;
        }
        if (exchangeMessageType == 6512L) {
            tradeCancelCorrectCaEquitiesV.wrap(buffer, offset, end);
            return tradeCancelCorrectCaEquitiesV;
        }
        return null;
    }
}
