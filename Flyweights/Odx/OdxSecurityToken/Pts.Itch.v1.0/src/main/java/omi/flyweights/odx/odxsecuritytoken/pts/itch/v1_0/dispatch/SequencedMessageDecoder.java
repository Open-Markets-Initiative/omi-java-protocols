package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.dispatch;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.EquilibriumPriceUpdateMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderAddedMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderBookStateMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderDeletedMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderReplacedMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.PriceTickSizeMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.SecondsMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application.TradingStateMessage;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final TradingStateMessage tradingStateMessage = new TradingStateMessage();

    private final OrderAddedMessage orderAddedMessage = new OrderAddedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderDeletedMessage orderDeletedMessage = new OrderDeletedMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final EquilibriumPriceUpdateMessage equilibriumPriceUpdateMessage = new EquilibriumPriceUpdateMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'L':
                priceTickSizeMessage.wrap(buffer, offset, end);
                return priceTickSizeMessage;
            case 'R':
                orderbookDirectoryMessage.wrap(buffer, offset, end);
                return orderbookDirectoryMessage;
            case 'H':
                tradingStateMessage.wrap(buffer, offset, end);
                return tradingStateMessage;
            case 'A':
                orderAddedMessage.wrap(buffer, offset, end);
                return orderAddedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'D':
                orderDeletedMessage.wrap(buffer, offset, end);
                return orderDeletedMessage;
            case 'U':
                orderReplacedMessage.wrap(buffer, offset, end);
                return orderReplacedMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'Z':
                equilibriumPriceUpdateMessage.wrap(buffer, offset, end);
                return equilibriumPriceUpdateMessage;
            default:
                return null;
        }
    }
}
