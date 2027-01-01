package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.dispatch;

import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.AuctionInquiryMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.AuctionStatusChangeMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.BrokerReactivatedMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.BuyBackMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CallAuctionMarketByPriceMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CallAuctionMarketWatchMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CallAuctionOrderCancelUpdateMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CasEndMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CasReferencePriceMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CasStartMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ClosingEndMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ClosingStartMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.CtsCloseForCasMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.IndicativeCasIndicesMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.IndicativeCtsIndicesMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.IndicesMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.IndicesVixMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.IndustryIndicesMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketCloseMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketOpenMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketOrderRestrictedMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.NormalMarketPreopenEndedMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.PreopenMarketOrderRestrictedMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.PreopenShutdownMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.RevisedPriceBandCompletedMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SecurityOpenPriceMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SecurityStatusChangePreopenMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SymbolStatusChangeActionMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.SystemInformationBroadcastMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.TickerAndMarketIndexMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application.TurnoverExceededMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.session.CircuitCheckMessage;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Message;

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
        } else if (transactionCode == 18720L) {
            message = new SecurityMasterChangeMessage();
        } else if (transactionCode == 7306L) {
            message = new ParticipantMasterChangeMessage();
        } else if (transactionCode == 18130L) {
            message = new SecurityStatusChangeMessage();
        } else if (transactionCode == 18707L) {
            message = new SecurityStatusChangePreopenMessage();
        } else if (transactionCode == 9010L) {
            message = new TurnoverExceededMessage();
        } else if (transactionCode == 9011L) {
            message = new BrokerReactivatedMessage();
        } else if (transactionCode == 18700L) {
            message = new AuctionInquiryMessage();
        } else if (transactionCode == 6581L) {
            message = new AuctionStatusChangeMessage();
        } else if (transactionCode == 6531L) {
            message = new PreopenShutdownMessage();
        } else if (transactionCode == 6664L) {
            message = new PreopenMarketOrderRestrictedMessage();
        } else if (transactionCode == 6571L) {
            message = new NormalMarketPreopenEndedMessage();
        } else if (transactionCode == 6511L) {
            message = new MarketOpenMessage();
        } else if (transactionCode == 6651L) {
            message = new CtsCloseForCasMessage();
        } else if (transactionCode == 6652L) {
            message = new RevisedPriceBandCompletedMessage();
        } else if (transactionCode == 6653L) {
            message = new CasStartMessage();
        } else if (transactionCode == 6654L) {
            message = new MarketOrderRestrictedMessage();
        } else if (transactionCode == 6655L) {
            message = new CasEndMessage();
        } else if (transactionCode == 6521L) {
            message = new MarketCloseMessage();
        } else if (transactionCode == 6583L) {
            message = new ClosingStartMessage();
        } else if (transactionCode == 6584L) {
            message = new ClosingEndMessage();
        } else if (transactionCode == 7764L) {
            message = new SymbolStatusChangeActionMessage();
        } else if (transactionCode == 18703L) {
            message = new TickerAndMarketIndexMessage();
        } else if (transactionCode == 7200L) {
            message = new MarketByOrderAndMarketByPriceMessage();
        } else if (transactionCode == 7208L) {
            message = new OnlyMarketByPriceMessage();
        } else if (transactionCode == 7201L) {
            message = new MarketWatchRoundRobinMessage();
        } else if (transactionCode == 7214L) {
            message = new CallAuctionMarketByPriceMessage();
        } else if (transactionCode == 7215L) {
            message = new CallAuctionMarketWatchMessage();
        } else if (transactionCode == 6013L) {
            message = new SecurityOpenPriceMessage();
        } else if (transactionCode == 6541L) {
            message = new CircuitCheckMessage();
        } else if (transactionCode == 7207L) {
            message = new IndicesMessage();
        } else if (transactionCode == 8207L) {
            message = new IndicativeCtsIndicesMessage();
        } else if (transactionCode == 9207L) {
            message = new IndicativeCasIndicesMessage();
        } else if (transactionCode == 7216L) {
            message = new IndicesVixMessage();
        } else if (transactionCode == 7203L) {
            message = new IndustryIndicesMessage();
        } else if (transactionCode == 18708L) {
            message = new BuyBackMessage();
        } else if (transactionCode == 7210L) {
            message = new CallAuctionOrderCancelUpdateMessage();
        } else if (transactionCode == 7338L) {
            message = new CasReferencePriceMessage();
        } else if (transactionCode == 7206L) {
            message = new SystemInformationBroadcastMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
