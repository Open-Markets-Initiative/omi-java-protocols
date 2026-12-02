package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.dispatch;

import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.AddOrderNoMpid;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.AddOrderWithMpid;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.CombinationOrderbookLeg;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.EquilibriumPriceUpdate;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderBookDirectory;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderBookStateMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderDeleteMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderExecutedMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.OrderReplaceMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.SecondsMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.SystemEventMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.TickSizeTableEntry;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application.TradeMessage;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectory orderBookDirectory = new OrderBookDirectory();

    private final CombinationOrderbookLeg combinationOrderbookLeg = new CombinationOrderbookLeg();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderNoMpid addOrderNoMpid = new AddOrderNoMpid();

    private final AddOrderWithMpid addOrderWithMpid = new AddOrderWithMpid();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final EquilibriumPriceUpdate equilibriumPriceUpdate = new EquilibriumPriceUpdate();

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
     * @throws omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectory.wrap(buffer, offset, end);
                return orderBookDirectory;
            case 'M':
                combinationOrderbookLeg.wrap(buffer, offset, end);
                return combinationOrderbookLeg;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderNoMpid.wrap(buffer, offset, end);
                return addOrderNoMpid;
            case 'F':
                addOrderWithMpid.wrap(buffer, offset, end);
                return addOrderWithMpid;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'Z':
                equilibriumPriceUpdate.wrap(buffer, offset, end);
                return equilibriumPriceUpdate;
            default:
                return null;
        }
    }
}
