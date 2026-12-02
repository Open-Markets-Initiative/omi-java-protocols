package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.dispatch;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.AddOrderMessageLongForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.AddOrderMessageShortForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.AddQuoteMessageLongForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.AddQuoteMessageShortForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.AuctionNotificationMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.BaseReferenceMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.BrokenTradeOrderExecutionMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.NonAuctionOptionsTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.OptionDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.OptionsCrossTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.OrderReplaceMessageShortForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.QuoteReplaceLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.QuoteReplaceShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SecurityOpenMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideCancelMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideExecutedWithPriceMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideReplaceLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideReplaceMessageLongForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideReplaceMessageShortForm;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SingleSideUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Message;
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

    private final SecurityOpenMessage securityOpenMessage = new SecurityOpenMessage();

    private final AddOrderMessageShortForm addOrderMessageShortForm = new AddOrderMessageShortForm();

    private final AddOrderMessageLongForm addOrderMessageLongForm = new AddOrderMessageLongForm();

    private final AddQuoteMessageShortForm addQuoteMessageShortForm = new AddQuoteMessageShortForm();

    private final AddQuoteMessageLongForm addQuoteMessageLongForm = new AddQuoteMessageLongForm();

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideExecutedWithPriceMessage singleSideExecutedWithPriceMessage = new SingleSideExecutedWithPriceMessage();

    private final SingleSideCancelMessage singleSideCancelMessage = new SingleSideCancelMessage();

    private final SingleSideReplaceMessageShortForm singleSideReplaceMessageShortForm = new SingleSideReplaceMessageShortForm();

    private final SingleSideReplaceMessageLongForm singleSideReplaceMessageLongForm = new SingleSideReplaceMessageLongForm();

    private final OrderReplaceMessageShortForm orderReplaceMessageShortForm = new OrderReplaceMessageShortForm();

    private final SingleSideReplaceLongFormMessage singleSideReplaceLongFormMessage = new SingleSideReplaceLongFormMessage();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final QuoteReplaceShortFormMessage quoteReplaceShortFormMessage = new QuoteReplaceShortFormMessage();

    private final QuoteReplaceLongFormMessage quoteReplaceLongFormMessage = new QuoteReplaceLongFormMessage();

    private final QuoteDeleteMessage quoteDeleteMessage = new QuoteDeleteMessage();

    private final NonAuctionOptionsTradeMessage nonAuctionOptionsTradeMessage = new NonAuctionOptionsTradeMessage();

    private final OptionsCrossTradeMessage optionsCrossTradeMessage = new OptionsCrossTradeMessage();

    private final BrokenTradeOrderExecutionMessage brokenTradeOrderExecutionMessage = new BrokenTradeOrderExecutionMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.DecodeException when the bytes are too few for the message selected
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
                securityOpenMessage.wrap(buffer, offset, end);
                return securityOpenMessage;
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
                singleSideExecutedWithPriceMessage.wrap(buffer, offset, end);
                return singleSideExecutedWithPriceMessage;
            case 'X':
                singleSideCancelMessage.wrap(buffer, offset, end);
                return singleSideCancelMessage;
            case 'u':
                singleSideReplaceMessageShortForm.wrap(buffer, offset, end);
                return singleSideReplaceMessageShortForm;
            case 'U':
                singleSideReplaceMessageLongForm.wrap(buffer, offset, end);
                return singleSideReplaceMessageLongForm;
            case 'v':
                orderReplaceMessageShortForm.wrap(buffer, offset, end);
                return orderReplaceMessageShortForm;
            case 'V':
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
            case 'P':
                nonAuctionOptionsTradeMessage.wrap(buffer, offset, end);
                return nonAuctionOptionsTradeMessage;
            case 'Q':
                optionsCrossTradeMessage.wrap(buffer, offset, end);
                return optionsCrossTradeMessage;
            case 'B':
                brokenTradeOrderExecutionMessage.wrap(buffer, offset, end);
                return brokenTradeOrderExecutionMessage;
            case 'I':
                auctionNotificationMessage.wrap(buffer, offset, end);
                return auctionNotificationMessage;
            default:
                return null;
        }
    }
}
