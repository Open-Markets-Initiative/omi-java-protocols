package omi.flyweights.pse.pseequities.totalview.itch.v2_3.dispatch;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.AddOrderMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.BrokenTradeMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.ForeignSharesAvailableMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.IndicativePriceQuantityMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderDeleteMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderExecutedMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderExecutedWithBrokerIdMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderExecutedWithPriceAndBrokerIdMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderReplaceMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderbookRestrictionsMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.OrderbookTradingActionMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.PriceTickSizeMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.QuantityTickSizeMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.SystemEventMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.TimeStampSecondsMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.TradeMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.TradeWithBrokerIdMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application.TradingScheduleMessage;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeStampSecondsMessage timeStampSecondsMessage = new TimeStampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final TradingScheduleMessage tradingScheduleMessage = new TradingScheduleMessage();

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final QuantityTickSizeMessage quantityTickSizeMessage = new QuantityTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final OrderbookRestrictionsMessage orderbookRestrictionsMessage = new OrderbookRestrictionsMessage();

    private final OrderbookTradingActionMessage orderbookTradingActionMessage = new OrderbookTradingActionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithBrokerIdMessage orderExecutedWithBrokerIdMessage = new OrderExecutedWithBrokerIdMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderExecutedWithPriceAndBrokerIdMessage orderExecutedWithPriceAndBrokerIdMessage = new OrderExecutedWithPriceAndBrokerIdMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final IndicativePriceQuantityMessage indicativePriceQuantityMessage = new IndicativePriceQuantityMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeWithBrokerIdMessage tradeWithBrokerIdMessage = new TradeWithBrokerIdMessage();

    private final ForeignSharesAvailableMessage foreignSharesAvailableMessage = new ForeignSharesAvailableMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timeStampSecondsMessage.wrap(buffer, offset, end);
                return timeStampSecondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 's':
                tradingScheduleMessage.wrap(buffer, offset, end);
                return tradingScheduleMessage;
            case 'L':
                priceTickSizeMessage.wrap(buffer, offset, end);
                return priceTickSizeMessage;
            case 'M':
                quantityTickSizeMessage.wrap(buffer, offset, end);
                return quantityTickSizeMessage;
            case 'R':
                orderbookDirectoryMessage.wrap(buffer, offset, end);
                return orderbookDirectoryMessage;
            case 'k':
                orderbookRestrictionsMessage.wrap(buffer, offset, end);
                return orderbookRestrictionsMessage;
            case 'H':
                orderbookTradingActionMessage.wrap(buffer, offset, end);
                return orderbookTradingActionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'e':
                orderExecutedWithBrokerIdMessage.wrap(buffer, offset, end);
                return orderExecutedWithBrokerIdMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'c':
                orderExecutedWithPriceAndBrokerIdMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceAndBrokerIdMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'I':
                indicativePriceQuantityMessage.wrap(buffer, offset, end);
                return indicativePriceQuantityMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'p':
                tradeWithBrokerIdMessage.wrap(buffer, offset, end);
                return tradeWithBrokerIdMessage;
            case 'f':
                foreignSharesAvailableMessage.wrap(buffer, offset, end);
                return foreignSharesAvailableMessage;
            default:
                return null;
        }
    }
}
