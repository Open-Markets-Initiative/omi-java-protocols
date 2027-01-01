package omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.dispatch;

import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.CancelOrderMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.CancelRejectedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.LogoutMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.ModifyOrderMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.NewOrderMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderAcknowledgmentMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderCancelledMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderExecutionMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderModifiedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderRejectedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.OrderRestatedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.PurgeOrderMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.PurgeRejectedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateAcknowledgmentMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.ResetRiskAcknowledgmentMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.RiskResetMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.ShortQuoteUpdateMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.TradeCancelOrCorrectMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.messages.application.UserModifyRejectedMessage;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final QuoteUpdateMessage quoteUpdateMessage = new QuoteUpdateMessage();

    private final ShortQuoteUpdateMessage shortQuoteUpdateMessage = new ShortQuoteUpdateMessage();

    private final PurgeOrderMessage purgeOrderMessage = new PurgeOrderMessage();

    private final RiskResetMessage riskResetMessage = new RiskResetMessage();

    private final OrderAcknowledgmentMessage orderAcknowledgmentMessage = new OrderAcknowledgmentMessage();

    private final QuoteUpdateAcknowledgmentMessage quoteUpdateAcknowledgmentMessage = new QuoteUpdateAcknowledgmentMessage();

    private final OrderRejectedMessage orderRejectedMessage = new OrderRejectedMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final OrderModifiedMessage orderModifiedMessage = new OrderModifiedMessage();

    private final OrderRestatedMessage orderRestatedMessage = new OrderRestatedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final UserModifyRejectedMessage userModifyRejectedMessage = new UserModifyRejectedMessage();

    private final OrderCancelledMessage orderCancelledMessage = new OrderCancelledMessage();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final CancelRejectedMessage cancelRejectedMessage = new CancelRejectedMessage();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final TradeCancelOrCorrectMessage tradeCancelOrCorrectMessage = new TradeCancelOrCorrectMessage();

    private final PurgeRejectedMessage purgeRejectedMessage = new PurgeRejectedMessage();

    private final ResetRiskAcknowledgmentMessage resetRiskAcknowledgmentMessage = new ResetRiskAcknowledgmentMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 56L) {
            newOrderMessage.wrap(buffer, offset, end);
            return newOrderMessage;
        }
        if (messageType == 57L) {
            cancelOrderMessage.wrap(buffer, offset, end);
            return cancelOrderMessage;
        }
        if (messageType == 58L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 85L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (messageType == 89L) {
            shortQuoteUpdateMessage.wrap(buffer, offset, end);
            return shortQuoteUpdateMessage;
        }
        if (messageType == 71L) {
            purgeOrderMessage.wrap(buffer, offset, end);
            return purgeOrderMessage;
        }
        if (messageType == 86L) {
            riskResetMessage.wrap(buffer, offset, end);
            return riskResetMessage;
        }
        if (messageType == 37L) {
            orderAcknowledgmentMessage.wrap(buffer, offset, end);
            return orderAcknowledgmentMessage;
        }
        if (messageType == 81L) {
            quoteUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgmentMessage;
        }
        if (messageType == 38L) {
            orderRejectedMessage.wrap(buffer, offset, end);
            return orderRejectedMessage;
        }
        if (messageType == 88L) {
            quoteUpdateRejectedMessage.wrap(buffer, offset, end);
            return quoteUpdateRejectedMessage;
        }
        if (messageType == 39L) {
            orderModifiedMessage.wrap(buffer, offset, end);
            return orderModifiedMessage;
        }
        if (messageType == 40L) {
            orderRestatedMessage.wrap(buffer, offset, end);
            return orderRestatedMessage;
        }
        if (messageType == 82L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (messageType == 41L) {
            userModifyRejectedMessage.wrap(buffer, offset, end);
            return userModifyRejectedMessage;
        }
        if (messageType == 42L) {
            orderCancelledMessage.wrap(buffer, offset, end);
            return orderCancelledMessage;
        }
        if (messageType == 83L) {
            quoteCancelledMessage.wrap(buffer, offset, end);
            return quoteCancelledMessage;
        }
        if (messageType == 43L) {
            cancelRejectedMessage.wrap(buffer, offset, end);
            return cancelRejectedMessage;
        }
        if (messageType == 84L) {
            quoteExecutionMessage.wrap(buffer, offset, end);
            return quoteExecutionMessage;
        }
        if (messageType == 45L) {
            tradeCancelOrCorrectMessage.wrap(buffer, offset, end);
            return tradeCancelOrCorrectMessage;
        }
        if (messageType == 72L) {
            purgeRejectedMessage.wrap(buffer, offset, end);
            return purgeRejectedMessage;
        }
        if (messageType == 87L) {
            resetRiskAcknowledgmentMessage.wrap(buffer, offset, end);
            return resetRiskAcknowledgmentMessage;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        if (messageType == 44L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        return null;
    }
}
