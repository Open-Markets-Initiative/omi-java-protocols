package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.dispatch;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.AddOrderMessageLongForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.AddOrderMessageShortForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.AddQuoteMessageLongForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.AddQuoteMessageShortForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.BaseReferenceMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.BlockDeleteMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.BrokenTradeOrOrderExecutionMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.NonAuctionOptionsTradeMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.OptionDirectoryMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.OptionOpenMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.OptionsCrossTradeMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.QuoteReplaceMessageLongForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.QuoteReplaceMessageShortForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideOrderExecutedWithPriceMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideReplaceMessageLongForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideReplaceMessageShortForm;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SingleSideUpdateMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final BaseReferenceMessage baseReferenceMessage = new BaseReferenceMessage();

    private final OptionDirectoryMessage optionDirectoryMessage = new OptionDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final OptionOpenMessage optionOpenMessage = new OptionOpenMessage();

    private final AddOrderMessageShortForm addOrderMessageShortForm = new AddOrderMessageShortForm();

    private final AddOrderMessageLongForm addOrderMessageLongForm = new AddOrderMessageLongForm();

    private final AddQuoteMessageShortForm addQuoteMessageShortForm = new AddQuoteMessageShortForm();

    private final AddQuoteMessageLongForm addQuoteMessageLongForm = new AddQuoteMessageLongForm();

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideOrderExecutedWithPriceMessage singleSideOrderExecutedWithPriceMessage = new SingleSideOrderExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final SingleSideReplaceMessageShortForm singleSideReplaceMessageShortForm = new SingleSideReplaceMessageShortForm();

    private final SingleSideReplaceMessageLongForm singleSideReplaceMessageLongForm = new SingleSideReplaceMessageLongForm();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final QuoteReplaceMessageShortForm quoteReplaceMessageShortForm = new QuoteReplaceMessageShortForm();

    private final QuoteReplaceMessageLongForm quoteReplaceMessageLongForm = new QuoteReplaceMessageLongForm();

    private final QuoteDeleteMessage quoteDeleteMessage = new QuoteDeleteMessage();

    private final BlockDeleteMessage blockDeleteMessage = new BlockDeleteMessage();

    private final NonAuctionOptionsTradeMessage nonAuctionOptionsTradeMessage = new NonAuctionOptionsTradeMessage();

    private final OptionsCrossTradeMessage optionsCrossTradeMessage = new OptionsCrossTradeMessage();

    private final BrokenTradeOrOrderExecutionMessage brokenTradeOrOrderExecutionMessage = new BrokenTradeOrOrderExecutionMessage();

    private final NetOrderImbalanceIndicatorMessage netOrderImbalanceIndicatorMessage = new NetOrderImbalanceIndicatorMessage();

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
     * @throws omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'L':
                baseReferenceMessage.wrap(buffer, offset, end);
                return baseReferenceMessage;
            case 'R':
                optionDirectoryMessage.wrap(buffer, offset, end);
                return optionDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'O':
                optionOpenMessage.wrap(buffer, offset, end);
                return optionOpenMessage;
            case 'a':
                addOrderMessageShortForm.wrap(buffer, offset, end);
                return addOrderMessageShortForm;
            case 'A':
                addOrderMessageLongForm.wrap(buffer, offset, end);
                return addOrderMessageLongForm;
            case 'j':
                addQuoteMessageShortForm.wrap(buffer, offset, end);
                return addQuoteMessageShortForm;
            case 'J':
                addQuoteMessageLongForm.wrap(buffer, offset, end);
                return addQuoteMessageLongForm;
            case 'E':
                singleSideExecutedMessage.wrap(buffer, offset, end);
                return singleSideExecutedMessage;
            case 'C':
                singleSideOrderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return singleSideOrderExecutedWithPriceMessage;
            case 'X':
                orderCancelMessage.wrap(buffer, offset, end);
                return orderCancelMessage;
            case 'u':
                singleSideReplaceMessageShortForm.wrap(buffer, offset, end);
                return singleSideReplaceMessageShortForm;
            case 'U':
                singleSideReplaceMessageLongForm.wrap(buffer, offset, end);
                return singleSideReplaceMessageLongForm;
            case 'D':
                singleSideDeleteMessage.wrap(buffer, offset, end);
                return singleSideDeleteMessage;
            case 'G':
                singleSideUpdateMessage.wrap(buffer, offset, end);
                return singleSideUpdateMessage;
            case 'k':
                quoteReplaceMessageShortForm.wrap(buffer, offset, end);
                return quoteReplaceMessageShortForm;
            case 'K':
                quoteReplaceMessageLongForm.wrap(buffer, offset, end);
                return quoteReplaceMessageLongForm;
            case 'Y':
                quoteDeleteMessage.wrap(buffer, offset, end);
                return quoteDeleteMessage;
            case 'Z':
                blockDeleteMessage.wrap(buffer, offset, end);
                return blockDeleteMessage;
            case 'P':
                nonAuctionOptionsTradeMessage.wrap(buffer, offset, end);
                return nonAuctionOptionsTradeMessage;
            case 'Q':
                optionsCrossTradeMessage.wrap(buffer, offset, end);
                return optionsCrossTradeMessage;
            case 'B':
                brokenTradeOrOrderExecutionMessage.wrap(buffer, offset, end);
                return brokenTradeOrOrderExecutionMessage;
            case 'I':
                netOrderImbalanceIndicatorMessage.wrap(buffer, offset, end);
                return netOrderImbalanceIndicatorMessage;
            default:
                return null;
        }
    }
}
