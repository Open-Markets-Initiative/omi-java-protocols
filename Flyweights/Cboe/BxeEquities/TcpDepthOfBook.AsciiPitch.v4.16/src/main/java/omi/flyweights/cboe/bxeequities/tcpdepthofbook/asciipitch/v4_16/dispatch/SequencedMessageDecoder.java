package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.dispatch;

import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderExpanded;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AddOrderMessageLongForm;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderCancelMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderCancelMessageLongForm;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.OrderExecutedMessageLongForm;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.StatisticsMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.SymbolClearMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageExtendedForm;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageLongForm;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradeMessageUnknownSymbol;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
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

    private final AddOrderExpanded addOrderExpanded = new AddOrderExpanded();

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
     * @throws omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 's':
                symbolClearMessage.wrap(buffer, offset, end);
                return symbolClearMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'c':
                addOrderMessageLongForm.wrap(buffer, offset, end);
                return addOrderMessageLongForm;
            case 't':
                addOrderExpanded.wrap(buffer, offset, end);
                return addOrderExpanded;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'e':
                orderExecutedMessageLongForm.wrap(buffer, offset, end);
                return orderExecutedMessageLongForm;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'x':
                orderCancelMessageLongForm.wrap(buffer, offset, end);
                return orderCancelMessageLongForm;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'q':
                tradeMessageLongForm.wrap(buffer, offset, end);
                return tradeMessageLongForm;
            case 'O':
                tradeMessageExtendedForm.wrap(buffer, offset, end);
                return tradeMessageExtendedForm;
            case 'k':
                tradeMessageUnknownSymbol.wrap(buffer, offset, end);
                return tradeMessageUnknownSymbol;
            case 'H':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            case 'Z':
                statisticsMessage.wrap(buffer, offset, end);
                return statisticsMessage;
            case 'l':
                auctionUpdateMessage.wrap(buffer, offset, end);
                return auctionUpdateMessage;
            case 'j':
                auctionSummaryMessage.wrap(buffer, offset, end);
                return auctionSummaryMessage;
            default:
                return null;
        }
    }
}
