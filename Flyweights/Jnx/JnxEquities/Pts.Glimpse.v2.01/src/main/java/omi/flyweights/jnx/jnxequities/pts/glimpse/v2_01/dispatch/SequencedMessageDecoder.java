package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.dispatch;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.EndOfSnapshotMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.OrderAddedMessageNoAttributes;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.OrderAddedWithAttributesMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.PriceTickSizeMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.SecondsMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.ShortSellingPriceRestrictionStateMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.SystemEventMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application.TradingStateMessage;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Message;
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

    private final ShortSellingPriceRestrictionStateMessage shortSellingPriceRestrictionStateMessage = new ShortSellingPriceRestrictionStateMessage();

    private final OrderAddedMessageNoAttributes orderAddedMessageNoAttributes = new OrderAddedMessageNoAttributes();

    private final OrderAddedWithAttributesMessage orderAddedWithAttributesMessage = new OrderAddedWithAttributesMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.DecodeException when the bytes are too few for the message selected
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
            case 'Y':
                shortSellingPriceRestrictionStateMessage.wrap(buffer, offset, end);
                return shortSellingPriceRestrictionStateMessage;
            case 'A':
                orderAddedMessageNoAttributes.wrap(buffer, offset, end);
                return orderAddedMessageNoAttributes;
            case 'F':
                orderAddedWithAttributesMessage.wrap(buffer, offset, end);
                return orderAddedWithAttributesMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
