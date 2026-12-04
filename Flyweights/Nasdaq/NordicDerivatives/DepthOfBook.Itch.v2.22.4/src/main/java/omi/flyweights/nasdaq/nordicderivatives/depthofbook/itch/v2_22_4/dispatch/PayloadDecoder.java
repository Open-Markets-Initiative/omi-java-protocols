package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.dispatch;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.AddOrderNoMpidAttribution;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.AddOrderWithMpidAttribution;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.CombinationOrderBookDirectory;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.EquilibriumPriceUpdate;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.ExceptionalMarketMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderBookDirectory;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderBookStateMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderDeleteMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.OrderReplaceMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.QuoteRequestMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.SecondsMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.StressedMarketMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application.TickSizeTableEntry;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;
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

    private final CombinationOrderBookDirectory combinationOrderBookDirectory = new CombinationOrderBookDirectory();

    private final TickSizeTableEntry tickSizeTableEntry = new TickSizeTableEntry();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final OrderBookStateMessage orderBookStateMessage = new OrderBookStateMessage();

    private final StressedMarketMessage stressedMarketMessage = new StressedMarketMessage();

    private final ExceptionalMarketMessage exceptionalMarketMessage = new ExceptionalMarketMessage();

    private final AddOrderNoMpidAttribution addOrderNoMpidAttribution = new AddOrderNoMpidAttribution();

    private final AddOrderWithMpidAttribution addOrderWithMpidAttribution = new AddOrderWithMpidAttribution();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final EquilibriumPriceUpdate equilibriumPriceUpdate = new EquilibriumPriceUpdate();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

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
     * @throws omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.DecodeException when the bytes are too few for the message selected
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
                combinationOrderBookDirectory.wrap(buffer, offset, end);
                return combinationOrderBookDirectory;
            case 'L':
                tickSizeTableEntry.wrap(buffer, offset, end);
                return tickSizeTableEntry;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'O':
                orderBookStateMessage.wrap(buffer, offset, end);
                return orderBookStateMessage;
            case 'K':
                stressedMarketMessage.wrap(buffer, offset, end);
                return stressedMarketMessage;
            case 'X':
                exceptionalMarketMessage.wrap(buffer, offset, end);
                return exceptionalMarketMessage;
            case 'A':
                addOrderNoMpidAttribution.wrap(buffer, offset, end);
                return addOrderNoMpidAttribution;
            case 'F':
                addOrderWithMpidAttribution.wrap(buffer, offset, end);
                return addOrderWithMpidAttribution;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'Z':
                equilibriumPriceUpdate.wrap(buffer, offset, end);
                return equilibriumPriceUpdate;
            case 'q':
                quoteRequestMessage.wrap(buffer, offset, end);
                return quoteRequestMessage;
            default:
                return null;
        }
    }
}
