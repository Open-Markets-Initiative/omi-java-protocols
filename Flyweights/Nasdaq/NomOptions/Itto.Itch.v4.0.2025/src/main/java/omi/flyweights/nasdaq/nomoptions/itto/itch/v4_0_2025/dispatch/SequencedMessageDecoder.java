package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.dispatch;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.AddOrderMessageLongFormMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.AddOrderMessageShortMessageForm;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.AddQuoteMessageLongFormMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.AddQuoteMessageShortFormMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.BrokenTradeOrderExecutedMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.NoiiMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.OptionsCrossTradeMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.OptionsDirectoryMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.OptionsTradeMessagesNonAuction;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.OrderCancelMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.QuoteDeleteMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.QuoteReplaceMessageLongForm;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.QuoteReplaceMessageShortForm;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SecurityOpenMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideChangeMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideExecutedWithPriceMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideReplaceMessageLongForm;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SingleSideReplaceMessageShortForm;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionsDirectoryMessage optionsDirectoryMessage = new OptionsDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final SecurityOpenMessage securityOpenMessage = new SecurityOpenMessage();

    private final AddOrderMessageShortMessageForm addOrderMessageShortMessageForm = new AddOrderMessageShortMessageForm();

    private final AddOrderMessageLongFormMessage addOrderMessageLongFormMessage = new AddOrderMessageLongFormMessage();

    private final AddQuoteMessageShortFormMessage addQuoteMessageShortFormMessage = new AddQuoteMessageShortFormMessage();

    private final AddQuoteMessageLongFormMessage addQuoteMessageLongFormMessage = new AddQuoteMessageLongFormMessage();

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideExecutedWithPriceMessage singleSideExecutedWithPriceMessage = new SingleSideExecutedWithPriceMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final SingleSideReplaceMessageShortForm singleSideReplaceMessageShortForm = new SingleSideReplaceMessageShortForm();

    private final SingleSideReplaceMessageLongForm singleSideReplaceMessageLongForm = new SingleSideReplaceMessageLongForm();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideChangeMessage singleSideChangeMessage = new SingleSideChangeMessage();

    private final QuoteReplaceMessageShortForm quoteReplaceMessageShortForm = new QuoteReplaceMessageShortForm();

    private final QuoteReplaceMessageLongForm quoteReplaceMessageLongForm = new QuoteReplaceMessageLongForm();

    private final QuoteDeleteMessage quoteDeleteMessage = new QuoteDeleteMessage();

    private final OptionsTradeMessagesNonAuction optionsTradeMessagesNonAuction = new OptionsTradeMessagesNonAuction();

    private final OptionsCrossTradeMessage optionsCrossTradeMessage = new OptionsCrossTradeMessage();

    private final BrokenTradeOrderExecutedMessage brokenTradeOrderExecutedMessage = new BrokenTradeOrderExecutedMessage();

    private final NoiiMessage noiiMessage = new NoiiMessage();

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
     * @throws omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                optionsDirectoryMessage.wrap(buffer, offset, end);
                return optionsDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'O':
                securityOpenMessage.wrap(buffer, offset, end);
                return securityOpenMessage;
            case 'a':
                addOrderMessageShortMessageForm.wrap(buffer, offset, end);
                return addOrderMessageShortMessageForm;
            case 'A':
                addOrderMessageLongFormMessage.wrap(buffer, offset, end);
                return addOrderMessageLongFormMessage;
            case 'j':
                addQuoteMessageShortFormMessage.wrap(buffer, offset, end);
                return addQuoteMessageShortFormMessage;
            case 'J':
                addQuoteMessageLongFormMessage.wrap(buffer, offset, end);
                return addQuoteMessageLongFormMessage;
            case 'E':
                singleSideExecutedMessage.wrap(buffer, offset, end);
                return singleSideExecutedMessage;
            case 'C':
                singleSideExecutedWithPriceMessage.wrap(buffer, offset, end);
                return singleSideExecutedWithPriceMessage;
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
                singleSideChangeMessage.wrap(buffer, offset, end);
                return singleSideChangeMessage;
            case 'k':
                quoteReplaceMessageShortForm.wrap(buffer, offset, end);
                return quoteReplaceMessageShortForm;
            case 'K':
                quoteReplaceMessageLongForm.wrap(buffer, offset, end);
                return quoteReplaceMessageLongForm;
            case 'Y':
                quoteDeleteMessage.wrap(buffer, offset, end);
                return quoteDeleteMessage;
            case 'P':
                optionsTradeMessagesNonAuction.wrap(buffer, offset, end);
                return optionsTradeMessagesNonAuction;
            case 'Q':
                optionsCrossTradeMessage.wrap(buffer, offset, end);
                return optionsCrossTradeMessage;
            case 'B':
                brokenTradeOrderExecutedMessage.wrap(buffer, offset, end);
                return brokenTradeOrderExecutedMessage;
            case 'I':
                noiiMessage.wrap(buffer, offset, end);
                return noiiMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
