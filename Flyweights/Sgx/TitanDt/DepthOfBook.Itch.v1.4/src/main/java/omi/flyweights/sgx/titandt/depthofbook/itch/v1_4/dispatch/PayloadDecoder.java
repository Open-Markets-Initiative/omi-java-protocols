package omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.dispatch;

import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.AddOrderMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.CombinationOrderBookDirectoryMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.EquilibriumPriceUpdateMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderBookDirectoryMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderBookStateMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderDeleteMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderExecutedMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.OrderReplaceMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.SecondsMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.SystemEventMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.TickSizeTableEntryMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application.TradeMessage;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SecondsMessage secondsMessage = new SecondsMessage();

    private final OrderBookDirectoryMessage orderBookDirectoryMessage = new OrderBookDirectoryMessage();

    private final CombinationOrderBookDirectoryMessage combinationOrderBookDirectoryMessage = new CombinationOrderBookDirectoryMessage();

    private final TickSizeTableEntryMessage tickSizeTableEntryMessage = new TickSizeTableEntryMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final EquilibriumPriceUpdateMessage equilibriumPriceUpdateMessage = new EquilibriumPriceUpdateMessage();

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
     * @throws omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                secondsMessage.wrap(buffer, offset, end);
                return secondsMessage;
            case 'R':
                orderBookDirectoryMessage.wrap(buffer, offset, end);
                return orderBookDirectoryMessage;
            case 'M':
                combinationOrderBookDirectoryMessage.wrap(buffer, offset, end);
                return combinationOrderBookDirectoryMessage;
            case 'L':
                tickSizeTableEntryMessage.wrap(buffer, offset, end);
                return tickSizeTableEntryMessage;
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
                equilibriumPriceUpdateMessage.wrap(buffer, offset, end);
                return equilibriumPriceUpdateMessage;
            default:
                return null;
        }
    }
}
