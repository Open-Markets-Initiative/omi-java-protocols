package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.dispatch;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderExtendedMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.ExtendedAuctionSummaryMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.ExtendedAuctionUpdateMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.OrderCancelMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.RetailPriceImprovementMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.SymbolClearMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeExtendedMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeLongMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradeShortMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderExtendedMessage addOrderExtendedMessage = new AddOrderExtendedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeExtendedMessage tradeExtendedMessage = new TradeExtendedMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final ExtendedAuctionUpdateMessage extendedAuctionUpdateMessage = new ExtendedAuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final ExtendedAuctionSummaryMessage extendedAuctionSummaryMessage = new ExtendedAuctionSummaryMessage();

    private final RetailPriceImprovementMessage retailPriceImprovementMessage = new RetailPriceImprovementMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 's':
                symbolClearMessage.wrap(buffer, offset, end);
                return symbolClearMessage;
            case 'A':
                addOrderShortMessage.wrap(buffer, offset, end);
                return addOrderShortMessage;
            case 'd':
                addOrderLongMessage.wrap(buffer, offset, end);
                return addOrderLongMessage;
            case '1':
                addOrderExtendedMessage.wrap(buffer, offset, end);
                return addOrderExtendedMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'T':
                timeReferenceMessage.wrap(buffer, offset, end);
                return timeReferenceMessage;
            case 'P':
                tradeShortMessage.wrap(buffer, offset, end);
                return tradeShortMessage;
            case 'r':
                tradeLongMessage.wrap(buffer, offset, end);
                return tradeLongMessage;
            case '2':
                tradeExtendedMessage.wrap(buffer, offset, end);
                return tradeExtendedMessage;
            case 'B':
                tradeBreakMessage.wrap(buffer, offset, end);
                return tradeBreakMessage;
            case 'H':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'I':
                auctionUpdateMessage.wrap(buffer, offset, end);
                return auctionUpdateMessage;
            case '3':
                extendedAuctionUpdateMessage.wrap(buffer, offset, end);
                return extendedAuctionUpdateMessage;
            case 'J':
                auctionSummaryMessage.wrap(buffer, offset, end);
                return auctionSummaryMessage;
            case '4':
                extendedAuctionSummaryMessage.wrap(buffer, offset, end);
                return extendedAuctionSummaryMessage;
            case 'R':
                retailPriceImprovementMessage.wrap(buffer, offset, end);
                return retailPriceImprovementMessage;
            default:
                return null;
        }
    }
}
