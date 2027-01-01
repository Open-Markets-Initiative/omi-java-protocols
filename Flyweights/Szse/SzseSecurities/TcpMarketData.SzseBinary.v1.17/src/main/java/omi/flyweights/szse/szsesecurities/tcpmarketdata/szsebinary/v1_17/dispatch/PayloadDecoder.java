package omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.dispatch;

import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.AnnouncementsMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.BusinessRejectMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ChannelHeartbeatMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.ClientUserInformationReportingMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogonMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.LogoutMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataInCallAuctionMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfBidQuotationMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfNegotiableTradeMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSecurityLendingMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingMatchingDealMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.OrderTickDataOfSpotBondTradingQuotationMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RealTimeMarketStatusMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.RetransmittingMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.StatisticIndicatorSnapshotMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataInCallAuctionMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBidQuotationMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfBondGeneralPledgedRepoMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfNegotiableTradeMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSecurityLendingMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application.TransactionTickDataOfSpotBondTradingQuotationMessage;
import omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final ChannelHeartbeatMessage channelHeartbeatMessage = new ChannelHeartbeatMessage();

    private final RetransmittingMessage retransmittingMessage = new RetransmittingMessage();

    private final ClientUserInformationReportingMessage clientUserInformationReportingMessage = new ClientUserInformationReportingMessage();

    private final BusinessRejectMessage businessRejectMessage = new BusinessRejectMessage();

    private final RealTimeMarketStatusMessage realTimeMarketStatusMessage = new RealTimeMarketStatusMessage();

    private final AnnouncementsMessage announcementsMessage = new AnnouncementsMessage();

    private final StatisticIndicatorSnapshotMessage statisticIndicatorSnapshotMessage = new StatisticIndicatorSnapshotMessage();

    private final OrderTickDataInCallAuctionMessage orderTickDataInCallAuctionMessage = new OrderTickDataInCallAuctionMessage();

    private final OrderTickDataOfNegotiableTradeMessage orderTickDataOfNegotiableTradeMessage = new OrderTickDataOfNegotiableTradeMessage();

    private final OrderTickDataOfSecurityLendingMessage orderTickDataOfSecurityLendingMessage = new OrderTickDataOfSecurityLendingMessage();

    private final OrderTickDataOfSpotBondTradingMatchingDealMessage orderTickDataOfSpotBondTradingMatchingDealMessage = new OrderTickDataOfSpotBondTradingMatchingDealMessage();

    private final OrderTickDataOfSpotBondTradingQuotationMessage orderTickDataOfSpotBondTradingQuotationMessage = new OrderTickDataOfSpotBondTradingQuotationMessage();

    private final OrderTickDataOfBidQuotationMessage orderTickDataOfBidQuotationMessage = new OrderTickDataOfBidQuotationMessage();

    private final TransactionTickDataInCallAuctionMessage transactionTickDataInCallAuctionMessage = new TransactionTickDataInCallAuctionMessage();

    private final TransactionTickDataOfNegotiableTradeMessage transactionTickDataOfNegotiableTradeMessage = new TransactionTickDataOfNegotiableTradeMessage();

    private final TransactionTickDataOfSecurityLendingMessage transactionTickDataOfSecurityLendingMessage = new TransactionTickDataOfSecurityLendingMessage();

    private final TransactionTickDataOfBondGeneralPledgedRepoMessage transactionTickDataOfBondGeneralPledgedRepoMessage = new TransactionTickDataOfBondGeneralPledgedRepoMessage();

    private final TransactionTickDataOfSpotBondTradingQuotationMessage transactionTickDataOfSpotBondTradingQuotationMessage = new TransactionTickDataOfSpotBondTradingQuotationMessage();

    private final TransactionTickDataOfBidQuotationMessage transactionTickDataOfBidQuotationMessage = new TransactionTickDataOfBidQuotationMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 1L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (msgType == 2L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (msgType == 390095L) {
            channelHeartbeatMessage.wrap(buffer, offset, end);
            return channelHeartbeatMessage;
        }
        if (msgType == 390094L) {
            retransmittingMessage.wrap(buffer, offset, end);
            return retransmittingMessage;
        }
        if (msgType == 390093L) {
            clientUserInformationReportingMessage.wrap(buffer, offset, end);
            return clientUserInformationReportingMessage;
        }
        if (msgType == 8L) {
            businessRejectMessage.wrap(buffer, offset, end);
            return businessRejectMessage;
        }
        if (msgType == 390019L) {
            realTimeMarketStatusMessage.wrap(buffer, offset, end);
            return realTimeMarketStatusMessage;
        }
        if (msgType == 390012L) {
            announcementsMessage.wrap(buffer, offset, end);
            return announcementsMessage;
        }
        if (msgType == 309111L) {
            statisticIndicatorSnapshotMessage.wrap(buffer, offset, end);
            return statisticIndicatorSnapshotMessage;
        }
        if (msgType == 300192L) {
            orderTickDataInCallAuctionMessage.wrap(buffer, offset, end);
            return orderTickDataInCallAuctionMessage;
        }
        if (msgType == 300592L) {
            orderTickDataOfNegotiableTradeMessage.wrap(buffer, offset, end);
            return orderTickDataOfNegotiableTradeMessage;
        }
        if (msgType == 300792L) {
            orderTickDataOfSecurityLendingMessage.wrap(buffer, offset, end);
            return orderTickDataOfSecurityLendingMessage;
        }
        if (msgType == 300292L) {
            orderTickDataOfSpotBondTradingMatchingDealMessage.wrap(buffer, offset, end);
            return orderTickDataOfSpotBondTradingMatchingDealMessage;
        }
        if (msgType == 300392L) {
            orderTickDataOfSpotBondTradingQuotationMessage.wrap(buffer, offset, end);
            return orderTickDataOfSpotBondTradingQuotationMessage;
        }
        if (msgType == 300492L) {
            orderTickDataOfBidQuotationMessage.wrap(buffer, offset, end);
            return orderTickDataOfBidQuotationMessage;
        }
        if (msgType == 300191L) {
            transactionTickDataInCallAuctionMessage.wrap(buffer, offset, end);
            return transactionTickDataInCallAuctionMessage;
        }
        if (msgType == 300591L) {
            transactionTickDataOfNegotiableTradeMessage.wrap(buffer, offset, end);
            return transactionTickDataOfNegotiableTradeMessage;
        }
        if (msgType == 300791L) {
            transactionTickDataOfSecurityLendingMessage.wrap(buffer, offset, end);
            return transactionTickDataOfSecurityLendingMessage;
        }
        if (msgType == 300291L) {
            transactionTickDataOfBondGeneralPledgedRepoMessage.wrap(buffer, offset, end);
            return transactionTickDataOfBondGeneralPledgedRepoMessage;
        }
        if (msgType == 300391L) {
            transactionTickDataOfSpotBondTradingQuotationMessage.wrap(buffer, offset, end);
            return transactionTickDataOfSpotBondTradingQuotationMessage;
        }
        if (msgType == 300491L) {
            transactionTickDataOfBidQuotationMessage.wrap(buffer, offset, end);
            return transactionTickDataOfBidQuotationMessage;
        }
        return null;
    }
}
