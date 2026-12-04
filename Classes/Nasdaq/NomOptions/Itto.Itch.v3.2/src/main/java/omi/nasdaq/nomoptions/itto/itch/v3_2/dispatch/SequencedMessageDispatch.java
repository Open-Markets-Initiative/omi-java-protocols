package omi.nasdaq.nomoptions.itto.itch.v3_2.dispatch;

import java.util.Optional;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddOrderMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddOrderMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddQuoteMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddQuoteMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BaseReferenceMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BlockSingleSideDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BrokenTradeOrOrderExecutionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionOpenMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsCrossTradeMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsDirectoryMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsTradeNonAuctionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsTradingActionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OrderCancelMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteReplaceMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteReplaceMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SecondsMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideExecutedMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideExecutedWithPriceMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideReplaceMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideReplaceMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideUpdateMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SystemEventMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

/**
 * Selects the message a Sequenced Message branch holds by its Sequenced Message Type.
 */
public final class SequencedMessageDispatch {

    private SequencedMessageDispatch() {
    }

    /**
     * Decodes the message a Sequenced Message Type selects.
     *
     * @param sequencedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char sequencedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (sequencedMessageType == 'T') {
            message = new SecondsMessage();
        } else if (sequencedMessageType == 'S') {
            message = new SystemEventMessage();
        } else if (sequencedMessageType == 'L') {
            message = new BaseReferenceMessage();
        } else if (sequencedMessageType == 'R') {
            message = new OptionsDirectoryMessage();
        } else if (sequencedMessageType == 'H') {
            message = new OptionsTradingActionMessage();
        } else if (sequencedMessageType == 'O') {
            message = new OptionOpenMessage();
        } else if (sequencedMessageType == 'a') {
            message = new AddOrderMessageShortForm();
        } else if (sequencedMessageType == 'A') {
            message = new AddOrderMessageLongForm();
        } else if (sequencedMessageType == 'j') {
            message = new AddQuoteMessageShortForm();
        } else if (sequencedMessageType == 'J') {
            message = new AddQuoteMessageLongForm();
        } else if (sequencedMessageType == 'E') {
            message = new SingleSideExecutedMessage();
        } else if (sequencedMessageType == 'C') {
            message = new SingleSideExecutedWithPriceMessage();
        } else if (sequencedMessageType == 'X') {
            message = new OrderCancelMessage();
        } else if (sequencedMessageType == 'u') {
            message = new SingleSideReplaceMessageShortForm();
        } else if (sequencedMessageType == 'U') {
            message = new SingleSideReplaceMessageLongForm();
        } else if (sequencedMessageType == 'D') {
            message = new SingleSideDeleteMessage();
        } else if (sequencedMessageType == 'G') {
            message = new SingleSideUpdateMessage();
        } else if (sequencedMessageType == 'k') {
            message = new QuoteReplaceMessageShortForm();
        } else if (sequencedMessageType == 'K') {
            message = new QuoteReplaceMessageLongForm();
        } else if (sequencedMessageType == 'Y') {
            message = new QuoteDeleteMessage();
        } else if (sequencedMessageType == 'Z') {
            message = new BlockSingleSideDeleteMessage();
        } else if (sequencedMessageType == 'P') {
            message = new OptionsTradeNonAuctionMessage();
        } else if (sequencedMessageType == 'Q') {
            message = new OptionsCrossTradeMessage();
        } else if (sequencedMessageType == 'B') {
            message = new BrokenTradeOrOrderExecutionMessage();
        } else if (sequencedMessageType == 'I') {
            message = new NetOrderImbalanceIndicatorMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
