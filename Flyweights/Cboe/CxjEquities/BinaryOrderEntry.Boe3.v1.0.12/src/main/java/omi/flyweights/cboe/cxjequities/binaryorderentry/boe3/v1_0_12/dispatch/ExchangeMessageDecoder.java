package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.dispatch;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.CancelRejectedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.ModifyRejectedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderAcknowledgementJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderCancelledJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderExecutionJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderModifiedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderRejectedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.OrderRestatedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.PurgeAcknowledgementJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application.PurgeRejectedJpEquitiesV;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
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

    private final OrderAcknowledgementJpEquitiesV orderAcknowledgementJpEquitiesV = new OrderAcknowledgementJpEquitiesV();

    private final OrderRejectedJpEquitiesV orderRejectedJpEquitiesV = new OrderRejectedJpEquitiesV();

    private final OrderModifiedJpEquitiesV orderModifiedJpEquitiesV = new OrderModifiedJpEquitiesV();

    private final ModifyRejectedJpEquitiesV modifyRejectedJpEquitiesV = new ModifyRejectedJpEquitiesV();

    private final OrderRestatedJpEquitiesV orderRestatedJpEquitiesV = new OrderRestatedJpEquitiesV();

    private final OrderExecutionJpEquitiesV orderExecutionJpEquitiesV = new OrderExecutionJpEquitiesV();

    private final OrderCancelledJpEquitiesV orderCancelledJpEquitiesV = new OrderCancelledJpEquitiesV();

    private final CancelRejectedJpEquitiesV cancelRejectedJpEquitiesV = new CancelRejectedJpEquitiesV();

    private final PurgeAcknowledgementJpEquitiesV purgeAcknowledgementJpEquitiesV = new PurgeAcknowledgementJpEquitiesV();

    private final PurgeRejectedJpEquitiesV purgeRejectedJpEquitiesV = new PurgeRejectedJpEquitiesV();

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
     * @throws omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 5501L) {
            orderAcknowledgementJpEquitiesV.wrap(buffer, offset, end);
            return orderAcknowledgementJpEquitiesV;
        }
        if (exchangeMessageType == 5502L) {
            orderRejectedJpEquitiesV.wrap(buffer, offset, end);
            return orderRejectedJpEquitiesV;
        }
        if (exchangeMessageType == 5503L) {
            orderModifiedJpEquitiesV.wrap(buffer, offset, end);
            return orderModifiedJpEquitiesV;
        }
        if (exchangeMessageType == 5504L) {
            modifyRejectedJpEquitiesV.wrap(buffer, offset, end);
            return modifyRejectedJpEquitiesV;
        }
        if (exchangeMessageType == 5505L) {
            orderRestatedJpEquitiesV.wrap(buffer, offset, end);
            return orderRestatedJpEquitiesV;
        }
        if (exchangeMessageType == 5506L) {
            orderExecutionJpEquitiesV.wrap(buffer, offset, end);
            return orderExecutionJpEquitiesV;
        }
        if (exchangeMessageType == 5507L) {
            orderCancelledJpEquitiesV.wrap(buffer, offset, end);
            return orderCancelledJpEquitiesV;
        }
        if (exchangeMessageType == 5508L) {
            cancelRejectedJpEquitiesV.wrap(buffer, offset, end);
            return cancelRejectedJpEquitiesV;
        }
        if (exchangeMessageType == 5510L) {
            purgeAcknowledgementJpEquitiesV.wrap(buffer, offset, end);
            return purgeAcknowledgementJpEquitiesV;
        }
        if (exchangeMessageType == 5511L) {
            purgeRejectedJpEquitiesV.wrap(buffer, offset, end);
            return purgeRejectedJpEquitiesV;
        }
        return null;
    }
}
