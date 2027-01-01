package omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.dispatch;

import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AddOrderMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AddOrderMessageLongForm;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderCancelMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderCancelMessageLongForm;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.OrderExecutedMessageLongForm;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.StatisticsMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.SymbolClearMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageExtendedForm;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageLongForm;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradeMessageUnknownSymbol;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final AddOrderMessageLongForm addOrderMessageLongForm = new AddOrderMessageLongForm();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedMessageLongForm orderExecutedMessageLongForm = new OrderExecutedMessageLongForm();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderCancelMessageLongForm orderCancelMessageLongForm = new OrderCancelMessageLongForm();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeMessageLongForm tradeMessageLongForm = new TradeMessageLongForm();

    private final TradeMessageExtendedForm tradeMessageExtendedForm = new TradeMessageExtendedForm();

    private final TradeMessageUnknownSymbol tradeMessageUnknownSymbol = new TradeMessageUnknownSymbol();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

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
     * @throws omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'h':
                symbolClearMessage.wrap(buffer, offset, end);
                return symbolClearMessage;
            case 'K':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'M':
                addOrderMessageLongForm.wrap(buffer, offset, end);
                return addOrderMessageLongForm;
            case 'N':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'g':
                orderExecutedMessageLongForm.wrap(buffer, offset, end);
                return orderExecutedMessageLongForm;
            case 'F':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'G':
                orderCancelMessageLongForm.wrap(buffer, offset, end);
                return orderCancelMessageLongForm;
            case 'V':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'W':
                tradeMessageLongForm.wrap(buffer, offset, end);
                return tradeMessageLongForm;
            case 'v':
                tradeMessageExtendedForm.wrap(buffer, offset, end);
                return tradeMessageExtendedForm;
            case 'w':
                tradeMessageUnknownSymbol.wrap(buffer, offset, end);
                return tradeMessageUnknownSymbol;
            case 'a':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'Y':
                statisticsMessage.wrap(buffer, offset, end);
                return statisticsMessage;
            case 'b':
                auctionUpdateMessage.wrap(buffer, offset, end);
                return auctionUpdateMessage;
            case 'f':
                auctionSummaryMessage.wrap(buffer, offset, end);
                return auctionSummaryMessage;
            default:
                return null;
        }
    }
}
