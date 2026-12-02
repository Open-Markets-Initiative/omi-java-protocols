package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.dispatch;

import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestAskUpdateLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestAskUpdateShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestBidAndAskUpdateLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestBidAndAskUpdateShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestBidUpdateLongFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.BestBidUpdateShortFormMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.DerivativeDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Udp Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UdpPayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final DerivativeDirectoryMessage derivativeDirectoryMessage = new DerivativeDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final BestBidAndAskUpdateShortFormMessage bestBidAndAskUpdateShortFormMessage = new BestBidAndAskUpdateShortFormMessage();

    private final BestBidAndAskUpdateLongFormMessage bestBidAndAskUpdateLongFormMessage = new BestBidAndAskUpdateLongFormMessage();

    private final BestBidUpdateShortFormMessage bestBidUpdateShortFormMessage = new BestBidUpdateShortFormMessage();

    private final BestAskUpdateShortFormMessage bestAskUpdateShortFormMessage = new BestAskUpdateShortFormMessage();

    private final BestBidUpdateLongFormMessage bestBidUpdateLongFormMessage = new BestBidUpdateLongFormMessage();

    private final BestAskUpdateLongFormMessage bestAskUpdateLongFormMessage = new BestAskUpdateLongFormMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UdpPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'm':
                derivativeDirectoryMessage.wrap(buffer, offset, end);
                return derivativeDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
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
            default:
                return null;
        }
    }
}
