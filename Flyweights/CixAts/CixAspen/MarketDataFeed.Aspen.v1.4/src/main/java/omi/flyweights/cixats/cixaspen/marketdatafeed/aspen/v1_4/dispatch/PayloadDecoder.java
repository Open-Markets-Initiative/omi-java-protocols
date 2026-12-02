package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.dispatch;

import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.MarketEventMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.NewOrderAddMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.OrderCancelAllMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.OrderExecutedMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.OrderPartialCancelMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.SymbolInformationMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.SymbolStateMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.TradeCancelMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.TradeCorrectMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application.TradeMessage;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final MarketEventMessage marketEventMessage = new MarketEventMessage();

    private final SymbolInformationMessage symbolInformationMessage = new SymbolInformationMessage();

    private final SymbolStateMessage symbolStateMessage = new SymbolStateMessage();

    private final NewOrderAddMessage newOrderAddMessage = new NewOrderAddMessage();

    private final OrderPartialCancelMessage orderPartialCancelMessage = new OrderPartialCancelMessage();

    private final OrderCancelAllMessage orderCancelAllMessage = new OrderCancelAllMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    private final TradeCorrectMessage tradeCorrectMessage = new TradeCorrectMessage();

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
     * @throws omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                marketEventMessage.wrap(buffer, offset, end);
                return marketEventMessage;
            case 'B':
                symbolInformationMessage.wrap(buffer, offset, end);
                return symbolInformationMessage;
            case 'C':
                symbolStateMessage.wrap(buffer, offset, end);
                return symbolStateMessage;
            case 'D':
                newOrderAddMessage.wrap(buffer, offset, end);
                return newOrderAddMessage;
            case 'F':
                orderPartialCancelMessage.wrap(buffer, offset, end);
                return orderPartialCancelMessage;
            case 'G':
                orderCancelAllMessage.wrap(buffer, offset, end);
                return orderCancelAllMessage;
            case 'J':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'K':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'L':
                tradeCancelMessage.wrap(buffer, offset, end);
                return tradeCancelMessage;
            case 'M':
                tradeCorrectMessage.wrap(buffer, offset, end);
                return tradeCorrectMessage;
            default:
                return null;
        }
    }
}
