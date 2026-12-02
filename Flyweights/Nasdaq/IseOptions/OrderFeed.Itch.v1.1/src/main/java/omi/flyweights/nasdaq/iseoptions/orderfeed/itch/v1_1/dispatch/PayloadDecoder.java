package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.dispatch;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.AuctionMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.OpeningImbalanceMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.OptionDirectoryMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.OrderOnBookMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.SecurityOpenClosedMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application.TradingActionMessage;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionDirectoryMessage optionDirectoryMessage = new OptionDirectoryMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final SecurityOpenClosedMessage securityOpenClosedMessage = new SecurityOpenClosedMessage();

    private final OpeningImbalanceMessage openingImbalanceMessage = new OpeningImbalanceMessage();

    private final OrderOnBookMessage orderOnBookMessage = new OrderOnBookMessage();

    private final AuctionMessage auctionMessage = new AuctionMessage();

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
     * @throws omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'D':
                optionDirectoryMessage.wrap(buffer, offset, end);
                return optionDirectoryMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'O':
                securityOpenClosedMessage.wrap(buffer, offset, end);
                return securityOpenClosedMessage;
            case 'N':
                openingImbalanceMessage.wrap(buffer, offset, end);
                return openingImbalanceMessage;
            case 'B':
                orderOnBookMessage.wrap(buffer, offset, end);
                return orderOnBookMessage;
            case 'A':
                auctionMessage.wrap(buffer, offset, end);
                return auctionMessage;
            default:
                return null;
        }
    }
}
