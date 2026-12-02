package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.dispatch;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestAskUpdateLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestAskUpdateShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestBidAndAskUpdateLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestBidAndAskUpdateShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestBidUpdateLongFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BestBidUpdateShortFormMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.BrokenTradeReportMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.OptionsDirectoryMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.SecurityOpenMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.TimestampMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.TradeReportMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimestampMessage timestampMessage = new TimestampMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionsDirectoryMessage optionsDirectoryMessage = new OptionsDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final SecurityOpenMessage securityOpenMessage = new SecurityOpenMessage();

    private final BestBidAndAskUpdateShortFormMessage bestBidAndAskUpdateShortFormMessage = new BestBidAndAskUpdateShortFormMessage();

    private final BestBidAndAskUpdateLongFormMessage bestBidAndAskUpdateLongFormMessage = new BestBidAndAskUpdateLongFormMessage();

    private final BestBidUpdateShortFormMessage bestBidUpdateShortFormMessage = new BestBidUpdateShortFormMessage();

    private final BestAskUpdateShortFormMessage bestAskUpdateShortFormMessage = new BestAskUpdateShortFormMessage();

    private final BestBidUpdateLongFormMessage bestBidUpdateLongFormMessage = new BestBidUpdateLongFormMessage();

    private final BestAskUpdateLongFormMessage bestAskUpdateLongFormMessage = new BestAskUpdateLongFormMessage();

    private final TradeReportMessage tradeReportMessage = new TradeReportMessage();

    private final BrokenTradeReportMessage brokenTradeReportMessage = new BrokenTradeReportMessage();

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
     * @throws omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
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
                securityOpenMessage.wrap(buffer, offset, end);
                return securityOpenMessage;
            case 'q':
                bestBidAndAskUpdateShortFormMessage.wrap(buffer, offset, end);
                return bestBidAndAskUpdateShortFormMessage;
            case 'Q':
                bestBidAndAskUpdateLongFormMessage.wrap(buffer, offset, end);
                return bestBidAndAskUpdateLongFormMessage;
            case 'b':
                bestBidUpdateShortFormMessage.wrap(buffer, offset, end);
                return bestBidUpdateShortFormMessage;
            case 'a':
                bestAskUpdateShortFormMessage.wrap(buffer, offset, end);
                return bestAskUpdateShortFormMessage;
            case 'B':
                bestBidUpdateLongFormMessage.wrap(buffer, offset, end);
                return bestBidUpdateLongFormMessage;
            case 'A':
                bestAskUpdateLongFormMessage.wrap(buffer, offset, end);
                return bestAskUpdateLongFormMessage;
            case 'R':
                tradeReportMessage.wrap(buffer, offset, end);
                return tradeReportMessage;
            case 'X':
                brokenTradeReportMessage.wrap(buffer, offset, end);
                return brokenTradeReportMessage;
            default:
                return null;
        }
    }
}
