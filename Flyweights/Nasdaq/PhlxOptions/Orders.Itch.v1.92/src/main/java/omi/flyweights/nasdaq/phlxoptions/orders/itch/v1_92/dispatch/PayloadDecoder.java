package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.dispatch;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.AuctionNotificationMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.ComplexAuctionNotificationMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.ComplexOrderMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.ComplexOrderStrategyMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.ComplexTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.OptionsDirectoryMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.SecurityOpenClosedMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.SecurityTradingActionMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.SimpleOrderMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.StrategyOpenClosedMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OptionsDirectoryMessage optionsDirectoryMessage = new OptionsDirectoryMessage();

    private final ComplexOrderStrategyMessage complexOrderStrategyMessage = new ComplexOrderStrategyMessage();

    private final SecurityTradingActionMessage securityTradingActionMessage = new SecurityTradingActionMessage();

    private final ComplexTradingActionMessage complexTradingActionMessage = new ComplexTradingActionMessage();

    private final SecurityOpenClosedMessage securityOpenClosedMessage = new SecurityOpenClosedMessage();

    private final StrategyOpenClosedMessage strategyOpenClosedMessage = new StrategyOpenClosedMessage();

    private final SimpleOrderMessage simpleOrderMessage = new SimpleOrderMessage();

    private final ComplexOrderMessage complexOrderMessage = new ComplexOrderMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

    private final ComplexAuctionNotificationMessage complexAuctionNotificationMessage = new ComplexAuctionNotificationMessage();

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
     * @throws omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'D':
                optionsDirectoryMessage.wrap(buffer, offset, end);
                return optionsDirectoryMessage;
            case 'R':
                complexOrderStrategyMessage.wrap(buffer, offset, end);
                return complexOrderStrategyMessage;
            case 'H':
                securityTradingActionMessage.wrap(buffer, offset, end);
                return securityTradingActionMessage;
            case 'I':
                complexTradingActionMessage.wrap(buffer, offset, end);
                return complexTradingActionMessage;
            case 'P':
                securityOpenClosedMessage.wrap(buffer, offset, end);
                return securityOpenClosedMessage;
            case 'Q':
                strategyOpenClosedMessage.wrap(buffer, offset, end);
                return strategyOpenClosedMessage;
            case 'O':
                simpleOrderMessage.wrap(buffer, offset, end);
                return simpleOrderMessage;
            case 'X':
                complexOrderMessage.wrap(buffer, offset, end);
                return complexOrderMessage;
            case 'A':
                auctionNotificationMessage.wrap(buffer, offset, end);
                return auctionNotificationMessage;
            case 'C':
                complexAuctionNotificationMessage.wrap(buffer, offset, end);
                return complexAuctionNotificationMessage;
            default:
                return null;
        }
    }
}
