package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.dispatch;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.CancelOrderV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.CancelRejectedV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.ComplexInstrumentRejectedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.CrossOrderRejectedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.LogoutMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.ModifyOrderV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.NewOrderV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderAcknowledgmentV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderCancelledV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderExecutionV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderModifiedV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderRejectedV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.OrderRestatedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.PurgeRejectedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteUpdateAcknowledgmentMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.ResetRiskAcknowledgmentMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.ResetRiskMessage;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.TradeCancelOrCorrectV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.TradeCaptureReportV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.messages.application.UserModifyRejectedV2Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final NewOrderV2Message newOrderV2Message = new NewOrderV2Message();

    private final CancelOrderV2Message cancelOrderV2Message = new CancelOrderV2Message();

    private final ModifyOrderV2Message modifyOrderV2Message = new ModifyOrderV2Message();

    private final QuoteUpdateMessage quoteUpdateMessage = new QuoteUpdateMessage();

    private final ResetRiskMessage resetRiskMessage = new ResetRiskMessage();

    private final TradeCaptureReportV2Message tradeCaptureReportV2Message = new TradeCaptureReportV2Message();

    private final OrderAcknowledgmentV2Message orderAcknowledgmentV2Message = new OrderAcknowledgmentV2Message();

    private final QuoteUpdateAcknowledgmentMessage quoteUpdateAcknowledgmentMessage = new QuoteUpdateAcknowledgmentMessage();

    private final OrderRejectedV2Message orderRejectedV2Message = new OrderRejectedV2Message();

    private final CrossOrderRejectedMessage crossOrderRejectedMessage = new CrossOrderRejectedMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final OrderModifiedV2Message orderModifiedV2Message = new OrderModifiedV2Message();

    private final OrderRestatedMessage orderRestatedMessage = new OrderRestatedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final UserModifyRejectedV2Message userModifyRejectedV2Message = new UserModifyRejectedV2Message();

    private final OrderCancelledV2Message orderCancelledV2Message = new OrderCancelledV2Message();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final CancelRejectedV2Message cancelRejectedV2Message = new CancelRejectedV2Message();

    private final OrderExecutionV2Message orderExecutionV2Message = new OrderExecutionV2Message();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final TradeCancelOrCorrectV2Message tradeCancelOrCorrectV2Message = new TradeCancelOrCorrectV2Message();

    private final PurgeRejectedMessage purgeRejectedMessage = new PurgeRejectedMessage();

    private final ResetRiskAcknowledgmentMessage resetRiskAcknowledgmentMessage = new ResetRiskAcknowledgmentMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

    private final ComplexInstrumentRejectedMessage complexInstrumentRejectedMessage = new ComplexInstrumentRejectedMessage();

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
     * @throws omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 56L) {
            newOrderV2Message.wrap(buffer, offset, end);
            return newOrderV2Message;
        }
        if (messageType == 57L) {
            cancelOrderV2Message.wrap(buffer, offset, end);
            return cancelOrderV2Message;
        }
        if (messageType == 58L) {
            modifyOrderV2Message.wrap(buffer, offset, end);
            return modifyOrderV2Message;
        }
        if (messageType == 123L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (messageType == 86L) {
            resetRiskMessage.wrap(buffer, offset, end);
            return resetRiskMessage;
        }
        if (messageType == 60L) {
            tradeCaptureReportV2Message.wrap(buffer, offset, end);
            return tradeCaptureReportV2Message;
        }
        if (messageType == 37L) {
            orderAcknowledgmentV2Message.wrap(buffer, offset, end);
            return orderAcknowledgmentV2Message;
        }
        if (messageType == 125L) {
            quoteUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgmentMessage;
        }
        if (messageType == 38L) {
            orderRejectedV2Message.wrap(buffer, offset, end);
            return orderRejectedV2Message;
        }
        if (messageType == 126L) {
            crossOrderRejectedMessage.wrap(buffer, offset, end);
            return crossOrderRejectedMessage;
        }
        if (messageType == 127L) {
            quoteUpdateRejectedMessage.wrap(buffer, offset, end);
            return quoteUpdateRejectedMessage;
        }
        if (messageType == 39L) {
            orderModifiedV2Message.wrap(buffer, offset, end);
            return orderModifiedV2Message;
        }
        if (messageType == 40L) {
            orderRestatedMessage.wrap(buffer, offset, end);
            return orderRestatedMessage;
        }
        if (messageType == 128L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (messageType == 41L) {
            userModifyRejectedV2Message.wrap(buffer, offset, end);
            return userModifyRejectedV2Message;
        }
        if (messageType == 42L) {
            orderCancelledV2Message.wrap(buffer, offset, end);
            return orderCancelledV2Message;
        }
        if (messageType == 129L) {
            quoteCancelledMessage.wrap(buffer, offset, end);
            return quoteCancelledMessage;
        }
        if (messageType == 43L) {
            cancelRejectedV2Message.wrap(buffer, offset, end);
            return cancelRejectedV2Message;
        }
        if (messageType == 44L) {
            orderExecutionV2Message.wrap(buffer, offset, end);
            return orderExecutionV2Message;
        }
        if (messageType == 131L) {
            quoteExecutionMessage.wrap(buffer, offset, end);
            return quoteExecutionMessage;
        }
        if (messageType == 45L) {
            tradeCancelOrCorrectV2Message.wrap(buffer, offset, end);
            return tradeCancelOrCorrectV2Message;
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
        if (messageType == 78L) {
            complexInstrumentRejectedMessage.wrap(buffer, offset, end);
            return complexInstrumentRejectedMessage;
        }
        return null;
    }
}
