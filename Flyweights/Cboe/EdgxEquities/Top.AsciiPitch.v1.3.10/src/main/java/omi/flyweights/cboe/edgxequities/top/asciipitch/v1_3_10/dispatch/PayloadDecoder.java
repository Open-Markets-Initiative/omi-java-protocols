package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.dispatch;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExpandedAskUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExpandedBidUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExpandedSpinMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExpandedTradeMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExpandedTwoSidedUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExtendedAskUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExtendedBidUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExtendedSpinMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExtendedTradeMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ExtendedTwoSidedUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LogonMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LogonRejectedMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LongAskUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LongBidUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LongTradeMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.LongTwoSidedUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.MillisecondsMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.SecondsMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ShortAskUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ShortBidUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ShortTradeMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.ShortTwoSidedUpdateMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonRejectedMessage logonRejectedMessage = new LogonRejectedMessage();

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final MillisecondsMessage millisecondsMessage = new MillisecondsMessage();

    private final ExpandedSpinMessage expandedSpinMessage = new ExpandedSpinMessage();

    private final ExtendedSpinMessage extendedSpinMessage = new ExtendedSpinMessage();

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final ExpandedBidUpdateMessage expandedBidUpdateMessage = new ExpandedBidUpdateMessage();

    private final LongBidUpdateMessage longBidUpdateMessage = new LongBidUpdateMessage();

    private final ShortBidUpdateMessage shortBidUpdateMessage = new ShortBidUpdateMessage();

    private final ExtendedBidUpdateMessage extendedBidUpdateMessage = new ExtendedBidUpdateMessage();

    private final ExpandedAskUpdateMessage expandedAskUpdateMessage = new ExpandedAskUpdateMessage();

    private final LongAskUpdateMessage longAskUpdateMessage = new LongAskUpdateMessage();

    private final ShortAskUpdateMessage shortAskUpdateMessage = new ShortAskUpdateMessage();

    private final ExtendedAskUpdateMessage extendedAskUpdateMessage = new ExtendedAskUpdateMessage();

    private final ExpandedTwoSidedUpdateMessage expandedTwoSidedUpdateMessage = new ExpandedTwoSidedUpdateMessage();

    private final LongTwoSidedUpdateMessage longTwoSidedUpdateMessage = new LongTwoSidedUpdateMessage();

    private final ShortTwoSidedUpdateMessage shortTwoSidedUpdateMessage = new ShortTwoSidedUpdateMessage();

    private final ExtendedTwoSidedUpdateMessage extendedTwoSidedUpdateMessage = new ExtendedTwoSidedUpdateMessage();

    private final ExpandedTradeMessage expandedTradeMessage = new ExpandedTradeMessage();

    private final LongTradeMessage longTradeMessage = new LongTradeMessage();

    private final ShortTradeMessage shortTradeMessage = new ShortTradeMessage();

    private final ExtendedTradeMessage extendedTradeMessage = new ExtendedTradeMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'L':
                logonMessage.wrap(buffer, offset, end);
                return logonMessage;
            case 'J':
                logonRejectedMessage.wrap(buffer, offset, end);
                return logonRejectedMessage;
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'M':
                millisecondsMessage.wrap(buffer, offset, end);
                return millisecondsMessage;
            case 's':
                expandedSpinMessage.wrap(buffer, offset, end);
                return expandedSpinMessage;
            case 'S':
                extendedSpinMessage.wrap(buffer, offset, end);
                return extendedSpinMessage;
            case 'Z':
                timeReferenceMessage.wrap(buffer, offset, end);
                return timeReferenceMessage;
            case 'E':
                expandedBidUpdateMessage.wrap(buffer, offset, end);
                return expandedBidUpdateMessage;
            case 'B':
                longBidUpdateMessage.wrap(buffer, offset, end);
                return longBidUpdateMessage;
            case 'b':
                shortBidUpdateMessage.wrap(buffer, offset, end);
                return shortBidUpdateMessage;
            case 'N':
                extendedBidUpdateMessage.wrap(buffer, offset, end);
                return extendedBidUpdateMessage;
            case 'e':
                expandedAskUpdateMessage.wrap(buffer, offset, end);
                return expandedAskUpdateMessage;
            case 'A':
                longAskUpdateMessage.wrap(buffer, offset, end);
                return longAskUpdateMessage;
            case 'a':
                shortAskUpdateMessage.wrap(buffer, offset, end);
                return shortAskUpdateMessage;
            case 'n':
                extendedAskUpdateMessage.wrap(buffer, offset, end);
                return extendedAskUpdateMessage;
            case 'F':
                expandedTwoSidedUpdateMessage.wrap(buffer, offset, end);
                return expandedTwoSidedUpdateMessage;
            case 'U':
                longTwoSidedUpdateMessage.wrap(buffer, offset, end);
                return longTwoSidedUpdateMessage;
            case 'u':
                shortTwoSidedUpdateMessage.wrap(buffer, offset, end);
                return shortTwoSidedUpdateMessage;
            case 'd':
                extendedTwoSidedUpdateMessage.wrap(buffer, offset, end);
                return extendedTwoSidedUpdateMessage;
            case 'f':
                expandedTradeMessage.wrap(buffer, offset, end);
                return expandedTradeMessage;
            case 'V':
                longTradeMessage.wrap(buffer, offset, end);
                return longTradeMessage;
            case 'v':
                shortTradeMessage.wrap(buffer, offset, end);
                return shortTradeMessage;
            case 'r':
                extendedTradeMessage.wrap(buffer, offset, end);
                return extendedTradeMessage;
            case 't':
                tradingStatusMessage.wrap(buffer, offset, end);
                return tradingStatusMessage;
            default:
                return null;
        }
    }
}
