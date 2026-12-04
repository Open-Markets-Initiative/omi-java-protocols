package omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.dispatch;

import java.util.Optional;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.ComplexStrategyDirectoryMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.ComplexStrategyTickerMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.StrategyDepthIncrementalMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.StrategyOpenClosedMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.StrategyTradingActionMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application.SystemEventMessage;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.Message;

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
        if (sequencedMessageType == 'S') {
            message = new SystemEventMessage();
        } else if (sequencedMessageType == 'R') {
            message = new ComplexStrategyDirectoryMessage();
        } else if (sequencedMessageType == 'H') {
            message = new StrategyTradingActionMessage();
        } else if (sequencedMessageType == 'O') {
            message = new StrategyOpenClosedMessage();
        } else if (sequencedMessageType == 'K') {
            message = new StrategyDepthIncrementalMessage();
        } else if (sequencedMessageType == 't') {
            message = new ComplexStrategyTickerMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
