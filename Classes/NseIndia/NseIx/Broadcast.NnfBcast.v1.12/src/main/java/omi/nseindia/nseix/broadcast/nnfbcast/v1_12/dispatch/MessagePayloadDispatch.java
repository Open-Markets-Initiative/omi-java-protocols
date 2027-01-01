package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.dispatch;

import java.util.Optional;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.AssetInterestRateChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.AssetOpenInterestMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.CurrencyAssetsMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.InstrumentMasterChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.InterestRateAssetsMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.MarketByAggregateDeltaMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.MarketStatusMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.SpreadCombinationMasterChangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.SpreadMarketByPriceDeltaMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.TickerAndMarketIndexMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.TradeExecutionRangeMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application.TurnoverExceededMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.session.CircuitCheckMessage;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;

/**
 * Selects the message a Message Payload branch holds by its Transaction Code.
 */
public final class MessagePayloadDispatch {

    private MessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Transaction Code selects.
     *
     * @param transactionCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long transactionCode, byte[] data, int offset, int end) {
        Message message;
        if (transactionCode == 6501L) {
            message = new BroadcastJournalVctMessage();
        } else if (transactionCode == 7305L) {
            message = new SecurityMasterChangeMessage();
        } else if (transactionCode == 7340L) {
            message = new SecurityMasterChangeMessage();
        } else if (transactionCode == 7324L) {
            message = new InstrumentMasterChangeMessage();
        } else if (transactionCode == 7306L) {
            message = new ParticipantMasterChangeMessage();
        } else if (transactionCode == 7320L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 7210L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 9010L) {
            message = new TurnoverExceededMessage();
        } else if (transactionCode == 9011L) {
            message = new TurnoverExceededMessage();
        } else if (transactionCode == 6511L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6521L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6522L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6531L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6551L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6571L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 7202L) {
            message = new TickerAndMarketIndexMessage();
        } else if (transactionCode == 7200L) {
            message = new MarketByOrderAndMarketByPriceMessage();
        } else if (transactionCode == 7208L) {
            message = new OnlyMarketByPriceMessage();
        } else if (transactionCode == 7343L) {
            message = new OnlyMarketByPriceMessage();
        } else if (transactionCode == 7201L) {
            message = new MarketWatchRoundRobinMessage();
        } else if (transactionCode == 7213L) {
            message = new CurrencyAssetsMessage();
        } else if (transactionCode == 7214L) {
            message = new InterestRateAssetsMessage();
        } else if (transactionCode == 6541L) {
            message = new CircuitCheckMessage();
        } else if (transactionCode == 7211L) {
            message = new SpreadMarketByPriceDeltaMessage();
        } else if (transactionCode == 7130L) {
            message = new AssetOpenInterestMessage();
        } else if (transactionCode == 6503L) {
            message = new AssetInterestRateChangeMessage();
        } else if (transactionCode == 7220L) {
            message = new TradeExecutionRangeMessage();
        } else if (transactionCode == 7221L) {
            message = new TradeExecutionRangeMessage();
        } else if (transactionCode == 7342L) {
            message = new TradeExecutionRangeMessage();
        } else if (transactionCode == 7215L) {
            message = new MarketByAggregateDeltaMessage();
        } else if (transactionCode == 7216L) {
            message = new MarketByAggregateDeltaMessage();
        } else if (transactionCode == 7309L) {
            message = new SpreadCombinationMasterChangeMessage();
        } else if (transactionCode == 7341L) {
            message = new SpreadCombinationMasterChangeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
