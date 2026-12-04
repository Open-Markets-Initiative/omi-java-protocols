package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.dispatch;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.CancelRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.MassCancelAcknowledgement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.MassCancelRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.ModifyRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.NewComplexInstrumentAcceptedOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.NewComplexInstrumentRejectedOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderAcknowledgement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderCancelled;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderExecution;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderExecutionOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderModified;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.OrderRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.PurgeAcknowledgement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.PurgeRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.QuoteCancelled;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.QuoteExecution;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.QuoteRestated;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.QuoteUpdateAcknowledgement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.QuoteUpdateRejected;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.ResetRiskAcknowledgement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.TasQuoteRestatement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.TasRestatement;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.TradeCancelCorrect;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application.TradeCancelCorrectOption;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Message;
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

    private final OrderAcknowledgement orderAcknowledgement = new OrderAcknowledgement();

    private final OrderRejected orderRejected = new OrderRejected();

    private final OrderModified orderModified = new OrderModified();

    private final ModifyRejected modifyRejected = new ModifyRejected();

    private final OrderExecution orderExecution = new OrderExecution();

    private final OrderExecutionOption orderExecutionOption = new OrderExecutionOption();

    private final OrderCancelled orderCancelled = new OrderCancelled();

    private final CancelRejected cancelRejected = new CancelRejected();

    private final MassCancelAcknowledgement massCancelAcknowledgement = new MassCancelAcknowledgement();

    private final MassCancelRejected massCancelRejected = new MassCancelRejected();

    private final PurgeAcknowledgement purgeAcknowledgement = new PurgeAcknowledgement();

    private final PurgeRejected purgeRejected = new PurgeRejected();

    private final TradeCancelCorrect tradeCancelCorrect = new TradeCancelCorrect();

    private final TradeCancelCorrectOption tradeCancelCorrectOption = new TradeCancelCorrectOption();

    private final TasRestatement tasRestatement = new TasRestatement();

    private final QuoteUpdateAcknowledgement quoteUpdateAcknowledgement = new QuoteUpdateAcknowledgement();

    private final QuoteUpdateRejected quoteUpdateRejected = new QuoteUpdateRejected();

    private final QuoteRestated quoteRestated = new QuoteRestated();

    private final QuoteExecution quoteExecution = new QuoteExecution();

    private final QuoteCancelled quoteCancelled = new QuoteCancelled();

    private final TasQuoteRestatement tasQuoteRestatement = new TasQuoteRestatement();

    private final ResetRiskAcknowledgement resetRiskAcknowledgement = new ResetRiskAcknowledgement();

    private final NewComplexInstrumentAcceptedOption newComplexInstrumentAcceptedOption = new NewComplexInstrumentAcceptedOption();

    private final NewComplexInstrumentRejectedOption newComplexInstrumentRejectedOption = new NewComplexInstrumentRejectedOption();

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
     * @throws omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 1501L) {
            orderAcknowledgement.wrap(buffer, offset, end);
            return orderAcknowledgement;
        }
        if (exchangeMessageType == 1502L) {
            orderRejected.wrap(buffer, offset, end);
            return orderRejected;
        }
        if (exchangeMessageType == 1503L) {
            orderModified.wrap(buffer, offset, end);
            return orderModified;
        }
        if (exchangeMessageType == 1504L) {
            modifyRejected.wrap(buffer, offset, end);
            return modifyRejected;
        }
        if (exchangeMessageType == 1505L) {
            orderExecution.wrap(buffer, offset, end);
            return orderExecution;
        }
        if (exchangeMessageType == 1524L) {
            orderExecutionOption.wrap(buffer, offset, end);
            return orderExecutionOption;
        }
        if (exchangeMessageType == 1506L) {
            orderCancelled.wrap(buffer, offset, end);
            return orderCancelled;
        }
        if (exchangeMessageType == 1507L) {
            cancelRejected.wrap(buffer, offset, end);
            return cancelRejected;
        }
        if (exchangeMessageType == 1508L) {
            massCancelAcknowledgement.wrap(buffer, offset, end);
            return massCancelAcknowledgement;
        }
        if (exchangeMessageType == 1509L) {
            massCancelRejected.wrap(buffer, offset, end);
            return massCancelRejected;
        }
        if (exchangeMessageType == 1510L) {
            purgeAcknowledgement.wrap(buffer, offset, end);
            return purgeAcknowledgement;
        }
        if (exchangeMessageType == 1511L) {
            purgeRejected.wrap(buffer, offset, end);
            return purgeRejected;
        }
        if (exchangeMessageType == 1512L) {
            tradeCancelCorrect.wrap(buffer, offset, end);
            return tradeCancelCorrect;
        }
        if (exchangeMessageType == 1525L) {
            tradeCancelCorrectOption.wrap(buffer, offset, end);
            return tradeCancelCorrectOption;
        }
        if (exchangeMessageType == 1513L) {
            tasRestatement.wrap(buffer, offset, end);
            return tasRestatement;
        }
        if (exchangeMessageType == 1515L) {
            quoteUpdateAcknowledgement.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgement;
        }
        if (exchangeMessageType == 1516L) {
            quoteUpdateRejected.wrap(buffer, offset, end);
            return quoteUpdateRejected;
        }
        if (exchangeMessageType == 1517L) {
            quoteRestated.wrap(buffer, offset, end);
            return quoteRestated;
        }
        if (exchangeMessageType == 1518L) {
            quoteExecution.wrap(buffer, offset, end);
            return quoteExecution;
        }
        if (exchangeMessageType == 1519L) {
            quoteCancelled.wrap(buffer, offset, end);
            return quoteCancelled;
        }
        if (exchangeMessageType == 1520L) {
            tasQuoteRestatement.wrap(buffer, offset, end);
            return tasQuoteRestatement;
        }
        if (exchangeMessageType == 1522L) {
            resetRiskAcknowledgement.wrap(buffer, offset, end);
            return resetRiskAcknowledgement;
        }
        if (exchangeMessageType == 1526L) {
            newComplexInstrumentAcceptedOption.wrap(buffer, offset, end);
            return newComplexInstrumentAcceptedOption;
        }
        if (exchangeMessageType == 1527L) {
            newComplexInstrumentRejectedOption.wrap(buffer, offset, end);
            return newComplexInstrumentRejectedOption;
        }
        return null;
    }
}
