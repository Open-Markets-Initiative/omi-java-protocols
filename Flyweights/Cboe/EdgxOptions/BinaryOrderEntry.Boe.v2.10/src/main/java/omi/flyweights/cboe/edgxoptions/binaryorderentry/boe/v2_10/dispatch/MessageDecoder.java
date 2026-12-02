package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.dispatch;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.LoginRequestMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.LogoutMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.ResetRiskAcknowledgmentMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.RiskResetMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application.ShortQuoteUpdateMessage;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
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

    private final ShortQuoteUpdateMessage shortQuoteUpdateMessage = new ShortQuoteUpdateMessage();

    private final RiskResetMessage riskResetMessage = new RiskResetMessage();

    private final QuoteUpdateAcknowledgmentMessage quoteUpdateAcknowledgmentMessage = new QuoteUpdateAcknowledgmentMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final ResetRiskAcknowledgmentMessage resetRiskAcknowledgmentMessage = new ResetRiskAcknowledgmentMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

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
     * @throws omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.DecodeException when the bytes are too few for the message selected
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
            shortQuoteUpdateMessage.wrap(buffer, offset, end);
            return shortQuoteUpdateMessage;
        }
        if (messageType == 86L) {
            riskResetMessage.wrap(buffer, offset, end);
            return riskResetMessage;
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
        if (messageType == 87L) {
            resetRiskAcknowledgmentMessage.wrap(buffer, offset, end);
            return resetRiskAcknowledgmentMessage;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        return null;
    }
}
