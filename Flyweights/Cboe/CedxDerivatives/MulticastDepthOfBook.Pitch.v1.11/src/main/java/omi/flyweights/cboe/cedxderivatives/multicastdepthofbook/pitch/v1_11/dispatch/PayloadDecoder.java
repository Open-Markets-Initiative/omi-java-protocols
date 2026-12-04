package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.dispatch;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AuctionCancelMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AuctionLiquidityMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AuctionNotificationMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AuctionSummaryMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.AuctionTradeMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.ComplexInstrumentDefinitionMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.EndOfDaySummaryMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.EndOfSession;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.FastStatusMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.FuturesInstrumentDefinitionMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.ModifyOrderLongMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.ModifyOrderShortMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.OpeningAuctionUpdateMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.OptionsInstrumentDefinitionMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.OrderExecutedAtPriceSizeMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.ReduceSizeLongMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.ReduceSizeShortMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.SettlementMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TimeMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TradeExtendedMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TradeLongMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TradeShortMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TransactionBeginMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.TransactionEndMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.messages.application.WidthUpdateMessage;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeMessage timeMessage = new TimeMessage();

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedAtPriceSizeMessage orderExecutedAtPriceSizeMessage = new OrderExecutedAtPriceSizeMessage();

    private final ReduceSizeLongMessage reduceSizeLongMessage = new ReduceSizeLongMessage();

    private final ReduceSizeShortMessage reduceSizeShortMessage = new ReduceSizeShortMessage();

    private final ModifyOrderLongMessage modifyOrderLongMessage = new ModifyOrderLongMessage();

    private final ModifyOrderShortMessage modifyOrderShortMessage = new ModifyOrderShortMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final TradeExtendedMessage tradeExtendedMessage = new TradeExtendedMessage();

    private final EndOfSession endOfSession = new EndOfSession();

    private final TransactionBeginMessage transactionBeginMessage = new TransactionBeginMessage();

    private final TransactionEndMessage transactionEndMessage = new TransactionEndMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final FastStatusMessage fastStatusMessage = new FastStatusMessage();

    private final AuctionSummaryMessage auctionSummaryMessage = new AuctionSummaryMessage();

    private final OpeningAuctionUpdateMessage openingAuctionUpdateMessage = new OpeningAuctionUpdateMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

    private final AuctionCancelMessage auctionCancelMessage = new AuctionCancelMessage();

    private final AuctionTradeMessage auctionTradeMessage = new AuctionTradeMessage();

    private final AuctionLiquidityMessage auctionLiquidityMessage = new AuctionLiquidityMessage();

    private final WidthUpdateMessage widthUpdateMessage = new WidthUpdateMessage();

    private final FuturesInstrumentDefinitionMessage futuresInstrumentDefinitionMessage = new FuturesInstrumentDefinitionMessage();

    private final OptionsInstrumentDefinitionMessage optionsInstrumentDefinitionMessage = new OptionsInstrumentDefinitionMessage();

    private final ComplexInstrumentDefinitionMessage complexInstrumentDefinitionMessage = new ComplexInstrumentDefinitionMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final SettlementMessage settlementMessage = new SettlementMessage();

    private final EndOfDaySummaryMessage endOfDaySummaryMessage = new EndOfDaySummaryMessage();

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
     * @throws omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 32L) {
            timeMessage.wrap(buffer, offset, end);
            return timeMessage;
        }
        if (messageType == 151L) {
            unitClearMessage.wrap(buffer, offset, end);
            return unitClearMessage;
        }
        if (messageType == 64L) {
            addOrderLongMessage.wrap(buffer, offset, end);
            return addOrderLongMessage;
        }
        if (messageType == 34L) {
            addOrderShortMessage.wrap(buffer, offset, end);
            return addOrderShortMessage;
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
        if (messageType == 65L) {
            tradeLongMessage.wrap(buffer, offset, end);
            return tradeLongMessage;
        }
        if (messageType == 43L) {
            tradeShortMessage.wrap(buffer, offset, end);
            return tradeShortMessage;
        }
        if (messageType == 50L) {
            tradeExtendedMessage.wrap(buffer, offset, end);
            return tradeExtendedMessage;
        }
        if (messageType == 45L) {
            endOfSession.wrap(buffer, offset, end);
            return endOfSession;
        }
        if (messageType == 188L) {
            transactionBeginMessage.wrap(buffer, offset, end);
            return transactionBeginMessage;
        }
        if (messageType == 189L) {
            transactionEndMessage.wrap(buffer, offset, end);
            return transactionEndMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 226L) {
            fastStatusMessage.wrap(buffer, offset, end);
            return fastStatusMessage;
        }
        if (messageType == 150L) {
            auctionSummaryMessage.wrap(buffer, offset, end);
            return auctionSummaryMessage;
        }
        if (messageType == 209L) {
            openingAuctionUpdateMessage.wrap(buffer, offset, end);
            return openingAuctionUpdateMessage;
        }
        if (messageType == 173L) {
            auctionNotificationMessage.wrap(buffer, offset, end);
            return auctionNotificationMessage;
        }
        if (messageType == 174L) {
            auctionCancelMessage.wrap(buffer, offset, end);
            return auctionCancelMessage;
        }
        if (messageType == 223L) {
            auctionTradeMessage.wrap(buffer, offset, end);
            return auctionTradeMessage;
        }
        if (messageType == 222L) {
            auctionLiquidityMessage.wrap(buffer, offset, end);
            return auctionLiquidityMessage;
        }
        if (messageType == 210L) {
            widthUpdateMessage.wrap(buffer, offset, end);
            return widthUpdateMessage;
        }
        if (messageType == 218L) {
            futuresInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return futuresInstrumentDefinitionMessage;
        }
        if (messageType == 219L) {
            optionsInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return optionsInstrumentDefinitionMessage;
        }
        if (messageType == 220L) {
            complexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionMessage;
        }
        if (messageType == 44L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 185L) {
            settlementMessage.wrap(buffer, offset, end);
            return settlementMessage;
        }
        if (messageType == 186L) {
            endOfDaySummaryMessage.wrap(buffer, offset, end);
            return endOfDaySummaryMessage;
        }
        return null;
    }
}
