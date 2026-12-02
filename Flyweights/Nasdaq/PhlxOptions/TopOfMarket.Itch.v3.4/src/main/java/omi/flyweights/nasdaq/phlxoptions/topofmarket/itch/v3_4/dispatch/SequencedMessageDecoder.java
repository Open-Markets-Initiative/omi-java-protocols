package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.dispatch;

import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.BrokenTradeReportMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.EndOfReplaySequenceMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.LongBestAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.LongBestBidAndAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.LongBestBidUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.OptionsDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.SecurityOpenClosedMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.ShortBestAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.ShortBestBidAndAskUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.ShortBestBidUpdateMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.TimestampMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TimestampMessage timestampMessage = new TimestampMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionsDirectoryMessage optionsDirectoryMessage = new OptionsDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final SecurityOpenClosedMessage securityOpenClosedMessage = new SecurityOpenClosedMessage();

    private final ShortBestBidAndAskUpdateMessage shortBestBidAndAskUpdateMessage = new ShortBestBidAndAskUpdateMessage();

    private final LongBestBidAndAskUpdateMessage longBestBidAndAskUpdateMessage = new LongBestBidAndAskUpdateMessage();

    private final ShortBestAskUpdateMessage shortBestAskUpdateMessage = new ShortBestAskUpdateMessage();

    private final ShortBestBidUpdateMessage shortBestBidUpdateMessage = new ShortBestBidUpdateMessage();

    private final LongBestAskUpdateMessage longBestAskUpdateMessage = new LongBestAskUpdateMessage();

    private final LongBestBidUpdateMessage longBestBidUpdateMessage = new LongBestBidUpdateMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                timestampMessage.wrap(buffer, offset, end);
                return timestampMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'D':
                optionsDirectoryMessage.wrap(buffer, offset, end);
                return optionsDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'O':
                securityOpenClosedMessage.wrap(buffer, offset, end);
                return securityOpenClosedMessage;
            case 'q':
                shortBestBidAndAskUpdateMessage.wrap(buffer, offset, end);
                return shortBestBidAndAskUpdateMessage;
            case 'Q':
                longBestBidAndAskUpdateMessage.wrap(buffer, offset, end);
                return longBestBidAndAskUpdateMessage;
            case 'a':
                shortBestAskUpdateMessage.wrap(buffer, offset, end);
                return shortBestAskUpdateMessage;
            case 'b':
                shortBestBidUpdateMessage.wrap(buffer, offset, end);
                return shortBestBidUpdateMessage;
            case 'A':
                longBestAskUpdateMessage.wrap(buffer, offset, end);
                return longBestAskUpdateMessage;
            case 'B':
                longBestBidUpdateMessage.wrap(buffer, offset, end);
                return longBestBidUpdateMessage;
            case 'R':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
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
