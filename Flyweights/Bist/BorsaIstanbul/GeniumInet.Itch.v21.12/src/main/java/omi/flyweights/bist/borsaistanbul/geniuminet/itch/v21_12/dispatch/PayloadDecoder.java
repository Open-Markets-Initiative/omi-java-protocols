package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.dispatch;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.AddOrderNoMpidAttribution;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.AddOrderWithMpidAttribution;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.CombinationOrderBookLeg;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.EquilibriumPriceUpdate;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderBookDirectory;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderBookFlushMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderBookStateMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderDeleteMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderExecutedMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.OrderReplaceMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.SecondsMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.ShortSellStatus;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.SystemEventMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.TickSizeTableEntry;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application.TradeMessage;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;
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

    private final CombinationOrderBookLeg combinationOrderBookLeg = new CombinationOrderBookLeg();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final ShortSellStatus shortSellStatus = new ShortSellStatus();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderNoMpidAttribution addOrderNoMpidAttribution = new AddOrderNoMpidAttribution();

    private final AddOrderWithMpidAttribution addOrderWithMpidAttribution = new AddOrderWithMpidAttribution();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderBookFlushMessage orderBookFlushMessage = new OrderBookFlushMessage();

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
     * @throws omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.DecodeException when the bytes are too few for the message selected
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
                combinationOrderBookLeg.wrap(buffer, offset, end);
                return combinationOrderBookLeg;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'V':
                shortSellStatus.wrap(buffer, offset, end);
                return shortSellStatus;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderNoMpidAttribution.wrap(buffer, offset, end);
                return addOrderNoMpidAttribution;
            case 'F':
                addOrderWithMpidAttribution.wrap(buffer, offset, end);
                return addOrderWithMpidAttribution;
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
            case 'Y':
                orderBookFlushMessage.wrap(buffer, offset, end);
                return orderBookFlushMessage;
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
