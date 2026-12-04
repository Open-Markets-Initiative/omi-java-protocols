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
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'T') {
            message = new SecondsMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'L') {
            message = new BaseReferenceMessage();
        } else if (messageType == 'R') {
            message = new OptionsDirectoryMessage();
        } else if (messageType == 'H') {
            message = new OptionsTradingActionMessage();
        } else if (messageType == 'O') {
            message = new OptionOpenMessage();
        } else if (messageType == 'a') {
            message = new AddOrderMessageShortForm();
        } else if (messageType == 'A') {
            message = new AddOrderMessageLongForm();
        } else if (messageType == 'j') {
            message = new AddQuoteMessageShortForm();
        } else if (messageType == 'J') {
            message = new AddQuoteMessageLongForm();
        } else if (messageType == 'E') {
            message = new SingleSideExecutedMessage();
        } else if (messageType == 'C') {
            message = new SingleSideExecutedWithPriceMessage();
        } else if (messageType == 'X') {
            message = new OrderCancelMessage();
        } else if (messageType == 'u') {
            message = new SingleSideReplaceMessageShortForm();
        } else if (messageType == 'U') {
            message = new SingleSideReplaceMessageLongForm();
        } else if (messageType == 'D') {
            message = new SingleSideDeleteMessage();
        } else if (messageType == 'G') {
            message = new SingleSideUpdateMessage();
        } else if (messageType == 'k') {
            message = new QuoteReplaceMessageShortForm();
        } else if (messageType == 'K') {
            message = new QuoteReplaceMessageLongForm();
        } else if (messageType == 'Y') {
            message = new QuoteDeleteMessage();
        } else if (messageType == 'Z') {
            message = new BlockSingleSideDeleteMessage();
        } else if (messageType == 'P') {
            message = new OptionsTradeNonAuctionMessage();
        } else if (messageType == 'Q') {
            message = new OptionsCrossTradeMessage();
        } else if (messageType == 'B') {
            message = new BrokenTradeOrOrderExecutionMessage();
        } else if (messageType == 'I') {
            message = new NetOrderImbalanceIndicatorMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
