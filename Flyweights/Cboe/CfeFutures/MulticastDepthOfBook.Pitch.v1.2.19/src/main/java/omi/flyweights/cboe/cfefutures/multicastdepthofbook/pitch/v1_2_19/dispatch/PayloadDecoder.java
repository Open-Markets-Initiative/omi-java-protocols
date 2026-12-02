package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.dispatch;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.AddOrderLongMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.AddOrderShortMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.DeleteOrderMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.EndOfDaySummaryMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.FuturesInstrumentDefinitionMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.FuturesVarianceSymbolMappingMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.ModifyOrderLongMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.ModifyOrderShortMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.OpenInterestMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.OrderExecutedMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.PriceLimitsMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.ReduceSizeLongMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.ReduceSizeShortMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.SettlementMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TimeMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TradeBreakMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TradeLongMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TradeShortMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TransactionBeginMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.TransactionEndMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeReferenceMessage timeReferenceMessage = new TimeReferenceMessage();

    private final TimeMessage timeMessage = new TimeMessage();

    private final UnitClearMessage unitClearMessage = new UnitClearMessage();

    private final FuturesInstrumentDefinitionMessage futuresInstrumentDefinitionMessage = new FuturesInstrumentDefinitionMessage();

    private final FuturesVarianceSymbolMappingMessage futuresVarianceSymbolMappingMessage = new FuturesVarianceSymbolMappingMessage();

    private final PriceLimitsMessage priceLimitsMessage = new PriceLimitsMessage();

    private final AddOrderLongMessage addOrderLongMessage = new AddOrderLongMessage();

    private final AddOrderShortMessage addOrderShortMessage = new AddOrderShortMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final ReduceSizeLongMessage reduceSizeLongMessage = new ReduceSizeLongMessage();

    private final ReduceSizeShortMessage reduceSizeShortMessage = new ReduceSizeShortMessage();

    private final ModifyOrderLongMessage modifyOrderLongMessage = new ModifyOrderLongMessage();

    private final ModifyOrderShortMessage modifyOrderShortMessage = new ModifyOrderShortMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final TradeLongMessage tradeLongMessage = new TradeLongMessage();

    private final TradeShortMessage tradeShortMessage = new TradeShortMessage();

    private final TransactionBeginMessage transactionBeginMessage = new TransactionBeginMessage();

    private final TransactionEndMessage transactionEndMessage = new TransactionEndMessage();

    private final TradeBreakMessage tradeBreakMessage = new TradeBreakMessage();

    private final SettlementMessage settlementMessage = new SettlementMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final EndOfDaySummaryMessage endOfDaySummaryMessage = new EndOfDaySummaryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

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
     * @throws omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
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
        if (messageType == 187L) {
            futuresInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return futuresInstrumentDefinitionMessage;
        }
        if (messageType == 250L) {
            futuresVarianceSymbolMappingMessage.wrap(buffer, offset, end);
            return futuresVarianceSymbolMappingMessage;
        }
        if (messageType == 190L) {
            priceLimitsMessage.wrap(buffer, offset, end);
            return priceLimitsMessage;
        }
        if (messageType == 33L) {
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
        if (messageType == 188L) {
            transactionBeginMessage.wrap(buffer, offset, end);
            return transactionBeginMessage;
        }
        if (messageType == 189L) {
            transactionEndMessage.wrap(buffer, offset, end);
            return transactionEndMessage;
        }
        if (messageType == 44L) {
            tradeBreakMessage.wrap(buffer, offset, end);
            return tradeBreakMessage;
        }
        if (messageType == 185L) {
            settlementMessage.wrap(buffer, offset, end);
            return settlementMessage;
        }
        if (messageType == 211L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (messageType == 186L) {
            endOfDaySummaryMessage.wrap(buffer, offset, end);
            return endOfDaySummaryMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
