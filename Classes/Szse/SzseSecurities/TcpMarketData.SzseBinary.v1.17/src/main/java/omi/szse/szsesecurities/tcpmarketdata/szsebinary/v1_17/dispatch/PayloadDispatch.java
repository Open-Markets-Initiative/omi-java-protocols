package omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.dispatch;

import java.util.Optional;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.AnnouncementsMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.BusinessRejectMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ChannelHeartbeatMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ClientUserInformationReportingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.HeartbeatMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.IndexSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogonMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogoutMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataInCallAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfBidQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfNegotiableTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSecurityLendingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingMatchingDealMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeMarketStatusMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeReferenceNetValueOfFundsSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeStatusOfSecurityMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RetransmittingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfAfterHourTradingBlockTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfAfterHourTradingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfCashAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfEligibleHkStocksMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.SnapshotDataOfSpotBondTradingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.StatisticIndicatorSnapshotMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.StatisticsOfSnapshotDataChannelMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataInCallAuctionMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBidQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBondGeneralPledgedRepoMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfNegotiableTradeMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSecurityLendingMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSpotBondTradingQuotationMessage;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Message;

/**
 * Selects the message a Payload branch holds by its Msg Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 1L) {
            message = new LogonMessage();
        } else if (msgType == 2L) {
            message = new LogoutMessage();
        } else if (msgType == 3L) {
            message = new HeartbeatMessage();
        } else if (msgType == 390095L) {
            message = new ChannelHeartbeatMessage();
        } else if (msgType == 390094L) {
            message = new RetransmittingMessage();
        } else if (msgType == 390093L) {
            message = new ClientUserInformationReportingMessage();
        } else if (msgType == 390090L) {
            message = new StatisticsOfSnapshotDataChannelMessage();
        } else if (msgType == 8L) {
            message = new BusinessRejectMessage();
        } else if (msgType == 390019L) {
            message = new RealTimeMarketStatusMessage();
        } else if (msgType == 390013L) {
            message = new RealTimeStatusOfSecurityMessage();
        } else if (msgType == 390012L) {
            message = new AnnouncementsMessage();
        } else if (msgType == 300111L) {
            message = new SnapshotDataOfCashAuctionMessage();
        } else if (msgType == 300211L) {
            message = new SnapshotDataOfSpotBondTradingMessage();
        } else if (msgType == 300611L) {
            message = new SnapshotDataOfAfterHourTradingBlockTradeMessage();
        } else if (msgType == 303711L) {
            message = new SnapshotDataOfAfterHourTradingMessage();
        } else if (msgType == 306311L) {
            message = new SnapshotDataOfEligibleHkStocksMessage();
        } else if (msgType == 309011L) {
            message = new IndexSnapshotMessage();
        } else if (msgType == 309111L) {
            message = new StatisticIndicatorSnapshotMessage();
        } else if (msgType == 309211L) {
            message = new RealTimeReferenceNetValueOfFundsSnapshotMessage();
        } else if (msgType == 300192L) {
            message = new OrderTickDataInCallAuctionMessage();
        } else if (msgType == 300592L) {
            message = new OrderTickDataOfNegotiableTradeMessage();
        } else if (msgType == 300792L) {
            message = new OrderTickDataOfSecurityLendingMessage();
        } else if (msgType == 300292L) {
            message = new OrderTickDataOfSpotBondTradingMatchingDealMessage();
        } else if (msgType == 300392L) {
            message = new OrderTickDataOfSpotBondTradingQuotationMessage();
        } else if (msgType == 300492L) {
            message = new OrderTickDataOfBidQuotationMessage();
        } else if (msgType == 300191L) {
            message = new TransactionTickDataInCallAuctionMessage();
        } else if (msgType == 300591L) {
            message = new TransactionTickDataOfNegotiableTradeMessage();
        } else if (msgType == 300791L) {
            message = new TransactionTickDataOfSecurityLendingMessage();
        } else if (msgType == 300291L) {
            message = new TransactionTickDataOfBondGeneralPledgedRepoMessage();
        } else if (msgType == 300391L) {
            message = new TransactionTickDataOfSpotBondTradingQuotationMessage();
        } else if (msgType == 300491L) {
            message = new TransactionTickDataOfBidQuotationMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
