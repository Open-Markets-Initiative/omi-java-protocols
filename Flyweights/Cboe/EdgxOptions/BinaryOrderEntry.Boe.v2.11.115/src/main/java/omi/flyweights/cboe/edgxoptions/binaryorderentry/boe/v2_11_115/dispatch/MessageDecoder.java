package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.dispatch;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.AddFloorTradeMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.AddFloorTradeRejectedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.ComplexQuoteExecutionMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.ComplexQuoteUpdateMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.ComplexQuoteUpdateShortMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.DeleteFloorTradeAcknowledgementMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.DeleteFloorTradeMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.DeleteFloorTradeRejectedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.FloorTradeConfirmationMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.FloorTradeConfirmationRejectedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.FloorTradeNotificationMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.LoginRequestMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.LogoutMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteUpdateAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.QuoteUpdateShortMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.ResetRiskAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application.ResetRiskMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final QuoteUpdateMessage quoteUpdateMessage = new QuoteUpdateMessage();

    private final QuoteUpdateShortMessage quoteUpdateShortMessage = new QuoteUpdateShortMessage();

    private final ComplexQuoteUpdateMessage complexQuoteUpdateMessage = new ComplexQuoteUpdateMessage();

    private final ComplexQuoteUpdateShortMessage complexQuoteUpdateShortMessage = new ComplexQuoteUpdateShortMessage();

    private final ResetRiskMessage resetRiskMessage = new ResetRiskMessage();

    private final AddFloorTradeMessage addFloorTradeMessage = new AddFloorTradeMessage();

    private final FloorTradeConfirmationMessage floorTradeConfirmationMessage = new FloorTradeConfirmationMessage();

    private final DeleteFloorTradeMessage deleteFloorTradeMessage = new DeleteFloorTradeMessage();

    private final QuoteUpdateAcknowledgmentMessage quoteUpdateAcknowledgmentMessage = new QuoteUpdateAcknowledgmentMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final ComplexQuoteExecutionMessage complexQuoteExecutionMessage = new ComplexQuoteExecutionMessage();

    private final ResetRiskAcknowledgmentMessage resetRiskAcknowledgmentMessage = new ResetRiskAcknowledgmentMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

    private final FloorTradeNotificationMessage floorTradeNotificationMessage = new FloorTradeNotificationMessage();

    private final AddFloorTradeRejectedMessage addFloorTradeRejectedMessage = new AddFloorTradeRejectedMessage();

    private final FloorTradeConfirmationRejectedMessage floorTradeConfirmationRejectedMessage = new FloorTradeConfirmationRejectedMessage();

    private final DeleteFloorTradeRejectedMessage deleteFloorTradeRejectedMessage = new DeleteFloorTradeRejectedMessage();

    private final DeleteFloorTradeAcknowledgementMessage deleteFloorTradeAcknowledgementMessage = new DeleteFloorTradeAcknowledgementMessage();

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
     * @throws omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 55L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 8L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (messageType == 85L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (messageType == 89L) {
            quoteUpdateShortMessage.wrap(buffer, offset, end);
            return quoteUpdateShortMessage;
        }
        if (messageType == 132L) {
            complexQuoteUpdateMessage.wrap(buffer, offset, end);
            return complexQuoteUpdateMessage;
        }
        if (messageType == 134L) {
            complexQuoteUpdateShortMessage.wrap(buffer, offset, end);
            return complexQuoteUpdateShortMessage;
        }
        if (messageType == 86L) {
            resetRiskMessage.wrap(buffer, offset, end);
            return resetRiskMessage;
        }
        if (messageType == 92L) {
            addFloorTradeMessage.wrap(buffer, offset, end);
            return addFloorTradeMessage;
        }
        if (messageType == 91L) {
            floorTradeConfirmationMessage.wrap(buffer, offset, end);
            return floorTradeConfirmationMessage;
        }
        if (messageType == 93L) {
            deleteFloorTradeMessage.wrap(buffer, offset, end);
            return deleteFloorTradeMessage;
        }
        if (messageType == 81L) {
            quoteUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgmentMessage;
        }
        if (messageType == 88L) {
            quoteUpdateRejectedMessage.wrap(buffer, offset, end);
            return quoteUpdateRejectedMessage;
        }
        if (messageType == 82L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (messageType == 83L) {
            quoteCancelledMessage.wrap(buffer, offset, end);
            return quoteCancelledMessage;
        }
        if (messageType == 84L) {
            quoteExecutionMessage.wrap(buffer, offset, end);
            return quoteExecutionMessage;
        }
        if (messageType == 135L) {
            complexQuoteExecutionMessage.wrap(buffer, offset, end);
            return complexQuoteExecutionMessage;
        }
        if (messageType == 87L) {
            resetRiskAcknowledgmentMessage.wrap(buffer, offset, end);
            return resetRiskAcknowledgmentMessage;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        if (messageType == 98L) {
            floorTradeNotificationMessage.wrap(buffer, offset, end);
            return floorTradeNotificationMessage;
        }
        if (messageType == 95L) {
            addFloorTradeRejectedMessage.wrap(buffer, offset, end);
            return addFloorTradeRejectedMessage;
        }
        if (messageType == 94L) {
            floorTradeConfirmationRejectedMessage.wrap(buffer, offset, end);
            return floorTradeConfirmationRejectedMessage;
        }
        if (messageType == 96L) {
            deleteFloorTradeRejectedMessage.wrap(buffer, offset, end);
            return deleteFloorTradeRejectedMessage;
        }
        if (messageType == 97L) {
            deleteFloorTradeAcknowledgementMessage.wrap(buffer, offset, end);
            return deleteFloorTradeAcknowledgementMessage;
        }
        return null;
    }
}
