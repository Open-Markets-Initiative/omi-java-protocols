package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.dispatch;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.AddOrderLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.AddOrderShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.ComplexStrategyAuctionMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.ComplexStrategyDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.ComplexStrategyTradeMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideDeleteMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideExecutedMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideExecutedWithPriceMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideReplaceLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideReplaceShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SingleSideUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.StrategyTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;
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

    private final AddOrderShortFormMessage addOrderShortFormMessage = new AddOrderShortFormMessage();

    private final AddOrderLongFormMessage addOrderLongFormMessage = new AddOrderLongFormMessage();

    private final SingleSideExecutedMessage singleSideExecutedMessage = new SingleSideExecutedMessage();

    private final SingleSideExecutedWithPriceMessage singleSideExecutedWithPriceMessage = new SingleSideExecutedWithPriceMessage();

    private final SingleSideReplaceShortFormMessage singleSideReplaceShortFormMessage = new SingleSideReplaceShortFormMessage();

    private final SingleSideReplaceLongFormMessage singleSideReplaceLongFormMessage = new SingleSideReplaceLongFormMessage();

    private final SingleSideDeleteMessage singleSideDeleteMessage = new SingleSideDeleteMessage();

    private final SingleSideUpdateMessage singleSideUpdateMessage = new SingleSideUpdateMessage();

    private final ComplexStrategyTradeMessage complexStrategyTradeMessage = new ComplexStrategyTradeMessage();

    private final ComplexStrategyAuctionMessage complexStrategyAuctionMessage = new ComplexStrategyAuctionMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.DecodeException when the bytes are too few for the message selected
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
            case 'r':
                addOrderShortFormMessage.wrap(buffer, offset, end);
                return addOrderShortFormMessage;
            case 'o':
                addOrderLongFormMessage.wrap(buffer, offset, end);
                return addOrderLongFormMessage;
            case 't':
                singleSideExecutedMessage.wrap(buffer, offset, end);
                return singleSideExecutedMessage;
            case 'T':
                singleSideExecutedWithPriceMessage.wrap(buffer, offset, end);
                return singleSideExecutedWithPriceMessage;
            case 'i':
                singleSideReplaceShortFormMessage.wrap(buffer, offset, end);
                return singleSideReplaceShortFormMessage;
            case 'I':
                singleSideReplaceLongFormMessage.wrap(buffer, offset, end);
                return singleSideReplaceLongFormMessage;
            case 'D':
                singleSideDeleteMessage.wrap(buffer, offset, end);
                return singleSideDeleteMessage;
            case 'P':
                singleSideUpdateMessage.wrap(buffer, offset, end);
                return singleSideUpdateMessage;
            case 'q':
                complexStrategyTradeMessage.wrap(buffer, offset, end);
                return complexStrategyTradeMessage;
            case 'a':
                complexStrategyAuctionMessage.wrap(buffer, offset, end);
                return complexStrategyAuctionMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
