package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.dispatch;

import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.AssetOpenInterestMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.CasReferencePriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedAssetOpenInterestMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedMarketWatchRoundRobinMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedOnlyMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedSpreadMarketByPriceDeltaMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedTickerAndMarketIndexMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.IndicesMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.IndustryIndexUpdateMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.InstrumentMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.LimitPriceProtectionRangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketStatusMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityOpenPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SpreadCombinationMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SpreadMarketByPriceDeltaMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SystemInformationBroadcastMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.TickerAndMarketIndexMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.TurnoverExceededMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.session.CircuitCheckMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Message;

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
        } else if (transactionCode == 6532L) {
            message = new BroadcastJournalVctMessage();
        } else if (transactionCode == 6013L) {
            message = new SecurityOpenPriceMessage();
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
        } else if (transactionCode == 7200L) {
            message = new MarketByOrderAndMarketByPriceMessage();
        } else if (transactionCode == 7208L) {
            message = new OnlyMarketByPriceMessage();
        } else if (transactionCode == 17208L) {
            message = new EnhancedOnlyMarketByPriceMessage();
        } else if (transactionCode == 7202L) {
            message = new TickerAndMarketIndexMessage();
        } else if (transactionCode == 17202L) {
            message = new EnhancedTickerAndMarketIndexMessage();
        } else if (transactionCode == 7201L) {
            message = new MarketWatchRoundRobinMessage();
        } else if (transactionCode == 17201L) {
            message = new EnhancedMarketWatchRoundRobinMessage();
        } else if (transactionCode == 7207L) {
            message = new IndicesMessage();
        } else if (transactionCode == 7203L) {
            message = new IndustryIndexUpdateMessage();
        } else if (transactionCode == 7211L) {
            message = new SpreadMarketByPriceDeltaMessage();
        } else if (transactionCode == 17211L) {
            message = new EnhancedSpreadMarketByPriceDeltaMessage();
        } else if (transactionCode == 7130L) {
            message = new AssetOpenInterestMessage();
        } else if (transactionCode == 17130L) {
            message = new EnhancedAssetOpenInterestMessage();
        } else if (transactionCode == 7220L) {
            message = new LimitPriceProtectionRangeMessage();
        } else if (transactionCode == 7338L) {
            message = new CasReferencePriceMessage();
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
        } else if (transactionCode == 6571L) {
            message = new MarketStatusMessage();
        } else if (transactionCode == 6541L) {
            message = new CircuitCheckMessage();
        } else if (transactionCode == 7309L) {
            message = new SpreadCombinationMasterChangeMessage();
        } else if (transactionCode == 7341L) {
            message = new SpreadCombinationMasterChangeMessage();
        } else if (transactionCode == 7206L) {
            message = new SystemInformationBroadcastMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
