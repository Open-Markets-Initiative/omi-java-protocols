package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.dispatch;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.AddOrModifyOrderMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.AddPriceLevelMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.CancelledTradeMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.ChangePriceLevelMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.ClosePriceMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.DeleteOrderMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.DeletePriceLevelMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.EndOfDayMarketSummaryMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.FixingIndicativePriceMessageMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.FixingLockdownMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.FixingTransitionMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.IndexPricesMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.IntervalPriceLimitNotificationMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.InvestigatedTradeMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketEventMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketSnapshotMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketSnapshotOrderMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketSnapshotPriceLevelMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketStateChangeMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MarketStatisticsMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.MessageBundleMarker;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.NewExpiryMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.NewFuturesStrategyDefinitionMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.NewOptionsMarketDefinitionMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.NewOptionsStrategyDefinitionMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.OldStyleOptionsTradeAndMarketStatsMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.OpenInterestMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.OpenPriceMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.OptionOpenInterestMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.OptionSettlementPriceMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.PreOpenPriceIndicatorMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.RfqMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.SettlementPriceMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.SpotMarketTradeMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.StripInfoMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.SystemTextMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.TradeMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application.TransactionEndMarkerForEmptyLastBundleMessage;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final MarketSnapshotMessage marketSnapshotMessage = new MarketSnapshotMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final SpotMarketTradeMessage spotMarketTradeMessage = new SpotMarketTradeMessage();

    private final InvestigatedTradeMessage investigatedTradeMessage = new InvestigatedTradeMessage();

    private final CancelledTradeMessage cancelledTradeMessage = new CancelledTradeMessage();

    private final MarketStatisticsMessage marketStatisticsMessage = new MarketStatisticsMessage();

    private final MarketStateChangeMessage marketStateChangeMessage = new MarketStateChangeMessage();

    private final SystemTextMessage systemTextMessage = new SystemTextMessage();

    private final OpenInterestMessage openInterestMessage = new OpenInterestMessage();

    private final OpenPriceMessage openPriceMessage = new OpenPriceMessage();

    private final ClosePriceMessage closePriceMessage = new ClosePriceMessage();

    private final SettlementPriceMessage settlementPriceMessage = new SettlementPriceMessage();

    private final IndexPricesMessage indexPricesMessage = new IndexPricesMessage();

    private final EndOfDayMarketSummaryMessage endOfDayMarketSummaryMessage = new EndOfDayMarketSummaryMessage();

    private final MarketEventMessage marketEventMessage = new MarketEventMessage();

    private final PreOpenPriceIndicatorMessage preOpenPriceIndicatorMessage = new PreOpenPriceIndicatorMessage();

    private final StripInfoMessage stripInfoMessage = new StripInfoMessage();

    private final IntervalPriceLimitNotificationMessage intervalPriceLimitNotificationMessage = new IntervalPriceLimitNotificationMessage();

    private final NewFuturesStrategyDefinitionMessage newFuturesStrategyDefinitionMessage = new NewFuturesStrategyDefinitionMessage();

    private final NewExpiryMessage newExpiryMessage = new NewExpiryMessage();

    private final MarketSnapshotOrderMessage marketSnapshotOrderMessage = new MarketSnapshotOrderMessage();

    private final AddOrModifyOrderMessage addOrModifyOrderMessage = new AddOrModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final MessageBundleMarker messageBundleMarker = new MessageBundleMarker();

    private final FixingTransitionMessage fixingTransitionMessage = new FixingTransitionMessage();

    private final FixingLockdownMessage fixingLockdownMessage = new FixingLockdownMessage();

    private final FixingIndicativePriceMessageMessage fixingIndicativePriceMessageMessage = new FixingIndicativePriceMessageMessage();

    private final TransactionEndMarkerForEmptyLastBundleMessage transactionEndMarkerForEmptyLastBundleMessage = new TransactionEndMarkerForEmptyLastBundleMessage();

    private final MarketSnapshotPriceLevelMessage marketSnapshotPriceLevelMessage = new MarketSnapshotPriceLevelMessage();

    private final AddPriceLevelMessage addPriceLevelMessage = new AddPriceLevelMessage();

    private final ChangePriceLevelMessage changePriceLevelMessage = new ChangePriceLevelMessage();

    private final DeletePriceLevelMessage deletePriceLevelMessage = new DeletePriceLevelMessage();

    private final NewOptionsStrategyDefinitionMessage newOptionsStrategyDefinitionMessage = new NewOptionsStrategyDefinitionMessage();

    private final NewOptionsMarketDefinitionMessage newOptionsMarketDefinitionMessage = new NewOptionsMarketDefinitionMessage();

    private final RfqMessage rfqMessage = new RfqMessage();

    private final OptionOpenInterestMessage optionOpenInterestMessage = new OptionOpenInterestMessage();

    private final OptionSettlementPriceMessage optionSettlementPriceMessage = new OptionSettlementPriceMessage();

    private final OldStyleOptionsTradeAndMarketStatsMessage oldStyleOptionsTradeAndMarketStatsMessage = new OldStyleOptionsTradeAndMarketStatsMessage();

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
     * @throws omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'C':
                marketSnapshotMessage.wrap(buffer, offset, end);
                return marketSnapshotMessage;
            case 'G':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'Y':
                spotMarketTradeMessage.wrap(buffer, offset, end);
                return spotMarketTradeMessage;
            case 'H':
                investigatedTradeMessage.wrap(buffer, offset, end);
                return investigatedTradeMessage;
            case 'I':
                cancelledTradeMessage.wrap(buffer, offset, end);
                return cancelledTradeMessage;
            case 'J':
                marketStatisticsMessage.wrap(buffer, offset, end);
                return marketStatisticsMessage;
            case 'K':
                marketStateChangeMessage.wrap(buffer, offset, end);
                return marketStateChangeMessage;
            case 'L':
                systemTextMessage.wrap(buffer, offset, end);
                return systemTextMessage;
            case 'M':
                openInterestMessage.wrap(buffer, offset, end);
                return openInterestMessage;
            case 'N':
                openPriceMessage.wrap(buffer, offset, end);
                return openPriceMessage;
            case 'c':
                closePriceMessage.wrap(buffer, offset, end);
                return closePriceMessage;
            case 'O':
                settlementPriceMessage.wrap(buffer, offset, end);
                return settlementPriceMessage;
            case 'z':
                indexPricesMessage.wrap(buffer, offset, end);
                return indexPricesMessage;
            case 'u':
                endOfDayMarketSummaryMessage.wrap(buffer, offset, end);
                return endOfDayMarketSummaryMessage;
            case 'f':
                marketEventMessage.wrap(buffer, offset, end);
                return marketEventMessage;
            case 'g':
                preOpenPriceIndicatorMessage.wrap(buffer, offset, end);
                return preOpenPriceIndicatorMessage;
            case 'i':
                stripInfoMessage.wrap(buffer, offset, end);
                return stripInfoMessage;
            case 'V':
                intervalPriceLimitNotificationMessage.wrap(buffer, offset, end);
                return intervalPriceLimitNotificationMessage;
            case '9':
                newFuturesStrategyDefinitionMessage.wrap(buffer, offset, end);
                return newFuturesStrategyDefinitionMessage;
            case 'R':
                newExpiryMessage.wrap(buffer, offset, end);
                return newExpiryMessage;
            case 'D':
                marketSnapshotOrderMessage.wrap(buffer, offset, end);
                return marketSnapshotOrderMessage;
            case 'E':
                addOrModifyOrderMessage.wrap(buffer, offset, end);
                return addOrModifyOrderMessage;
            case 'F':
                deleteOrderMessage.wrap(buffer, offset, end);
                return deleteOrderMessage;
            case 'T':
                messageBundleMarker.wrap(buffer, offset, end);
                return messageBundleMarker;
            case '3':
                fixingTransitionMessage.wrap(buffer, offset, end);
                return fixingTransitionMessage;
            case '4':
                fixingLockdownMessage.wrap(buffer, offset, end);
                return fixingLockdownMessage;
            case '0':
                fixingIndicativePriceMessageMessage.wrap(buffer, offset, end);
                return fixingIndicativePriceMessageMessage;
            case 'e':
                transactionEndMarkerForEmptyLastBundleMessage.wrap(buffer, offset, end);
                return transactionEndMarkerForEmptyLastBundleMessage;
            case 'm':
                marketSnapshotPriceLevelMessage.wrap(buffer, offset, end);
                return marketSnapshotPriceLevelMessage;
            case 't':
                addPriceLevelMessage.wrap(buffer, offset, end);
                return addPriceLevelMessage;
            case 's':
                changePriceLevelMessage.wrap(buffer, offset, end);
                return changePriceLevelMessage;
            case 'r':
                deletePriceLevelMessage.wrap(buffer, offset, end);
                return deletePriceLevelMessage;
            case 'U':
                newOptionsStrategyDefinitionMessage.wrap(buffer, offset, end);
                return newOptionsStrategyDefinitionMessage;
            case 'l':
                newOptionsMarketDefinitionMessage.wrap(buffer, offset, end);
                return newOptionsMarketDefinitionMessage;
            case 'k':
                rfqMessage.wrap(buffer, offset, end);
                return rfqMessage;
            case 'v':
                optionOpenInterestMessage.wrap(buffer, offset, end);
                return optionOpenInterestMessage;
            case 'w':
                optionSettlementPriceMessage.wrap(buffer, offset, end);
                return optionSettlementPriceMessage;
            case 'W':
                oldStyleOptionsTradeAndMarketStatsMessage.wrap(buffer, offset, end);
                return oldStyleOptionsTradeAndMarketStatsMessage;
            default:
                return null;
        }
    }
}
