package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.dispatch;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.AddFloorTradeRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.CancelRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.CarriedRestatementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.ComplexQuoteExecutionMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.CrossOrderAcknowledgmentMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.CrossOrderCancelledMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.CrossOrderRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.DeleteFloorTradeAcknowledgementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.DeleteFloorTradeRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.DoneForDayMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.FloorOrderRepresentedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.FloorTradeConfirmationRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.FloorTradeNotificationMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.MassCancelAcknowledgmentMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.MassCancelRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.ModifyRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.NewComplexInstrumentAcceptedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.NewComplexInstrumentRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderAcknowledgementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderCancelledMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderExecutionMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderModifiedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.OrderRestatedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.PurgeAcknowledgementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.PurgeNotificationMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.PurgeRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.QuoteCancelledMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.QuoteExecutionMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.QuoteRestatedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.QuoteUpdateAcknowledgementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.QuoteUpdateRejectedMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.ResetRiskAcknowledgementMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.application.TradeCancelCorrectMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.session.LoginResponseMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.messages.session.LogoutResponseMessage;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.types.Message;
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

    private final OrderAcknowledgementMessage orderAcknowledgementMessage = new OrderAcknowledgementMessage();

    private final CrossOrderAcknowledgmentMessage crossOrderAcknowledgmentMessage = new CrossOrderAcknowledgmentMessage();

    private final QuoteUpdateAcknowledgementMessage quoteUpdateAcknowledgementMessage = new QuoteUpdateAcknowledgementMessage();

    private final OrderRejectedMessage orderRejectedMessage = new OrderRejectedMessage();

    private final CrossOrderRejectedMessage crossOrderRejectedMessage = new CrossOrderRejectedMessage();

    private final QuoteUpdateRejectedMessage quoteUpdateRejectedMessage = new QuoteUpdateRejectedMessage();

    private final OrderModifiedMessage orderModifiedMessage = new OrderModifiedMessage();

    private final OrderRestatedMessage orderRestatedMessage = new OrderRestatedMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final ModifyRejectedMessage modifyRejectedMessage = new ModifyRejectedMessage();

    private final OrderCancelledMessage orderCancelledMessage = new OrderCancelledMessage();

    private final QuoteCancelledMessage quoteCancelledMessage = new QuoteCancelledMessage();

    private final CrossOrderCancelledMessage crossOrderCancelledMessage = new CrossOrderCancelledMessage();

    private final CancelRejectedMessage cancelRejectedMessage = new CancelRejectedMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final QuoteExecutionMessage quoteExecutionMessage = new QuoteExecutionMessage();

    private final ComplexQuoteExecutionMessage complexQuoteExecutionMessage = new ComplexQuoteExecutionMessage();

    private final TradeCancelCorrectMessage tradeCancelCorrectMessage = new TradeCancelCorrectMessage();

    private final PurgeRejectedMessage purgeRejectedMessage = new PurgeRejectedMessage();

    private final ResetRiskAcknowledgementMessage resetRiskAcknowledgementMessage = new ResetRiskAcknowledgementMessage();

    private final MassCancelAcknowledgmentMessage massCancelAcknowledgmentMessage = new MassCancelAcknowledgmentMessage();

    private final MassCancelRejectedMessage massCancelRejectedMessage = new MassCancelRejectedMessage();

    private final PurgeAcknowledgementMessage purgeAcknowledgementMessage = new PurgeAcknowledgementMessage();

    private final PurgeNotificationMessage purgeNotificationMessage = new PurgeNotificationMessage();

    private final NewComplexInstrumentAcceptedMessage newComplexInstrumentAcceptedMessage = new NewComplexInstrumentAcceptedMessage();

    private final NewComplexInstrumentRejectedMessage newComplexInstrumentRejectedMessage = new NewComplexInstrumentRejectedMessage();

    private final CarriedRestatementMessage carriedRestatementMessage = new CarriedRestatementMessage();

    private final DoneForDayMessage doneForDayMessage = new DoneForDayMessage();

    private final FloorTradeNotificationMessage floorTradeNotificationMessage = new FloorTradeNotificationMessage();

    private final FloorTradeConfirmationRejectedMessage floorTradeConfirmationRejectedMessage = new FloorTradeConfirmationRejectedMessage();

    private final AddFloorTradeRejectedMessage addFloorTradeRejectedMessage = new AddFloorTradeRejectedMessage();

    private final DeleteFloorTradeRejectedMessage deleteFloorTradeRejectedMessage = new DeleteFloorTradeRejectedMessage();

    private final FloorOrderRepresentedMessage floorOrderRepresentedMessage = new FloorOrderRepresentedMessage();

    private final DeleteFloorTradeAcknowledgementMessage deleteFloorTradeAcknowledgementMessage = new DeleteFloorTradeAcknowledgementMessage();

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
     * @throws omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_30.types.DecodeException when the bytes are too few for the message selected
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
        if (exchangeMessageType == 2501L) {
            orderAcknowledgementMessage.wrap(buffer, offset, end);
            return orderAcknowledgementMessage;
        }
        if (exchangeMessageType == 2502L) {
            crossOrderAcknowledgmentMessage.wrap(buffer, offset, end);
            return crossOrderAcknowledgmentMessage;
        }
        if (exchangeMessageType == 2517L) {
            quoteUpdateAcknowledgementMessage.wrap(buffer, offset, end);
            return quoteUpdateAcknowledgementMessage;
        }
        if (exchangeMessageType == 2503L) {
            orderRejectedMessage.wrap(buffer, offset, end);
            return orderRejectedMessage;
        }
        if (exchangeMessageType == 2504L) {
            crossOrderRejectedMessage.wrap(buffer, offset, end);
            return crossOrderRejectedMessage;
        }
        if (exchangeMessageType == 2518L) {
            quoteUpdateRejectedMessage.wrap(buffer, offset, end);
            return quoteUpdateRejectedMessage;
        }
        if (exchangeMessageType == 2507L) {
            orderModifiedMessage.wrap(buffer, offset, end);
            return orderModifiedMessage;
        }
        if (exchangeMessageType == 2509L) {
            orderRestatedMessage.wrap(buffer, offset, end);
            return orderRestatedMessage;
        }
        if (exchangeMessageType == 2521L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (exchangeMessageType == 2508L) {
            modifyRejectedMessage.wrap(buffer, offset, end);
            return modifyRejectedMessage;
        }
        if (exchangeMessageType == 2512L) {
            orderCancelledMessage.wrap(buffer, offset, end);
            return orderCancelledMessage;
        }
        if (exchangeMessageType == 2519L) {
            quoteCancelledMessage.wrap(buffer, offset, end);
            return quoteCancelledMessage;
        }
        if (exchangeMessageType == 2513L) {
            crossOrderCancelledMessage.wrap(buffer, offset, end);
            return crossOrderCancelledMessage;
        }
        if (exchangeMessageType == 2514L) {
            cancelRejectedMessage.wrap(buffer, offset, end);
            return cancelRejectedMessage;
        }
        if (exchangeMessageType == 2515L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (exchangeMessageType == 2520L) {
            quoteExecutionMessage.wrap(buffer, offset, end);
            return quoteExecutionMessage;
        }
        if (exchangeMessageType == 2529L) {
            complexQuoteExecutionMessage.wrap(buffer, offset, end);
            return complexQuoteExecutionMessage;
        }
        if (exchangeMessageType == 2516L) {
            tradeCancelCorrectMessage.wrap(buffer, offset, end);
            return tradeCancelCorrectMessage;
        }
        if (exchangeMessageType == 2526L) {
            purgeRejectedMessage.wrap(buffer, offset, end);
            return purgeRejectedMessage;
        }
        if (exchangeMessageType == 2522L) {
            resetRiskAcknowledgementMessage.wrap(buffer, offset, end);
            return resetRiskAcknowledgementMessage;
        }
        if (exchangeMessageType == 2523L) {
            massCancelAcknowledgmentMessage.wrap(buffer, offset, end);
            return massCancelAcknowledgmentMessage;
        }
        if (exchangeMessageType == 2524L) {
            massCancelRejectedMessage.wrap(buffer, offset, end);
            return massCancelRejectedMessage;
        }
        if (exchangeMessageType == 2525L) {
            purgeAcknowledgementMessage.wrap(buffer, offset, end);
            return purgeAcknowledgementMessage;
        }
        if (exchangeMessageType == 2527L) {
            purgeNotificationMessage.wrap(buffer, offset, end);
            return purgeNotificationMessage;
        }
        if (exchangeMessageType == 2505L) {
            newComplexInstrumentAcceptedMessage.wrap(buffer, offset, end);
            return newComplexInstrumentAcceptedMessage;
        }
        if (exchangeMessageType == 2506L) {
            newComplexInstrumentRejectedMessage.wrap(buffer, offset, end);
            return newComplexInstrumentRejectedMessage;
        }
        if (exchangeMessageType == 2510L) {
            carriedRestatementMessage.wrap(buffer, offset, end);
            return carriedRestatementMessage;
        }
        if (exchangeMessageType == 2511L) {
            doneForDayMessage.wrap(buffer, offset, end);
            return doneForDayMessage;
        }
        if (exchangeMessageType == 2530L) {
            floorTradeNotificationMessage.wrap(buffer, offset, end);
            return floorTradeNotificationMessage;
        }
        if (exchangeMessageType == 2532L) {
            floorTradeConfirmationRejectedMessage.wrap(buffer, offset, end);
            return floorTradeConfirmationRejectedMessage;
        }
        if (exchangeMessageType == 2531L) {
            addFloorTradeRejectedMessage.wrap(buffer, offset, end);
            return addFloorTradeRejectedMessage;
        }
        if (exchangeMessageType == 2533L) {
            deleteFloorTradeRejectedMessage.wrap(buffer, offset, end);
            return deleteFloorTradeRejectedMessage;
        }
        if (exchangeMessageType == 2535L) {
            floorOrderRepresentedMessage.wrap(buffer, offset, end);
            return floorOrderRepresentedMessage;
        }
        if (exchangeMessageType == 2534L) {
            deleteFloorTradeAcknowledgementMessage.wrap(buffer, offset, end);
            return deleteFloorTradeAcknowledgementMessage;
        }
        return null;
    }
}
