package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.dispatch;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.EndOfCycleMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.EndOfSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.FundingRateMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.ImpliedOrderUpdateMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.MarketStatMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OpenInterestMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OptionInstrumentDefinitionMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OrderDeleteMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OrderPutMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OrderSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.OutrightInstrumentDefinitionMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.RetransmitRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.RetransmitRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.SpreadInstrumentDefinitionMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.SpreadTradeAmendMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.StartOfOptionInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.StartOfOutrightInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.StartOfSpreadInstrumentSnapshotMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradeAmendMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradeBustMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradeMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradeSessionVolumeMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradeSummaryMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application.TradingStatusUpdateMessage;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OutrightInstrumentDefinitionMessage outrightInstrumentDefinitionMessage = new OutrightInstrumentDefinitionMessage();

    private final SpreadInstrumentDefinitionMessage spreadInstrumentDefinitionMessage = new SpreadInstrumentDefinitionMessage();

    private final OptionInstrumentDefinitionMessage optionInstrumentDefinitionMessage = new OptionInstrumentDefinitionMessage();

    private final TradingStatusUpdateMessage tradingStatusUpdateMessage = new TradingStatusUpdateMessage();

    private final OrderPutMessage orderPutMessage = new OrderPutMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final ImpliedOrderUpdateMessage impliedOrderUpdateMessage = new ImpliedOrderUpdateMessage();

    private final TradeSummaryMessage tradeSummaryMessage = new TradeSummaryMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeAmendMessage tradeAmendMessage = new TradeAmendMessage();

    private final SpreadTradeAmendMessage spreadTradeAmendMessage = new SpreadTradeAmendMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final MarketStatMessage marketStatMessage = new MarketStatMessage();

    private final TradeSessionVolumeMessage tradeSessionVolumeMessage = new TradeSessionVolumeMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final FundingRateMessage fundingRateMessage = new FundingRateMessage();

    private final StartOfOutrightInstrumentSnapshotMessage startOfOutrightInstrumentSnapshotMessage = new StartOfOutrightInstrumentSnapshotMessage();

    private final StartOfSpreadInstrumentSnapshotMessage startOfSpreadInstrumentSnapshotMessage = new StartOfSpreadInstrumentSnapshotMessage();

    private final StartOfOptionInstrumentSnapshotMessage startOfOptionInstrumentSnapshotMessage = new StartOfOptionInstrumentSnapshotMessage();

    private final OrderSnapshotMessage orderSnapshotMessage = new OrderSnapshotMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

    private final EndOfCycleMessage endOfCycleMessage = new EndOfCycleMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final RetransmitRejectMessage retransmitRejectMessage = new RetransmitRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10L) {
            outrightInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return outrightInstrumentDefinitionMessage;
        }
        if (templateId == 11L) {
            spreadInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return spreadInstrumentDefinitionMessage;
        }
        if (templateId == 12L) {
            optionInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return optionInstrumentDefinitionMessage;
        }
        if (templateId == 17L) {
            tradingStatusUpdateMessage.wrap(buffer, offset, end);
            return tradingStatusUpdateMessage;
        }
        if (templateId == 20L) {
            orderPutMessage.wrap(buffer, offset, end);
            return orderPutMessage;
        }
        if (templateId == 21L) {
            orderDeleteMessage.wrap(buffer, offset, end);
            return orderDeleteMessage;
        }
        if (templateId == 22L) {
            impliedOrderUpdateMessage.wrap(buffer, offset, end);
            return impliedOrderUpdateMessage;
        }
        if (templateId == 33L) {
            tradeSummaryMessage.wrap(buffer, offset, end);
            return tradeSummaryMessage;
        }
        if (templateId == 30L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 31L) {
            tradeAmendMessage.wrap(buffer, offset, end);
            return tradeAmendMessage;
        }
        if (templateId == 34L) {
            spreadTradeAmendMessage.wrap(buffer, offset, end);
            return spreadTradeAmendMessage;
        }
        if (templateId == 32L) {
            tradeBustMessage.wrap(buffer, offset, end);
            return tradeBustMessage;
        }
        if (templateId == 40L) {
            marketStatMessage.wrap(buffer, offset, end);
            return marketStatMessage;
        }
        if (templateId == 41L) {
            tradeSessionVolumeMessage.wrap(buffer, offset, end);
            return tradeSessionVolumeMessage;
        }
        if (templateId == 42L) {
            openInterestMessage.wrap(buffer, offset, end);
            return openInterestMessage;
        }
        if (templateId == 43L) {
            fundingRateMessage.wrap(buffer, offset, end);
            return fundingRateMessage;
        }
        if (templateId == 110L) {
            startOfOutrightInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfOutrightInstrumentSnapshotMessage;
        }
        if (templateId == 111L) {
            startOfSpreadInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfSpreadInstrumentSnapshotMessage;
        }
        if (templateId == 112L) {
            startOfOptionInstrumentSnapshotMessage.wrap(buffer, offset, end);
            return startOfOptionInstrumentSnapshotMessage;
        }
        if (templateId == 120L) {
            orderSnapshotMessage.wrap(buffer, offset, end);
            return orderSnapshotMessage;
        }
        if (templateId == 122L) {
            endOfSnapshotMessage.wrap(buffer, offset, end);
            return endOfSnapshotMessage;
        }
        if (templateId == 124L) {
            endOfCycleMessage.wrap(buffer, offset, end);
            return endOfCycleMessage;
        }
        if (templateId == 200L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 202L) {
            retransmitRejectMessage.wrap(buffer, offset, end);
            return retransmitRejectMessage;
        }
        return null;
    }
}
