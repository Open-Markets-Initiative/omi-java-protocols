package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.dispatch;

import java.util.Optional;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.AuctionActivityMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BroadcastBuyBackInformationMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BroadcastIndustryIndexMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.BrokerReactivatedMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeInSecurityMasterMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeInSystemStatusParametersMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfAuctionStatusMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfSecurityStatusMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeOfSecurityStatusPreopenMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ChangeParticipantStatusMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.ContingencyBroadcastMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.GeneralMessageBroadcastMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketByOrderMarketByPriceUpdateMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketCloseMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketOpenMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketStatisticsReportMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MarketWatchUpdateMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.MultipleIndexBroadcastMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.NormalMarketPreopenEndedMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.OnlyMarketByPriceUpdateMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.PreopenShutdownMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.SecurityOpenMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.TickerAndMarketIndexMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application.TurnoverLimitExceededMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.session.BroadcastCircuitCheckMessage;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Message;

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
            message = new GeneralMessageBroadcastMessage();
        } else if (transactionCode == 7206L) {
            message = new ChangeInSystemStatusParametersMessage();
        } else if (transactionCode == 7305L) {
            message = new ChangeInSecurityMasterMessage();
        } else if (transactionCode == 7306L) {
            message = new ChangeParticipantStatusMessage();
        } else if (transactionCode == 7320L) {
            message = new ChangeOfSecurityStatusMessage();
        } else if (transactionCode == 7210L) {
            message = new ChangeOfSecurityStatusPreopenMessage();
        } else if (transactionCode == 9010L) {
            message = new TurnoverLimitExceededMessage();
        } else if (transactionCode == 9011L) {
            message = new BrokerReactivatedMessage();
        } else if (transactionCode == 6582L) {
            message = new AuctionActivityMessage();
        } else if (transactionCode == 6581L) {
            message = new ChangeOfAuctionStatusMessage();
        } else if (transactionCode == 6511L) {
            message = new MarketOpenMessage();
        } else if (transactionCode == 6521L) {
            message = new MarketCloseMessage();
        } else if (transactionCode == 6531L) {
            message = new PreopenShutdownMessage();
        } else if (transactionCode == 6571L) {
            message = new NormalMarketPreopenEndedMessage();
        } else if (transactionCode == 7202L) {
            message = new TickerAndMarketIndexMessage();
        } else if (transactionCode == 7200L) {
            message = new MarketByOrderMarketByPriceUpdateMessage();
        } else if (transactionCode == 7208L) {
            message = new OnlyMarketByPriceUpdateMessage();
        } else if (transactionCode == 7201L) {
            message = new MarketWatchUpdateMessage();
        } else if (transactionCode == 6013L) {
            message = new SecurityOpenMessage();
        } else if (transactionCode == 6541L) {
            message = new BroadcastCircuitCheckMessage();
        } else if (transactionCode == 7207L) {
            message = new MultipleIndexBroadcastMessage();
        } else if (transactionCode == 7203L) {
            message = new BroadcastIndustryIndexMessage();
        } else if (transactionCode == 7211L) {
            message = new BroadcastBuyBackInformationMessage();
        } else if (transactionCode == 1833L) {
            message = new MarketStatisticsReportMessage();
        } else if (transactionCode == 5294L) {
            message = new ContingencyBroadcastMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
