package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.dispatch;

import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.AddOrderMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.CalculatedValueMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.ModifyOrderMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.OrderExecutedAtPriceMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.ReduceSizeMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.TradeMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedAtPriceMessage orderExecutedAtPriceMessage = new OrderExecutedAtPriceMessage();

    private final ReduceSizeMessage reduceSizeMessage = new ReduceSizeMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final CalculatedValueMessage calculatedValueMessage = new CalculatedValueMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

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
     * @throws omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 59L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 55L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 56L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 88L) {
            orderExecutedAtPriceMessage.wrap(buffer, offset, end);
            return orderExecutedAtPriceMessage;
        }
        if (messageType == 57L) {
            reduceSizeMessage.wrap(buffer, offset, end);
            return reduceSizeMessage;
        }
        if (messageType == 58L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 60L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 61L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 62L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 227L) {
            calculatedValueMessage.wrap(buffer, offset, end);
            return calculatedValueMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        if (messageType == 89L) {
            auctionUpdateMessage.wrap(buffer, offset, end);
            return auctionUpdateMessage;
        }
        if (messageType == 90L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        return null;
    }
}
