package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.dispatch;

import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.DirectListingWithCapitalRaisePriceDiscoveryMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.IpoQuotingPeriodUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.LuldAuctionCollarMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.MarketParticipantPositionMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.MwcbDeclineLevelMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.MwcbStatusMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.OperationalHaltMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.PriceLevelUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.RetailPriceImprovementIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final MarketParticipantPositionMessage marketParticipantPositionMessage = new MarketParticipantPositionMessage();

    private final MwcbDeclineLevelMessage mwcbDeclineLevelMessage = new MwcbDeclineLevelMessage();

    private final MwcbStatusMessage mwcbStatusMessage = new MwcbStatusMessage();

    private final IpoQuotingPeriodUpdateMessage ipoQuotingPeriodUpdateMessage = new IpoQuotingPeriodUpdateMessage();

    private final LuldAuctionCollarMessage luldAuctionCollarMessage = new LuldAuctionCollarMessage();

    private final OperationalHaltMessage operationalHaltMessage = new OperationalHaltMessage();

    private final PriceLevelUpdateMessage priceLevelUpdateMessage = new PriceLevelUpdateMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    private final RetailPriceImprovementIndicatorMessage retailPriceImprovementIndicatorMessage = new RetailPriceImprovementIndicatorMessage();

    private final DirectListingWithCapitalRaisePriceDiscoveryMessage directListingWithCapitalRaisePriceDiscoveryMessage = new DirectListingWithCapitalRaisePriceDiscoveryMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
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
            case 'P':
                marketParticipantPositionMessage.wrap(buffer, offset, end);
                return marketParticipantPositionMessage;
            case 'V':
                mwcbDeclineLevelMessage.wrap(buffer, offset, end);
                return mwcbDeclineLevelMessage;
            case 'W':
                mwcbStatusMessage.wrap(buffer, offset, end);
                return mwcbStatusMessage;
            case 'K':
                ipoQuotingPeriodUpdateMessage.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdateMessage;
            case 'J':
                luldAuctionCollarMessage.wrap(buffer, offset, end);
                return luldAuctionCollarMessage;
            case 'h':
                operationalHaltMessage.wrap(buffer, offset, end);
                return operationalHaltMessage;
            case 'U':
                priceLevelUpdateMessage.wrap(buffer, offset, end);
                return priceLevelUpdateMessage;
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
