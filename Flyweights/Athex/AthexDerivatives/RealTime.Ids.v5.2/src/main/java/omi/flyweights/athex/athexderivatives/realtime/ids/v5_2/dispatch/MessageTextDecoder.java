package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.dispatch;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.CancelledOrderMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.CancelledTradeMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.ClosingPriceMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.ExchangeNotificationsMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.HighLowLimitModificationMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.IndexMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.InstrumentStateMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.InstrumentSummaryMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.MarketStatusMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.OrderMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.ProjectedAuctionAuctionOpenProjectedClosePriceMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.QuoteMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application.TradeMessage;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Text selects by Message Category, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageTextDecoder {

    private final TradeMessage tradeMessage = new TradeMessage();

    private final QuoteMessage quoteMessage = new QuoteMessage();

    private final IndexMessage indexMessage = new IndexMessage();

    private final InstrumentSummaryMessage instrumentSummaryMessage = new InstrumentSummaryMessage();

    private final CancelledTradeMessage cancelledTradeMessage = new CancelledTradeMessage();

    private final ClosingPriceMessage closingPriceMessage = new ClosingPriceMessage();

    private final ProjectedAuctionAuctionOpenProjectedClosePriceMessage projectedAuctionAuctionOpenProjectedClosePriceMessage = new ProjectedAuctionAuctionOpenProjectedClosePriceMessage();

    private final HighLowLimitModificationMessage highLowLimitModificationMessage = new HighLowLimitModificationMessage();

    private final InstrumentStateMessage instrumentStateMessage = new InstrumentStateMessage();

    private final MarketStatusMessage marketStatusMessage = new MarketStatusMessage();

    private final OrderMessage orderMessage = new OrderMessage();

    private final CancelledOrderMessage cancelledOrderMessage = new CancelledOrderMessage();

    private final ExchangeNotificationsMessage exchangeNotificationsMessage = new ExchangeNotificationsMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageTextDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageCategory the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageCategory, DirectBuffer buffer, int offset, int end) {
        switch (messageCategory) {
            case 'A':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'B':
                quoteMessage.wrap(buffer, offset, end);
                return quoteMessage;
            case 'C':
                indexMessage.wrap(buffer, offset, end);
                return indexMessage;
            case 'G':
                instrumentSummaryMessage.wrap(buffer, offset, end);
                return instrumentSummaryMessage;
            case 'I':
                cancelledTradeMessage.wrap(buffer, offset, end);
                return cancelledTradeMessage;
            case 'L':
                closingPriceMessage.wrap(buffer, offset, end);
                return closingPriceMessage;
            case 'M':
                projectedAuctionAuctionOpenProjectedClosePriceMessage.wrap(buffer, offset, end);
                return projectedAuctionAuctionOpenProjectedClosePriceMessage;
            case 'N':
                highLowLimitModificationMessage.wrap(buffer, offset, end);
                return highLowLimitModificationMessage;
            case 'O':
                instrumentStateMessage.wrap(buffer, offset, end);
                return instrumentStateMessage;
            case 'P':
                marketStatusMessage.wrap(buffer, offset, end);
                return marketStatusMessage;
            case 'Q':
                orderMessage.wrap(buffer, offset, end);
                return orderMessage;
            case 'R':
                cancelledOrderMessage.wrap(buffer, offset, end);
                return cancelledOrderMessage;
            case 'S':
                exchangeNotificationsMessage.wrap(buffer, offset, end);
                return exchangeNotificationsMessage;
            default:
                return null;
        }
    }
}
