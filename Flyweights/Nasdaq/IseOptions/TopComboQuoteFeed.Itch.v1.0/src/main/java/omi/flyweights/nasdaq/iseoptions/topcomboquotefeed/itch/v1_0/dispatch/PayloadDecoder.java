package omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.dispatch;

import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.ComplexStrategyDirectoryMessage;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.ComplexStrategyTickerMessage;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.StrategyBestAskUpdate;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.StrategyBestBidAndAskUpdate;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.StrategyBestBidUpdate;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.StrategyOpenClosedMessage;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.StrategyTradingActionMessage;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final ComplexStrategyDirectoryMessage complexStrategyDirectoryMessage = new ComplexStrategyDirectoryMessage();

    private final StrategyOpenClosedMessage strategyOpenClosedMessage = new StrategyOpenClosedMessage();

    private final StrategyTradingActionMessage strategyTradingActionMessage = new StrategyTradingActionMessage();

    private final StrategyBestBidAndAskUpdate strategyBestBidAndAskUpdate = new StrategyBestBidAndAskUpdate();

    private final StrategyBestBidUpdate strategyBestBidUpdate = new StrategyBestBidUpdate();

    private final StrategyBestAskUpdate strategyBestAskUpdate = new StrategyBestAskUpdate();

    private final ComplexStrategyTickerMessage complexStrategyTickerMessage = new ComplexStrategyTickerMessage();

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
     * @throws omi.flyweights.nasdaq.iseoptions.topcomboquotefeed.itch.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                complexStrategyDirectoryMessage.wrap(buffer, offset, end);
                return complexStrategyDirectoryMessage;
            case 'O':
                strategyOpenClosedMessage.wrap(buffer, offset, end);
                return strategyOpenClosedMessage;
            case 'H':
                strategyTradingActionMessage.wrap(buffer, offset, end);
                return strategyTradingActionMessage;
            case 'C':
                strategyBestBidAndAskUpdate.wrap(buffer, offset, end);
                return strategyBestBidAndAskUpdate;
            case 'D':
                strategyBestBidUpdate.wrap(buffer, offset, end);
                return strategyBestBidUpdate;
            case 'E':
                strategyBestAskUpdate.wrap(buffer, offset, end);
                return strategyBestAskUpdate;
            case 't':
                complexStrategyTickerMessage.wrap(buffer, offset, end);
                return complexStrategyTickerMessage;
            default:
                return null;
        }
    }
}
