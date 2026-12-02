package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.dispatch;

import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.BestBidOfferMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.IndexMemberDirectoryMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.IndexValueMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.OrderbookPriceMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.OrderbookTradingActionMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.PriceTickSizeMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.QuantityTickSizeMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.SystemEventMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.TimestampSecondsMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application.TradeMessage;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimestampSecondsMessage timestampSecondsMessage = new TimestampSecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final QuantityTickSizeMessage quantityTickSizeMessage = new QuantityTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final OrderbookTradingActionMessage orderbookTradingActionMessage = new OrderbookTradingActionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BestBidOfferMessage bestBidOfferMessage = new BestBidOfferMessage();

    private final OrderbookPriceMessage orderbookPriceMessage = new OrderbookPriceMessage();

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
     * @throws omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timestampSecondsMessage.wrap(buffer, offset, end);
                return timestampSecondsMessage;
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
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'Q':
                bestBidOfferMessage.wrap(buffer, offset, end);
                return bestBidOfferMessage;
            case 'X':
                orderbookPriceMessage.wrap(buffer, offset, end);
                return orderbookPriceMessage;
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
