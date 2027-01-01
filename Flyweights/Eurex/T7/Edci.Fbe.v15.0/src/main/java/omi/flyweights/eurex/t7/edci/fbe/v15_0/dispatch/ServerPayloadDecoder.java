package omi.flyweights.eurex.t7.edci.fbe.v15_0.dispatch;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.CrossRequestNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.DeleteOrderBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.EnterClipRequestNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.ForcedLogoutNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.HeartbeatNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.LegalNotificationBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.LogonResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.LogoutResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.OrderExecReportBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.OrderRejectNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.PartitionListNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.PartyActionReport;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.PartyEntitlementsUpdateReport;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.Reject;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.RetransmitResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.RfqNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.RiskNotificationBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.ServiceAvailabilityMarketBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.SessionListNotification;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.SessionStatusBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.StatusBroadcast;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.TradingActionResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.UserLoginResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application.UserLogoutResponse;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final CrossRequestNotification crossRequestNotification = new CrossRequestNotification();

    private final DeleteOrderBroadcast deleteOrderBroadcast = new DeleteOrderBroadcast();

    private final EnterClipRequestNotification enterClipRequestNotification = new EnterClipRequestNotification();

    private final ForcedLogoutNotification forcedLogoutNotification = new ForcedLogoutNotification();

    private final HeartbeatNotification heartbeatNotification = new HeartbeatNotification();

    private final LegalNotificationBroadcast legalNotificationBroadcast = new LegalNotificationBroadcast();

    private final LogonResponse logonResponse = new LogonResponse();

    private final LogoutResponse logoutResponse = new LogoutResponse();

    private final OrderExecReportBroadcast orderExecReportBroadcast = new OrderExecReportBroadcast();

    private final OrderRejectNotification orderRejectNotification = new OrderRejectNotification();

    private final PartitionListNotification partitionListNotification = new PartitionListNotification();

    private final PartyActionReport partyActionReport = new PartyActionReport();

    private final PartyEntitlementsUpdateReport partyEntitlementsUpdateReport = new PartyEntitlementsUpdateReport();

    private final Reject reject = new Reject();

    private final RetransmitResponse retransmitResponse = new RetransmitResponse();

    private final RfqNotification rfqNotification = new RfqNotification();

    private final RiskNotificationBroadcast riskNotificationBroadcast = new RiskNotificationBroadcast();

    private final ServiceAvailabilityMarketBroadcast serviceAvailabilityMarketBroadcast = new ServiceAvailabilityMarketBroadcast();

    private final SessionListNotification sessionListNotification = new SessionListNotification();

    private final SessionStatusBroadcast sessionStatusBroadcast = new SessionStatusBroadcast();

    private final StatusBroadcast statusBroadcast = new StatusBroadcast();

    private final TradingActionResponse tradingActionResponse = new TradingActionResponse();

    private final UserLoginResponse userLoginResponse = new UserLoginResponse();

    private final UserLogoutResponse userLogoutResponse = new UserLogoutResponse();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.eurex.t7.edci.fbe.v15_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10907L) {
            crossRequestNotification.wrap(buffer, offset, end);
            return crossRequestNotification;
        }
        if (templateId == 10902L) {
            deleteOrderBroadcast.wrap(buffer, offset, end);
            return deleteOrderBroadcast;
        }
        if (templateId == 10906L) {
            enterClipRequestNotification.wrap(buffer, offset, end);
            return enterClipRequestNotification;
        }
        if (templateId == 10012L) {
            forcedLogoutNotification.wrap(buffer, offset, end);
            return forcedLogoutNotification;
        }
        if (templateId == 10023L) {
            heartbeatNotification.wrap(buffer, offset, end);
            return heartbeatNotification;
        }
        if (templateId == 10035L) {
            legalNotificationBroadcast.wrap(buffer, offset, end);
            return legalNotificationBroadcast;
        }
        if (templateId == 10001L) {
            logonResponse.wrap(buffer, offset, end);
            return logonResponse;
        }
        if (templateId == 10003L) {
            logoutResponse.wrap(buffer, offset, end);
            return logoutResponse;
        }
        if (templateId == 10901L) {
            orderExecReportBroadcast.wrap(buffer, offset, end);
            return orderExecReportBroadcast;
        }
        if (templateId == 10014L) {
            orderRejectNotification.wrap(buffer, offset, end);
            return orderRejectNotification;
        }
        if (templateId == 10037L) {
            partitionListNotification.wrap(buffer, offset, end);
            return partitionListNotification;
        }
        if (templateId == 10038L) {
            partyActionReport.wrap(buffer, offset, end);
            return partyActionReport;
        }
        if (templateId == 10034L) {
            partyEntitlementsUpdateReport.wrap(buffer, offset, end);
            return partyEntitlementsUpdateReport;
        }
        if (templateId == 10010L) {
            reject.wrap(buffer, offset, end);
            return reject;
        }
        if (templateId == 10009L) {
            retransmitResponse.wrap(buffer, offset, end);
            return retransmitResponse;
        }
        if (templateId == 10905L) {
            rfqNotification.wrap(buffer, offset, end);
            return rfqNotification;
        }
        if (templateId == 10033L) {
            riskNotificationBroadcast.wrap(buffer, offset, end);
            return riskNotificationBroadcast;
        }
        if (templateId == 10044L) {
            serviceAvailabilityMarketBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityMarketBroadcast;
        }
        if (templateId == 10036L) {
            sessionListNotification.wrap(buffer, offset, end);
            return sessionListNotification;
        }
        if (templateId == 10903L) {
            sessionStatusBroadcast.wrap(buffer, offset, end);
            return sessionStatusBroadcast;
        }
        if (templateId == 10045L) {
            statusBroadcast.wrap(buffer, offset, end);
            return statusBroadcast;
        }
        if (templateId == 10909L) {
            tradingActionResponse.wrap(buffer, offset, end);
            return tradingActionResponse;
        }
        if (templateId == 10019L) {
            userLoginResponse.wrap(buffer, offset, end);
            return userLoginResponse;
        }
        if (templateId == 10024L) {
            userLogoutResponse.wrap(buffer, offset, end);
            return userLogoutResponse;
        }
        return null;
    }
}
