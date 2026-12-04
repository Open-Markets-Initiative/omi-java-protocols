package omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.dispatch;

import java.util.Optional;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AgreementTradingOrderTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AnnouncementMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AuctionTradingSnapshotMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotMatchingLargeOrderTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotMatchingLargeTradeTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotTradingSnapshotMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BusinessRejectMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.ChannelHeartbeatMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.HeartbeatMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.IndexSnapshotMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.LogonMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.LogoutMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.RetransmissionMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SecuritiesLendingOrderTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SecuritiesLendingTradeTickMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SecurityRealTimeStatusMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SnapshotChannelStatisticsMessage;
import omi.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.types.Message;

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
        } else if (msgType == 301000L) {
            message = new ChannelHeartbeatMessage();
        } else if (msgType == 302000L) {
            message = new RetransmissionMessage();
        } else if (msgType == 303000L) {
            message = new SnapshotChannelStatisticsMessage();
        } else if (msgType == 8L) {
            message = new BusinessRejectMessage();
        } else if (msgType == 304000L) {
            message = new SecurityRealTimeStatusMessage();
        } else if (msgType == 305000L) {
            message = new AnnouncementMessage();
        } else if (msgType == 306001L) {
            message = new BondSpotTradingSnapshotMessage();
        } else if (msgType == 306002L) {
            message = new AuctionTradingSnapshotMessage();
        } else if (msgType == 306003L) {
            message = new IndexSnapshotMessage();
        } else if (msgType == 307011L) {
            message = new BondSpotMatchingLargeOrderTickMessage();
        } else if (msgType == 307021L) {
            message = new AgreementTradingOrderTickMessage();
        } else if (msgType == 307023L) {
            message = new SecuritiesLendingOrderTickMessage();
        } else if (msgType == 308011L) {
            message = new BondSpotMatchingLargeTradeTickMessage();
        } else if (msgType == 308012L) {
            message = new BondSpotNegotiatedTradeTickMessage();
        } else if (msgType == 308023L) {
            message = new SecuritiesLendingTradeTickMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
