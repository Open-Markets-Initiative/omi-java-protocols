package omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.dispatch;

import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AgreementTradingOrderTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.AnnouncementMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotMatchingLargeOrderTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotMatchingLargeTradeTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BondSpotNegotiatedTradeTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.BusinessRejectMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.ChannelHeartbeatMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.LogonMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.LogoutMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.RetransmissionMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SecuritiesLendingOrderTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.messages.application.SecuritiesLendingTradeTickMessage;
import omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.Message;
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

    private final RetransmissionMessage retransmissionMessage = new RetransmissionMessage();

    private final BusinessRejectMessage businessRejectMessage = new BusinessRejectMessage();

    private final AnnouncementMessage announcementMessage = new AnnouncementMessage();

    private final BondSpotMatchingLargeOrderTickMessage bondSpotMatchingLargeOrderTickMessage = new BondSpotMatchingLargeOrderTickMessage();

    private final AgreementTradingOrderTickMessage agreementTradingOrderTickMessage = new AgreementTradingOrderTickMessage();

    private final SecuritiesLendingOrderTickMessage securitiesLendingOrderTickMessage = new SecuritiesLendingOrderTickMessage();

    private final BondSpotMatchingLargeTradeTickMessage bondSpotMatchingLargeTradeTickMessage = new BondSpotMatchingLargeTradeTickMessage();

    private final BondSpotNegotiatedTradeTickMessage bondSpotNegotiatedTradeTickMessage = new BondSpotNegotiatedTradeTickMessage();

    private final SecuritiesLendingTradeTickMessage securitiesLendingTradeTickMessage = new SecuritiesLendingTradeTickMessage();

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
     * @throws omi.flyweights.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.types.DecodeException when the bytes are too few for the message selected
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
        if (msgType == 301000L) {
            channelHeartbeatMessage.wrap(buffer, offset, end);
            return channelHeartbeatMessage;
        }
        if (msgType == 302000L) {
            retransmissionMessage.wrap(buffer, offset, end);
            return retransmissionMessage;
        }
        if (msgType == 8L) {
            businessRejectMessage.wrap(buffer, offset, end);
            return businessRejectMessage;
        }
        if (msgType == 305000L) {
            announcementMessage.wrap(buffer, offset, end);
            return announcementMessage;
        }
        if (msgType == 307011L) {
            bondSpotMatchingLargeOrderTickMessage.wrap(buffer, offset, end);
            return bondSpotMatchingLargeOrderTickMessage;
        }
        if (msgType == 307021L) {
            agreementTradingOrderTickMessage.wrap(buffer, offset, end);
            return agreementTradingOrderTickMessage;
        }
        if (msgType == 307023L) {
            securitiesLendingOrderTickMessage.wrap(buffer, offset, end);
            return securitiesLendingOrderTickMessage;
        }
        if (msgType == 308011L) {
            bondSpotMatchingLargeTradeTickMessage.wrap(buffer, offset, end);
            return bondSpotMatchingLargeTradeTickMessage;
        }
        if (msgType == 308012L) {
            bondSpotNegotiatedTradeTickMessage.wrap(buffer, offset, end);
            return bondSpotNegotiatedTradeTickMessage;
        }
        if (msgType == 308023L) {
            securitiesLendingTradeTickMessage.wrap(buffer, offset, end);
            return securitiesLendingTradeTickMessage;
        }
        return null;
    }
}
