package omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.dispatch;

import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.BrokenTradeReportMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.DerivativeDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.TradeMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final DerivativeDirectoryMessage derivativeDirectoryMessage = new DerivativeDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BrokenTradeReportMessage brokenTradeReportMessage = new BrokenTradeReportMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.tradefeed.itch.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'm':
                derivativeDirectoryMessage.wrap(buffer, offset, end);
                return derivativeDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'R':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'X':
                brokenTradeReportMessage.wrap(buffer, offset, end);
                return brokenTradeReportMessage;
            case 'M':
                endOfReplaySequenceMessage.wrap(buffer, offset, end);
                return endOfReplaySequenceMessage;
            default:
                return null;
        }
    }
}
