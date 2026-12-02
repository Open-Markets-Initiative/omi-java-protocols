package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.dispatch;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.AddOrderLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.AddOrderShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.AddQuoteLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.AddQuoteShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.DerivativeDirectoryMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.NetOrderImbalanceMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderChangeMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderReplaceLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.OrderReplaceShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.QuoteReplaceLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.QuoteReplaceShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.TradeMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final DerivativeDirectoryMessage derivativeDirectoryMessage = new DerivativeDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final AddOrderShortFormMessage addOrderShortFormMessage = new AddOrderShortFormMessage();

    private final AddOrderLongFormMessage addOrderLongFormMessage = new AddOrderLongFormMessage();

    private final AddQuoteShortFormMessage addQuoteShortFormMessage = new AddQuoteShortFormMessage();

    private final AddQuoteLongFormMessage addQuoteLongFormMessage = new AddQuoteLongFormMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderReplaceShortFormMessage orderReplaceShortFormMessage = new OrderReplaceShortFormMessage();

    private final OrderReplaceLongFormMessage orderReplaceLongFormMessage = new OrderReplaceLongFormMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderChangeMessage orderChangeMessage = new OrderChangeMessage();

    private final QuoteReplaceShortFormMessage quoteReplaceShortFormMessage = new QuoteReplaceShortFormMessage();

    private final QuoteReplaceLongFormMessage quoteReplaceLongFormMessage = new QuoteReplaceLongFormMessage();

    private final QuoteDeleteMessage quoteDeleteMessage = new QuoteDeleteMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final NetOrderImbalanceMessage netOrderImbalanceMessage = new NetOrderImbalanceMessage();

    private final EndOfReplaySequenceMessage endOfReplaySequenceMessage = new EndOfReplaySequenceMessage();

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
     * @throws omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                derivativeDirectoryMessage.wrap(buffer, offset, end);
                return derivativeDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'a':
                addOrderShortFormMessage.wrap(buffer, offset, end);
                return addOrderShortFormMessage;
            case 'A':
                addOrderLongFormMessage.wrap(buffer, offset, end);
                return addOrderLongFormMessage;
            case 'j':
                addQuoteShortFormMessage.wrap(buffer, offset, end);
                return addQuoteShortFormMessage;
            case 'J':
                addQuoteLongFormMessage.wrap(buffer, offset, end);
                return addQuoteLongFormMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'u':
                orderReplaceShortFormMessage.wrap(buffer, offset, end);
                return orderReplaceShortFormMessage;
            case 'U':
                orderReplaceLongFormMessage.wrap(buffer, offset, end);
                return orderReplaceLongFormMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'G':
                orderChangeMessage.wrap(buffer, offset, end);
                return orderChangeMessage;
            case 'k':
                quoteReplaceShortFormMessage.wrap(buffer, offset, end);
                return quoteReplaceShortFormMessage;
            case 'K':
                quoteReplaceLongFormMessage.wrap(buffer, offset, end);
                return quoteReplaceLongFormMessage;
            case 'Y':
                quoteDeleteMessage.wrap(buffer, offset, end);
                return quoteDeleteMessage;
            case 'Q':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'I':
                netOrderImbalanceMessage.wrap(buffer, offset, end);
                return netOrderImbalanceMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
