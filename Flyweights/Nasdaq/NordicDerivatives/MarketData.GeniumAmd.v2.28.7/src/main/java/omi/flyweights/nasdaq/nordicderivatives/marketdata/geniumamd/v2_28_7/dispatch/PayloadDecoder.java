package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.dispatch;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.CombinationOrderBookLegDirectory;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.MarketByLevelMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.MarketDirectory;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.OpenInterestMesssage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.OrderBookDirectory;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.PriceMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.QuoteRequestMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.ReportedTrade;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.TickSizeTableEntry;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application.UnderlyingPriceMessage;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectory orderBookDirectory = new OrderBookDirectory();

    private final MarketDirectory marketDirectory = new MarketDirectory();

    private final CombinationOrderBookLegDirectory combinationOrderBookLegDirectory = new CombinationOrderBookLegDirectory();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final ReportedTrade reportedTrade = new ReportedTrade();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final OpenInterestMesssage openInterestMesssage = new OpenInterestMesssage();

    private final PriceMessage priceMessage = new PriceMessage();

    private final MarketByLevelMessage marketByLevelMessage = new MarketByLevelMessage();

    private final UnderlyingPriceMessage underlyingPriceMessage = new UnderlyingPriceMessage();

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
     * @throws omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectory.wrap(buffer, offset, end);
                return orderBookDirectory;
            case 'V':
                marketDirectory.wrap(buffer, offset, end);
                return marketDirectory;
            case 'M':
                combinationOrderBookLegDirectory.wrap(buffer, offset, end);
                return combinationOrderBookLegDirectory;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'r':
                reportedTrade.wrap(buffer, offset, end);
                return reportedTrade;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'q':
                quoteRequestMessage.wrap(buffer, offset, end);
                return quoteRequestMessage;
            case 'o':
                openInterestMesssage.wrap(buffer, offset, end);
                return openInterestMesssage;
            case 'p':
                priceMessage.wrap(buffer, offset, end);
                return priceMessage;
            case 'W':
                marketByLevelMessage.wrap(buffer, offset, end);
                return marketByLevelMessage;
            case 'U':
                underlyingPriceMessage.wrap(buffer, offset, end);
                return underlyingPriceMessage;
            default:
                return null;
        }
    }
}
