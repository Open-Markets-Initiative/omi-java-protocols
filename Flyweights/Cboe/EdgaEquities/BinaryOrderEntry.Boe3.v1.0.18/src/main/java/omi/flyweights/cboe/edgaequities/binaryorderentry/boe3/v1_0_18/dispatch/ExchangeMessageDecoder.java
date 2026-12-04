package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.dispatch;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.CancelRejectedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.ModifyRejectedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderAcknowledgementUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderCancelledUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderExecutionUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderModifiedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderRejectedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.OrderRestatedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.PurgeAcknowledgementUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.PurgeRejectedUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.ResetRiskAcknowledgementUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application.TradeCancelCorrectUsEquitiesV;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Message;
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

    private final OrderAcknowledgementUsEquitiesV orderAcknowledgementUsEquitiesV = new OrderAcknowledgementUsEquitiesV();

    private final OrderRejectedUsEquitiesV orderRejectedUsEquitiesV = new OrderRejectedUsEquitiesV();

    private final OrderModifiedUsEquitiesV orderModifiedUsEquitiesV = new OrderModifiedUsEquitiesV();

    private final OrderRestatedUsEquitiesV orderRestatedUsEquitiesV = new OrderRestatedUsEquitiesV();

    private final ModifyRejectedUsEquitiesV modifyRejectedUsEquitiesV = new ModifyRejectedUsEquitiesV();

    private final OrderCancelledUsEquitiesV orderCancelledUsEquitiesV = new OrderCancelledUsEquitiesV();

    private final CancelRejectedUsEquitiesV cancelRejectedUsEquitiesV = new CancelRejectedUsEquitiesV();

    private final OrderExecutionUsEquitiesV orderExecutionUsEquitiesV = new OrderExecutionUsEquitiesV();

    private final TradeCancelCorrectUsEquitiesV tradeCancelCorrectUsEquitiesV = new TradeCancelCorrectUsEquitiesV();

    private final PurgeRejectedUsEquitiesV purgeRejectedUsEquitiesV = new PurgeRejectedUsEquitiesV();

    private final ResetRiskAcknowledgementUsEquitiesV resetRiskAcknowledgementUsEquitiesV = new ResetRiskAcknowledgementUsEquitiesV();

    private final PurgeAcknowledgementUsEquitiesV purgeAcknowledgementUsEquitiesV = new PurgeAcknowledgementUsEquitiesV();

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
     * @throws omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 4501L) {
            orderAcknowledgementUsEquitiesV.wrap(buffer, offset, end);
            return orderAcknowledgementUsEquitiesV;
        }
        if (exchangeMessageType == 4502L) {
            orderRejectedUsEquitiesV.wrap(buffer, offset, end);
            return orderRejectedUsEquitiesV;
        }
        if (exchangeMessageType == 4503L) {
            orderModifiedUsEquitiesV.wrap(buffer, offset, end);
            return orderModifiedUsEquitiesV;
        }
        if (exchangeMessageType == 4505L) {
            orderRestatedUsEquitiesV.wrap(buffer, offset, end);
            return orderRestatedUsEquitiesV;
        }
        if (exchangeMessageType == 4504L) {
            modifyRejectedUsEquitiesV.wrap(buffer, offset, end);
            return modifyRejectedUsEquitiesV;
        }
        if (exchangeMessageType == 4506L) {
            orderCancelledUsEquitiesV.wrap(buffer, offset, end);
            return orderCancelledUsEquitiesV;
        }
        if (exchangeMessageType == 4507L) {
            cancelRejectedUsEquitiesV.wrap(buffer, offset, end);
            return cancelRejectedUsEquitiesV;
        }
        if (exchangeMessageType == 4508L) {
            orderExecutionUsEquitiesV.wrap(buffer, offset, end);
            return orderExecutionUsEquitiesV;
        }
        if (exchangeMessageType == 4509L) {
            tradeCancelCorrectUsEquitiesV.wrap(buffer, offset, end);
            return tradeCancelCorrectUsEquitiesV;
        }
        if (exchangeMessageType == 4512L) {
            purgeRejectedUsEquitiesV.wrap(buffer, offset, end);
            return purgeRejectedUsEquitiesV;
        }
        if (exchangeMessageType == 4510L) {
            resetRiskAcknowledgementUsEquitiesV.wrap(buffer, offset, end);
            return resetRiskAcknowledgementUsEquitiesV;
        }
        if (exchangeMessageType == 4511L) {
            purgeAcknowledgementUsEquitiesV.wrap(buffer, offset, end);
            return purgeAcknowledgementUsEquitiesV;
        }
        return null;
    }
}
