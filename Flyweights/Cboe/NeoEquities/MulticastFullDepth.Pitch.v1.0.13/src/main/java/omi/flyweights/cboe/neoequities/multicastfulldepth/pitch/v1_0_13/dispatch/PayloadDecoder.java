package omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.dispatch;

import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.AddOrderMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.InstrumentDirectoryMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.ModifyOrderMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.ReduceSizeMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.TradeCorrectionMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.TradeMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application.UnitClearMessage;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final InstrumentDirectoryMessage instrumentDirectoryMessage = new InstrumentDirectoryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ReduceSizeMessage reduceSizeMessage = new ReduceSizeMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final TradeCorrectionMessage tradeCorrectionMessage = new TradeCorrectionMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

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
     * @throws omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 96L) {
            instrumentDirectoryMessage.wrap(buffer, offset, end);
            return instrumentDirectoryMessage;
        }
        if (messageType == 97L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 98L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 99L) {
            reduceSizeMessage.wrap(buffer, offset, end);
            return reduceSizeMessage;
        }
        if (messageType == 100L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 101L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 102L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 103L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 104L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 105L) {
            tradeCorrectionMessage.wrap(buffer, offset, end);
            return tradeCorrectionMessage;
        }
        if (messageType == 107L) {
            auctionUpdateMessage.wrap(buffer, offset, end);
            return auctionUpdateMessage;
        }
        if (messageType == 108L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
