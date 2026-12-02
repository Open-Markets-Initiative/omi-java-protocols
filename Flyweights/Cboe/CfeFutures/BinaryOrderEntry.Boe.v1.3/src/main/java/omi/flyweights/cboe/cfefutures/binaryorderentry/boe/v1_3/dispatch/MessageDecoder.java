package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.dispatch;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.LoginRequestMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.LogoutMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteUpdateAcknowledgmentMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteUpdateMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.ResetRiskMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.RiskResetAcknowledgmentMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.TasQuoteRestatementMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application.VarianceQuoteRestatementMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Message;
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

    private final ResetRiskMessage resetRiskMessage = new ResetRiskMessage();

    private final QuoteUpdateAcknowledgmentMessage quoteUpdateAcknowledgmentMessage = new QuoteUpdateAcknowledgmentMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final RiskResetAcknowledgmentMessage riskResetAcknowledgmentMessage = new RiskResetAcknowledgmentMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

    private final TasQuoteRestatementMessage tasQuoteRestatementMessage = new TasQuoteRestatementMessage();

    private final VarianceQuoteRestatementMessage varianceQuoteRestatementMessage = new VarianceQuoteRestatementMessage();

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
     * @throws omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 112L) {
            quoteUpdateMessage.wrap(buffer, offset, end);
            return quoteUpdateMessage;
        }
        if (messageType == 86L) {
            resetRiskMessage.wrap(buffer, offset, end);
            return resetRiskMessage;
        }
        if (messageType == 113L) {
            quoteUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgmentMessage;
        }
        if (messageType == 120L) {
            quoteUpdateRejectedMessage.wrap(buffer, offset, end);
            return quoteUpdateRejectedMessage;
        }
        if (messageType == 114L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (messageType == 115L) {
            quoteCancelledMessage.wrap(buffer, offset, end);
            return quoteCancelledMessage;
        }
        if (messageType == 116L) {
            quoteExecutionMessage.wrap(buffer, offset, end);
            return quoteExecutionMessage;
        }
        if (messageType == 87L) {
            riskResetAcknowledgmentMessage.wrap(buffer, offset, end);
            return riskResetAcknowledgmentMessage;
        }
        if (messageType == 54L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        if (messageType == 117L) {
            tasQuoteRestatementMessage.wrap(buffer, offset, end);
            return tasQuoteRestatementMessage;
        }
        if (messageType == 118L) {
            varianceQuoteRestatementMessage.wrap(buffer, offset, end);
            return varianceQuoteRestatementMessage;
        }
        return null;
    }
}
