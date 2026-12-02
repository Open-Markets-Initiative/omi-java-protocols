package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.dispatch;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.AddOrderExpandedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.AuctionUpdateMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.InstrumentDefinitionRequestMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.InstrumentDefinitionResponseMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.LoginMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.LoginResponseMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.ModifyOrderLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.ModifyOrderShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.OrderExecutedAtPriceSizeMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.ReduceSizeLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.ReduceSizeShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.RetailPriceImprovementMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.SpinFinishedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.SpinImageAvailableMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.SpinRequestMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.SpinResponseMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TimeMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TradeExpandedMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TradeLongMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TradeShortMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application.UnitClearMessage;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final SpinImageAvailableMessage spinImageAvailableMessage = new SpinImageAvailableMessage();

    private final SpinRequestMessage spinRequestMessage = new SpinRequestMessage();

    private final SpinResponseMessage spinResponseMessage = new SpinResponseMessage();

    private final SpinFinishedMessage spinFinishedMessage = new SpinFinishedMessage();

    private final InstrumentDefinitionRequestMessage instrumentDefinitionRequestMessage = new InstrumentDefinitionRequestMessage();

    private final InstrumentDefinitionResponseMessage instrumentDefinitionResponseMessage = new InstrumentDefinitionResponseMessage();

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final AddOrderExpandedMessage addOrderExpandedMessage = new AddOrderExpandedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedAtPriceSizeMessage orderExecutedAtPriceSizeMessage = new OrderExecutedAtPriceSizeMessage();

    private final ReduceSizeLongMessage reduceSizeLongMessage = new ReduceSizeLongMessage();

    private final ReduceSizeShortMessage reduceSizeShortMessage = new ReduceSizeShortMessage();

    private final ModifyOrderLongMessage modifyOrderLongMessage = new ModifyOrderLongMessage();

    private final ModifyOrderShortMessage modifyOrderShortMessage = new ModifyOrderShortMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final TradeExpandedMessage tradeExpandedMessage = new TradeExpandedMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final EndOfSessionMessage endOfSessionMessage = new EndOfSessionMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final AuctionUpdateMessage auctionUpdateMessage = new AuctionUpdateMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final RetailPriceImprovementMessage retailPriceImprovementMessage = new RetailPriceImprovementMessage();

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
     * @throws omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (messageType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 128L) {
            spinImageAvailableMessage.wrap(buffer, offset, end);
            return spinImageAvailableMessage;
        }
        if (messageType == 129L) {
            spinRequestMessage.wrap(buffer, offset, end);
            return spinRequestMessage;
        }
        if (messageType == 130L) {
            spinResponseMessage.wrap(buffer, offset, end);
            return spinResponseMessage;
        }
        if (messageType == 131L) {
            spinFinishedMessage.wrap(buffer, offset, end);
            return spinFinishedMessage;
        }
        if (messageType == 132L) {
            instrumentDefinitionRequestMessage.wrap(buffer, offset, end);
            return instrumentDefinitionRequestMessage;
        }
        if (messageType == 133L) {
            instrumentDefinitionResponseMessage.wrap(buffer, offset, end);
            return instrumentDefinitionResponseMessage;
        }
        if (messageType == 177L) {
            timeReferenceMessage.wrap(buffer, offset, end);
            return timeReferenceMessage;
        }
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 33L) {
            addOrderLongMessage.wrap(buffer, offset, end);
            return addOrderLongMessage;
        }
        if (messageType == 34L) {
            addOrderShortMessage.wrap(buffer, offset, end);
            return addOrderShortMessage;
        }
        if (messageType == 47L) {
            addOrderExpandedMessage.wrap(buffer, offset, end);
            return addOrderExpandedMessage;
        }
        if (messageType == 35L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 36L) {
            orderExecutedAtPriceSizeMessage.wrap(buffer, offset, end);
            return orderExecutedAtPriceSizeMessage;
        }
        if (messageType == 37L) {
            reduceSizeLongMessage.wrap(buffer, offset, end);
            return reduceSizeLongMessage;
        }
        if (messageType == 38L) {
            reduceSizeShortMessage.wrap(buffer, offset, end);
            return reduceSizeShortMessage;
        }
        if (messageType == 39L) {
            modifyOrderLongMessage.wrap(buffer, offset, end);
            return modifyOrderLongMessage;
        }
        if (messageType == 40L) {
            modifyOrderShortMessage.wrap(buffer, offset, end);
            return modifyOrderShortMessage;
        }
        if (messageType == 41L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 42L) {
            tradeLongMessage.wrap(buffer, offset, end);
            return tradeLongMessage;
        }
        if (messageType == 43L) {
            tradeShortMessage.wrap(buffer, offset, end);
            return tradeShortMessage;
        }
        if (messageType == 48L) {
            tradeExpandedMessage.wrap(buffer, offset, end);
            return tradeExpandedMessage;
        }
        if (messageType == 44L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 149L) {
            auctionUpdateMessage.wrap(buffer, offset, end);
            return auctionUpdateMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 152L) {
            retailPriceImprovementMessage.wrap(buffer, offset, end);
            return retailPriceImprovementMessage;
        }
        return null;
    }
}
