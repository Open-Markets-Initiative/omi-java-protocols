package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.dispatch;

import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.CrossTradeMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.DirectListingWithCapitalRaisePriceDiscoveryMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.IpoQuotingPeriodUpdateMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.RegShoShortSalePriceTestRestrictedIndicatorMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.StockDirectoryMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.StockTradingActionMessage;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.messages.application.SystemEvent;
import omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEvent systemEvent = new SystemEvent();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final RegShoShortSalePriceTestRestrictedIndicatorMessage regShoShortSalePriceTestRestrictedIndicatorMessage = new RegShoShortSalePriceTestRestrictedIndicatorMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

    private final CrossTradeMessage crossTradeMessage = new CrossTradeMessage();

    private final IpoQuotingPeriodUpdateMessage ipoQuotingPeriodUpdateMessage = new IpoQuotingPeriodUpdateMessage();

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
     * @throws omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEvent.wrap(buffer, offset, end);
                return systemEvent;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'Y':
                regShoShortSalePriceTestRestrictedIndicatorMessage.wrap(buffer, offset, end);
                return regShoShortSalePriceTestRestrictedIndicatorMessage;
            case 'I':
                netOrderImbalanceIndicatorMessage.wrap(buffer, offset, end);
                return netOrderImbalanceIndicatorMessage;
            case 'Q':
                crossTradeMessage.wrap(buffer, offset, end);
                return crossTradeMessage;
            case 'K':
                ipoQuotingPeriodUpdateMessage.wrap(buffer, offset, end);
                return ipoQuotingPeriodUpdateMessage;
            case 'O':
                directListingWithCapitalRaisePriceDiscoveryMessage.wrap(buffer, offset, end);
                return directListingWithCapitalRaisePriceDiscoveryMessage;
            default:
                return null;
        }
    }
}
