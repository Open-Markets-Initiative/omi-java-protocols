package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.dispatch;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.BusinessDateMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.CombinationOrderBookLegDirectoryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.CorporateActionEntryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.EndOfSnapshotMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.EquilibriumPriceMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.ExchangeDirectoryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.IndexMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.InstrumentStatusMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketAnnouncementMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketByPriceMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.MarketDirectoryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.OpenInterestMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookDirectoryExtensionMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.OrderBookStateMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.PriceLimitsMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.ReferencePriceMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.SecondsMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.TickSizeTableEntryMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.TradeStatisticsMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application.TradeTickerMessage;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final ExchangeDirectoryMessage exchangeDirectoryMessage = new ExchangeDirectoryMessage();

    private final MarketDirectoryMessage marketDirectoryMessage = new MarketDirectoryMessage();

    private final CombinationOrderBookLegDirectoryMessage combinationOrderBookLegDirectoryMessage = new CombinationOrderBookLegDirectoryMessage();

    private final TickSizeTableEntryMessage tickSizeTableEntryMessage = new TickSizeTableEntryMessage();

    private final CorporateActionEntryMessage corporateActionEntryMessage = new CorporateActionEntryMessage();

    private final OrderBookDirectoryExtensionMessage orderBookDirectoryExtensionMessage = new OrderBookDirectoryExtensionMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final BusinessDateMessage businessDateMessage = new BusinessDateMessage();

    private final InstrumentStatusMessage instrumentStatusMessage = new InstrumentStatusMessage();

    private final EquilibriumPriceMessage equilibriumPriceMessage = new EquilibriumPriceMessage();

    private final MarketByPriceMessage marketByPriceMessage = new MarketByPriceMessage();

    private final TradeStatisticsMessage tradeStatisticsMessage = new TradeStatisticsMessage();

    private final ReferencePriceMessage referencePriceMessage = new ReferencePriceMessage();

    private final IndexMessage indexMessage = new IndexMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final TradeTickerMessage tradeTickerMessage = new TradeTickerMessage();

    private final PriceLimitsMessage priceLimitsMessage = new PriceLimitsMessage();

    private final MarketAnnouncementMessage marketAnnouncementMessage = new MarketAnnouncementMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'e':
                exchangeDirectoryMessage.wrap(buffer, offset, end);
                return exchangeDirectoryMessage;
            case 'm':
                marketDirectoryMessage.wrap(buffer, offset, end);
                return marketDirectoryMessage;
            case 'M':
                combinationOrderBookLegDirectoryMessage.wrap(buffer, offset, end);
                return combinationOrderBookLegDirectoryMessage;
            case 'L':
                tickSizeTableEntryMessage.wrap(buffer, offset, end);
                return tickSizeTableEntryMessage;
            case 'C':
                corporateActionEntryMessage.wrap(buffer, offset, end);
                return corporateActionEntryMessage;
            case 'f':
                orderBookDirectoryExtensionMessage.wrap(buffer, offset, end);
                return orderBookDirectoryExtensionMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'B':
                businessDateMessage.wrap(buffer, offset, end);
                return businessDateMessage;
            case 't':
                instrumentStatusMessage.wrap(buffer, offset, end);
                return instrumentStatusMessage;
            case 'Z':
                equilibriumPriceMessage.wrap(buffer, offset, end);
                return equilibriumPriceMessage;
            case 'b':
                marketByPriceMessage.wrap(buffer, offset, end);
                return marketByPriceMessage;
            case 'I':
                tradeStatisticsMessage.wrap(buffer, offset, end);
                return tradeStatisticsMessage;
            case 'Q':
                referencePriceMessage.wrap(buffer, offset, end);
                return referencePriceMessage;
            case 'J':
                indexMessage.wrap(buffer, offset, end);
                return indexMessage;
            case 'h':
                openInterestMessage.wrap(buffer, offset, end);
                return openInterestMessage;
            case 'i':
                tradeTickerMessage.wrap(buffer, offset, end);
                return tradeTickerMessage;
            case 'k':
                priceLimitsMessage.wrap(buffer, offset, end);
                return priceLimitsMessage;
            case 'N':
                marketAnnouncementMessage.wrap(buffer, offset, end);
                return marketAnnouncementMessage;
            case 'G':
                endOfSnapshotMessage.wrap(buffer, offset, end);
                return endOfSnapshotMessage;
            default:
                return null;
        }
    }
}
