package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.dispatch;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.AddOrderNoMpidAttributionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.AddOrderWithMpidAttributionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.BrokenTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.DirectListingWithCapitalRaisePriceDiscoveryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.IpoQuotingPeriodUpdate;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.LuldAuctionCollarMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.MwcbStatusLevelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.NonCrossTradeMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusLevelMessage mwcbStatusLevelMessage = new MwcbStatusLevelMessage();

    private final IpoQuotingPeriodUpdate ipoQuotingPeriodUpdate = new IpoQuotingPeriodUpdate();

    private final LuldAuctionCollarMessage luldAuctionCollarMessage = new LuldAuctionCollarMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

    private final AddOrderNoMpidAttributionMessage addOrderNoMpidAttributionMessage = new AddOrderNoMpidAttributionMessage();

    private final AddOrderWithMpidAttributionMessage addOrderWithMpidAttributionMessage = new AddOrderWithMpidAttributionMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final NonCrossTradeMessage nonCrossTradeMessage = new NonCrossTradeMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    private final RetailPriceImprovementIndicatorMessage retailPriceImprovementIndicatorMessage = new RetailPriceImprovementIndicatorMessage();

    private final DirectListingWithCapitalRaisePriceDiscoveryMessage directListingWithCapitalRaisePriceDiscoveryMessage = new DirectListingWithCapitalRaisePriceDiscoveryMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'L':
                marketParticipantPositionMessage.wrap(buffer, offset, end);
                return marketParticipantPositionMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusLevelMessage.wrap(buffer, offset, end);
                return mwcbStatusLevelMessage;
            case 'K':
                ipoQuotingPeriodUpdate.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdate;
            case 'J':
                luldAuctionCollarMessage.wrap(buffer, offset, end);
                return luldAuctionCollarMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            case 'A':
                addOrderNoMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderNoMpidAttributionMessage;
            case 'F':
                addOrderWithMpidAttributionMessage.wrap(buffer, offset, end);
                return addOrderWithMpidAttributionMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'P':
                nonCrossTradeMessage.wrap(buffer, offset, end);
                return nonCrossTradeMessage;
            case 'Q':
                crossTradeMessage.wrap(buffer, offset, end);
                return crossTradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'I':
                netOrderImbalanceIndicatorMessage.wrap(buffer, offset, end);
                return netOrderImbalanceIndicatorMessage;
            case 'N':
                retailPriceImprovementIndicatorMessage.wrap(buffer, offset, end);
                return retailPriceImprovementIndicatorMessage;
            case 'O':
                directListingWithCapitalRaisePriceDiscoveryMessage.wrap(buffer, offset, end);
                return directListingWithCapitalRaisePriceDiscoveryMessage;
            default:
                return null;
        }
    }
}
