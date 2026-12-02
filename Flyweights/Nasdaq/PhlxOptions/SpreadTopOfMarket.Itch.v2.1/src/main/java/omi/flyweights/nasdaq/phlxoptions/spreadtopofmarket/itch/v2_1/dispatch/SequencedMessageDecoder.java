package omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.dispatch;

import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.ComplexStrategyDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.StrategyBestAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.StrategyBestBidAndAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.StrategyBestBidUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.StrategyTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final ComplexStrategyDirectoryMessage complexStrategyDirectoryMessage = new ComplexStrategyDirectoryMessage();

    private final StrategyTradingActionMessage strategyTradingActionMessage = new StrategyTradingActionMessage();

    private final StrategyBestBidAndAskUpdateMessage strategyBestBidAndAskUpdateMessage = new StrategyBestBidAndAskUpdateMessage();

    private final StrategyBestBidUpdateMessage strategyBestBidUpdateMessage = new StrategyBestBidUpdateMessage();

    private final StrategyBestAskUpdateMessage strategyBestAskUpdateMessage = new StrategyBestAskUpdateMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 's':
                complexStrategyDirectoryMessage.wrap(buffer, offset, end);
                return complexStrategyDirectoryMessage;
            case 'H':
                strategyTradingActionMessage.wrap(buffer, offset, end);
                return strategyTradingActionMessage;
            case 'E':
                strategyBestBidAndAskUpdateMessage.wrap(buffer, offset, end);
                return strategyBestBidAndAskUpdateMessage;
            case 'c':
                strategyBestBidUpdateMessage.wrap(buffer, offset, end);
                return strategyBestBidUpdateMessage;
            case 'd':
                strategyBestAskUpdateMessage.wrap(buffer, offset, end);
                return strategyBestAskUpdateMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
