package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.dispatch;

import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application.AddOrderMessage;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application.ExtendedStockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application.StockDirectoryMessage;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application.StockTradingActionMessage;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application.SystemEventMessage;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final StockDirectoryMessage stockDirectoryMessage = new StockDirectoryMessage();

    private final ExtendedStockDirectoryMessage extendedStockDirectoryMessage = new ExtendedStockDirectoryMessage();

    private final StockTradingActionMessage stockTradingActionMessage = new StockTradingActionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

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
     * @throws omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                stockDirectoryMessage.wrap(buffer, offset, end);
                return stockDirectoryMessage;
            case 'r':
                extendedStockDirectoryMessage.wrap(buffer, offset, end);
                return extendedStockDirectoryMessage;
            case 'H':
                stockTradingActionMessage.wrap(buffer, offset, end);
                return stockTradingActionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            default:
                return null;
        }
    }
}
