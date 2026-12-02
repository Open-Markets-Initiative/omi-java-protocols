package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.dispatch;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.AddOrderLongMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.AddOrderShortMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.AddQuoteLongMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.AddQuoteShortMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.AuctionNotificationMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.BaseReferenceMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.BlockDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.BrokenTradeOrderExecutedMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.NonAuctionOptionsTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.OptionDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.OptionsCrossTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.OrderReplaceLongMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.OrderReplaceShortMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.QuoteReplaceLongMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.QuoteReplaceShortMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SecurityOpenMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideCancelMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideExecutedWithPriceMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideReplaceLongMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideReplaceShortMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SingleSideUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final BaseReferenceMessage baseReferenceMessage = new BaseReferenceMessage();

    private final OptionDirectoryMessage optionDirectoryMessage = new OptionDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final SecurityOpenMessage securityOpenMessage = new SecurityOpenMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddQuoteShortMessage addQuoteShortMessage = new AddQuoteShortMessage();

    private final AddQuoteLongMessage addQuoteLongMessage = new AddQuoteLongMessage();

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideExecutedWithPriceMessage singleSideExecutedWithPriceMessage = new SingleSideExecutedWithPriceMessage();

    private final SingleSideCancelMessage singleSideCancelMessage = new SingleSideCancelMessage();

    private final SingleSideReplaceShortMessage singleSideReplaceShortMessage = new SingleSideReplaceShortMessage();

    private final SingleSideReplaceLongMessage singleSideReplaceLongMessage = new SingleSideReplaceLongMessage();

    private final OrderReplaceShortMessage orderReplaceShortMessage = new OrderReplaceShortMessage();

    private final OrderReplaceLongMessage orderReplaceLongMessage = new OrderReplaceLongMessage();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final QuoteReplaceShortMessage quoteReplaceShortMessage = new QuoteReplaceShortMessage();

    private final QuoteReplaceLongMessage quoteReplaceLongMessage = new QuoteReplaceLongMessage();

    private final QuoteDeleteMessage quoteDeleteMessage = new QuoteDeleteMessage();

    private final BlockDeleteMessage blockDeleteMessage = new BlockDeleteMessage();

    private final NonAuctionOptionsTradeMessage nonAuctionOptionsTradeMessage = new NonAuctionOptionsTradeMessage();

    private final OptionsCrossTradeMessage optionsCrossTradeMessage = new OptionsCrossTradeMessage();

    private final BrokenTradeOrderExecutedMessage brokenTradeOrderExecutedMessage = new BrokenTradeOrderExecutedMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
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
                addOrderShortMessage.wrap(buffer, offset, end);
                return addOrderShortMessage;
            case 'A':
                addOrderLongMessage.wrap(buffer, offset, end);
                return addOrderLongMessage;
            case 'j':
                addQuoteShortMessage.wrap(buffer, offset, end);
                return addQuoteShortMessage;
            case 'J':
                addQuoteLongMessage.wrap(buffer, offset, end);
                return addQuoteLongMessage;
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
                singleSideReplaceShortMessage.wrap(buffer, offset, end);
                return singleSideReplaceShortMessage;
            case 'U':
                singleSideReplaceLongMessage.wrap(buffer, offset, end);
                return singleSideReplaceLongMessage;
            case 'v':
                orderReplaceShortMessage.wrap(buffer, offset, end);
                return orderReplaceShortMessage;
            case 'V':
                orderReplaceLongMessage.wrap(buffer, offset, end);
                return orderReplaceLongMessage;
            case 'D':
                singleSideDeleteMessage.wrap(buffer, offset, end);
                return singleSideDeleteMessage;
            case 'G':
                singleSideUpdateMessage.wrap(buffer, offset, end);
                return singleSideUpdateMessage;
            case 'k':
                quoteReplaceShortMessage.wrap(buffer, offset, end);
                return quoteReplaceShortMessage;
            case 'K':
                quoteReplaceLongMessage.wrap(buffer, offset, end);
                return quoteReplaceLongMessage;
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
                brokenTradeOrderExecutedMessage.wrap(buffer, offset, end);
                return brokenTradeOrderExecutedMessage;
            case 'I':
                auctionNotificationMessage.wrap(buffer, offset, end);
                return auctionNotificationMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
