package omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.dispatch;

import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.AddOrderLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.AddOrderShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.AddQuoteLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.AddQuoteShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.DerivativeDirectoryMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.NetOrderImbalanceMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.QuoteReplaceLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.QuoteReplaceShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideExecutedWithPriceMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideReplaceLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideReplaceShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SingleSideUpdateMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.TradeMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Message;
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

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideExecutedWithPriceMessage singleSideExecutedWithPriceMessage = new SingleSideExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final SingleSideReplaceShortFormMessage singleSideReplaceShortFormMessage = new SingleSideReplaceShortFormMessage();

    private final SingleSideReplaceLongFormMessage singleSideReplaceLongFormMessage = new SingleSideReplaceLongFormMessage();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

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
     * @throws omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'm':
                derivativeDirectoryMessage.wrap(buffer, offset, end);
                return derivativeDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'r':
                addOrderShortFormMessage.wrap(buffer, offset, end);
                return addOrderShortFormMessage;
            case 'o':
                addOrderLongFormMessage.wrap(buffer, offset, end);
                return addOrderLongFormMessage;
            case 'j':
                addQuoteShortFormMessage.wrap(buffer, offset, end);
                return addQuoteShortFormMessage;
            case 'J':
                addQuoteLongFormMessage.wrap(buffer, offset, end);
                return addQuoteLongFormMessage;
            case 'e':
                singleSideExecutedMessage.wrap(buffer, offset, end);
                return singleSideExecutedMessage;
            case 'c':
                singleSideExecutedWithPriceMessage.wrap(buffer, offset, end);
                return singleSideExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'u':
                singleSideReplaceShortFormMessage.wrap(buffer, offset, end);
                return singleSideReplaceShortFormMessage;
            case 'U':
                singleSideReplaceLongFormMessage.wrap(buffer, offset, end);
                return singleSideReplaceLongFormMessage;
            case 'D':
                singleSideDeleteMessage.wrap(buffer, offset, end);
                return singleSideDeleteMessage;
            case 'G':
                singleSideUpdateMessage.wrap(buffer, offset, end);
                return singleSideUpdateMessage;
            case 'k':
                quoteReplaceShortFormMessage.wrap(buffer, offset, end);
                return quoteReplaceShortFormMessage;
            case 'K':
                quoteReplaceLongFormMessage.wrap(buffer, offset, end);
                return quoteReplaceLongFormMessage;
            case 'Y':
                quoteDeleteMessage.wrap(buffer, offset, end);
                return quoteDeleteMessage;
            case 'q':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'O':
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
