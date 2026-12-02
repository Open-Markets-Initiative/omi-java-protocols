package omi.flyweights.biva.bivaequities.basic.itch.v1_12.dispatch;

import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.BestBidOfferMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.OrderbookDirectoryMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.OrderbookReferencePriceMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.OrderbookTradingActionMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.ParticipantDirectoryMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.PriceTickSizeMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.QuantityTickSizeMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.SystemEventMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.TimeStampSecondsMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.messages.application.TradeMessage;
import omi.flyweights.biva.bivaequities.basic.itch.v1_12.types.Message;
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

    private final PriceTickSizeMessage priceTickSizeMessage = new PriceTickSizeMessage();

    private final QuantityTickSizeMessage quantityTickSizeMessage = new QuantityTickSizeMessage();

    private final OrderbookDirectoryMessage orderbookDirectoryMessage = new OrderbookDirectoryMessage();

    private final ParticipantDirectoryMessage participantDirectoryMessage = new ParticipantDirectoryMessage();

    private final OrderbookTradingActionMessage orderbookTradingActionMessage = new OrderbookTradingActionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BestBidOfferMessage bestBidOfferMessage = new BestBidOfferMessage();

    private final OrderbookReferencePriceMessage orderbookReferencePriceMessage = new OrderbookReferencePriceMessage();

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
     * @throws omi.flyweights.biva.bivaequities.basic.itch.v1_12.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timeStampSecondsMessage.wrap(buffer, offset, end);
                return timeStampSecondsMessage;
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
            case 'F':
                participantDirectoryMessage.wrap(buffer, offset, end);
                return participantDirectoryMessage;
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
                orderbookReferencePriceMessage.wrap(buffer, offset, end);
                return orderbookReferencePriceMessage;
            default:
                return null;
        }
    }
}
