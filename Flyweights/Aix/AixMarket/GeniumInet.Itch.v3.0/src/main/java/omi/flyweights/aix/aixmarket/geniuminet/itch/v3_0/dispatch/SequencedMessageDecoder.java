package omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.dispatch;

import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.AddOrderMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.EquilibriumPriceUpdateMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderBookFlushMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderBookStateMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderDeleteMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderExecutedMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.SecondsMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.ShortSellStatusMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.SystemEventMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.TickSizeTableEntryMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.messages.application.TradeMessage;
import omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final TickSizeTableEntryMessage tickSizeTableEntryMessage = new TickSizeTableEntryMessage();

    private final ShortSellStatusMessage shortSellStatusMessage = new ShortSellStatusMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderBookFlushMessage orderBookFlushMessage = new OrderBookFlushMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final EquilibriumPriceUpdateMessage equilibriumPriceUpdateMessage = new EquilibriumPriceUpdateMessage();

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
     * @throws omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'L':
                tickSizeTableEntryMessage.wrap(buffer, offset, end);
                return tickSizeTableEntryMessage;
            case 'V':
                shortSellStatusMessage.wrap(buffer, offset, end);
                return shortSellStatusMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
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
                equilibriumPriceUpdateMessage.wrap(buffer, offset, end);
                return equilibriumPriceUpdateMessage;
            default:
                return null;
        }
    }
}
