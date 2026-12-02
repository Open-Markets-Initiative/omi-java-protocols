package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.dispatch;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.AddOrderMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.BrokenTradeMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.FirmDirectoryMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.IndexMemberDirectoryMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.IndexValueMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.IndicativePriceQuantityMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.NewsMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderDeleteMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderExecutedMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderReplaceMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderbookAttributeMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.OrderbookTradingActionMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.PriceTickSizeMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.QuantityTickSizeMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.SystemEventMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.TimestampMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application.TradeMessage;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimestampMessage timestampMessage = new TimestampMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final QuantityTickSizeMessage quantityTickSizeMessage = new QuantityTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final OrderbookTradingActionMessage orderbookTradingActionMessage = new OrderbookTradingActionMessage();

    private final OrderbookAttributeMessage orderbookAttributeMessage = new OrderbookAttributeMessage();

    private final FirmDirectoryMessage firmDirectoryMessage = new FirmDirectoryMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final IndicativePriceQuantityMessage indicativePriceQuantityMessage = new IndicativePriceQuantityMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final NewsMessage newsMessage = new NewsMessage();

    private final IndexMemberDirectoryMessage indexMemberDirectoryMessage = new IndexMemberDirectoryMessage();

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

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
     * @throws omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timestampMessage.wrap(buffer, offset, end);
                return timestampMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'L':
                priceTickSizeMessage.wrap(buffer, offset, end);
                return priceTickSizeMessage;
            case 'M':
                quantityTickSizeMessage.wrap(buffer, offset, end);
                return quantityTickSizeMessage;
            case 'R':
                orderbookDirectoryMessage.wrap(buffer, offset, end);
                return orderbookDirectoryMessage;
            case 'H':
                orderbookTradingActionMessage.wrap(buffer, offset, end);
                return orderbookTradingActionMessage;
            case 'X':
                orderbookAttributeMessage.wrap(buffer, offset, end);
                return orderbookAttributeMessage;
            case 'F':
                firmDirectoryMessage.wrap(buffer, offset, end);
                return firmDirectoryMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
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
            case 'N':
                newsMessage.wrap(buffer, offset, end);
                return newsMessage;
            case 'Y':
                indexMemberDirectoryMessage.wrap(buffer, offset, end);
                return indexMemberDirectoryMessage;
            case 'Z':
                indexValueMessage.wrap(buffer, offset, end);
                return indexValueMessage;
            default:
                return null;
        }
    }
}
