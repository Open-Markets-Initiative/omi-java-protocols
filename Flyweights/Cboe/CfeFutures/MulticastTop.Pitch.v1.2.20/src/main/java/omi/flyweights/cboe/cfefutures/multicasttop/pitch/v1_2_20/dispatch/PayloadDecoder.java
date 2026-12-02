package omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.dispatch;

import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.EndOfDaySummaryMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.EndOfSessionMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.FuturesInstrumentDefinitionMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.FuturesVarianceSymbolMappingMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.MarketSnapshotLongMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.MarketSnapshotShortMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.OpenInterestMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.PriceLimitsMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.SettlementMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.SingleSideUpdateLongMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.SingleSideUpdateShortMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TimeMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TimeReferenceMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TopTradeMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TradingStatusMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TwoSideUpdateLongMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.TwoSideUpdateShortMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.messages.application.UnitClearMessage;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.types.Message;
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

    private final MarketSnapshotShortMessage marketSnapshotShortMessage = new MarketSnapshotShortMessage();

    private final MarketSnapshotLongMessage marketSnapshotLongMessage = new MarketSnapshotLongMessage();

    private final SingleSideUpdateShortMessage singleSideUpdateShortMessage = new SingleSideUpdateShortMessage();

    private final SingleSideUpdateLongMessage singleSideUpdateLongMessage = new SingleSideUpdateLongMessage();

    private final TwoSideUpdateShortMessage twoSideUpdateShortMessage = new TwoSideUpdateShortMessage();

    private final TwoSideUpdateLongMessage twoSideUpdateLongMessage = new TwoSideUpdateLongMessage();

    private final TopTradeMessage topTradeMessage = new TopTradeMessage();

    private final SettlementMessage settlementMessage = new SettlementMessage();

    private final EndOfDaySummaryMessage endOfDaySummaryMessage = new EndOfDaySummaryMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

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
     * @throws omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_20.types.DecodeException when the bytes are too few for the message selected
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
        if (messageType == 178L) {
            marketSnapshotShortMessage.wrap(buffer, offset, end);
            return marketSnapshotShortMessage;
        }
        if (messageType == 179L) {
            marketSnapshotLongMessage.wrap(buffer, offset, end);
            return marketSnapshotLongMessage;
        }
        if (messageType == 180L) {
            singleSideUpdateShortMessage.wrap(buffer, offset, end);
            return singleSideUpdateShortMessage;
        }
        if (messageType == 181L) {
            singleSideUpdateLongMessage.wrap(buffer, offset, end);
            return singleSideUpdateLongMessage;
        }
        if (messageType == 182L) {
            twoSideUpdateShortMessage.wrap(buffer, offset, end);
            return twoSideUpdateShortMessage;
        }
        if (messageType == 183L) {
            twoSideUpdateLongMessage.wrap(buffer, offset, end);
            return twoSideUpdateLongMessage;
        }
        if (messageType == 184L) {
            topTradeMessage.wrap(buffer, offset, end);
            return topTradeMessage;
        }
        if (messageType == 185L) {
            settlementMessage.wrap(buffer, offset, end);
            return settlementMessage;
        }
        if (messageType == 186L) {
            endOfDaySummaryMessage.wrap(buffer, offset, end);
            return endOfDaySummaryMessage;
        }
        if (messageType == 49L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        if (messageType == 211L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (messageType == 45L) {
            endOfSessionMessage.wrap(buffer, offset, end);
            return endOfSessionMessage;
        }
        return null;
    }
}
