package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.dispatch;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.CancelRejectedAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.CarriedRestatementAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.DoneForDayAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.ExecutionRestatementAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.ModifyRejectedAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderAcknowledgementAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderCancelledAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderExecutionAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderModifiedAuEquitiesV1;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderModifiedAuEquitiesV2;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderRejectedAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.OrderRestatedAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.PurgeAcknowledgementAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.PurgeRejectedAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application.TradeCancelCorrectAuEquitiesV;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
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

    private final OrderAcknowledgementAuEquitiesV orderAcknowledgementAuEquitiesV = new OrderAcknowledgementAuEquitiesV();

    private final OrderRejectedAuEquitiesV orderRejectedAuEquitiesV = new OrderRejectedAuEquitiesV();

    private final OrderModifiedAuEquitiesV1 orderModifiedAuEquitiesV1 = new OrderModifiedAuEquitiesV1();

    private final ModifyRejectedAuEquitiesV modifyRejectedAuEquitiesV = new ModifyRejectedAuEquitiesV();

    private final OrderRestatedAuEquitiesV orderRestatedAuEquitiesV = new OrderRestatedAuEquitiesV();

    private final OrderExecutionAuEquitiesV orderExecutionAuEquitiesV = new OrderExecutionAuEquitiesV();

    private final OrderCancelledAuEquitiesV orderCancelledAuEquitiesV = new OrderCancelledAuEquitiesV();

    private final CancelRejectedAuEquitiesV cancelRejectedAuEquitiesV = new CancelRejectedAuEquitiesV();

    private final ExecutionRestatementAuEquitiesV executionRestatementAuEquitiesV = new ExecutionRestatementAuEquitiesV();

    private final PurgeAcknowledgementAuEquitiesV purgeAcknowledgementAuEquitiesV = new PurgeAcknowledgementAuEquitiesV();

    private final PurgeRejectedAuEquitiesV purgeRejectedAuEquitiesV = new PurgeRejectedAuEquitiesV();

    private final TradeCancelCorrectAuEquitiesV tradeCancelCorrectAuEquitiesV = new TradeCancelCorrectAuEquitiesV();

    private final OrderModifiedAuEquitiesV2 orderModifiedAuEquitiesV2 = new OrderModifiedAuEquitiesV2();

    private final CarriedRestatementAuEquitiesV carriedRestatementAuEquitiesV = new CarriedRestatementAuEquitiesV();

    private final DoneForDayAuEquitiesV doneForDayAuEquitiesV = new DoneForDayAuEquitiesV();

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
     * @throws omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 3501L) {
            orderAcknowledgementAuEquitiesV.wrap(buffer, offset, end);
            return orderAcknowledgementAuEquitiesV;
        }
        if (exchangeMessageType == 3502L) {
            orderRejectedAuEquitiesV.wrap(buffer, offset, end);
            return orderRejectedAuEquitiesV;
        }
        if (exchangeMessageType == 3503L) {
            orderModifiedAuEquitiesV1.wrap(buffer, offset, end);
            return orderModifiedAuEquitiesV1;
        }
        if (exchangeMessageType == 3504L) {
            modifyRejectedAuEquitiesV.wrap(buffer, offset, end);
            return modifyRejectedAuEquitiesV;
        }
        if (exchangeMessageType == 3505L) {
            orderRestatedAuEquitiesV.wrap(buffer, offset, end);
            return orderRestatedAuEquitiesV;
        }
        if (exchangeMessageType == 3506L) {
            orderExecutionAuEquitiesV.wrap(buffer, offset, end);
            return orderExecutionAuEquitiesV;
        }
        if (exchangeMessageType == 3507L) {
            orderCancelledAuEquitiesV.wrap(buffer, offset, end);
            return orderCancelledAuEquitiesV;
        }
        if (exchangeMessageType == 3508L) {
            cancelRejectedAuEquitiesV.wrap(buffer, offset, end);
            return cancelRejectedAuEquitiesV;
        }
        if (exchangeMessageType == 3509L) {
            executionRestatementAuEquitiesV.wrap(buffer, offset, end);
            return executionRestatementAuEquitiesV;
        }
        if (exchangeMessageType == 3510L) {
            purgeAcknowledgementAuEquitiesV.wrap(buffer, offset, end);
            return purgeAcknowledgementAuEquitiesV;
        }
        if (exchangeMessageType == 3511L) {
            purgeRejectedAuEquitiesV.wrap(buffer, offset, end);
            return purgeRejectedAuEquitiesV;
        }
        if (exchangeMessageType == 3512L) {
            tradeCancelCorrectAuEquitiesV.wrap(buffer, offset, end);
            return tradeCancelCorrectAuEquitiesV;
        }
        if (exchangeMessageType == 3513L) {
            orderModifiedAuEquitiesV2.wrap(buffer, offset, end);
            return orderModifiedAuEquitiesV2;
        }
        if (exchangeMessageType == 3514L) {
            carriedRestatementAuEquitiesV.wrap(buffer, offset, end);
            return carriedRestatementAuEquitiesV;
        }
        if (exchangeMessageType == 3515L) {
            doneForDayAuEquitiesV.wrap(buffer, offset, end);
            return doneForDayAuEquitiesV;
        }
        return null;
    }
}
