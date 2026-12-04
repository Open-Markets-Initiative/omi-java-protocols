package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.dispatch;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DebtInquiryResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteAllOrderNrResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteAllQuoteResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteOrderNrResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.GatewayResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.GwOrderAcknowledgement;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.HeartbeatNotification;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.InquireSessionListResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.LogonResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.LogoutResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.MassQuoteResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ModifyOrderNrResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.NewOrderNrResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.RetransmitResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.RiskNotificationBroadcast;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ServiceAvailabilityBroadcast;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.SessionPasswordChangeResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.SubscribeResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ThrottleUpdateNotification;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.TmTradingSessionStatusBroadcast;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.TradeBroadcast;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.TradeEnhancementBroadcast;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UnsubscribeResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserLoginResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserLogoutResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserPasswordChangeResponse;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final DebtInquiryResponse debtInquiryResponse = new DebtInquiryResponse();

    private final DeleteAllOrderNrResponse deleteAllOrderNrResponse = new DeleteAllOrderNrResponse();

    private final DeleteAllQuoteResponse deleteAllQuoteResponse = new DeleteAllQuoteResponse();

    private final DeleteOrderNrResponse deleteOrderNrResponse = new DeleteOrderNrResponse();

    private final GatewayResponse gatewayResponse = new GatewayResponse();

    private final GwOrderAcknowledgement gwOrderAcknowledgement = new GwOrderAcknowledgement();

    private final HeartbeatNotification heartbeatNotification = new HeartbeatNotification();

    private final InquireSessionListResponse inquireSessionListResponse = new InquireSessionListResponse();

    private final LogonResponse logonResponse = new LogonResponse();

    private final LogoutResponse logoutResponse = new LogoutResponse();

    private final MassQuoteResponse massQuoteResponse = new MassQuoteResponse();

    private final ModifyOrderNrResponse modifyOrderNrResponse = new ModifyOrderNrResponse();

    private final NewOrderNrResponse newOrderNrResponse = new NewOrderNrResponse();

    private final RetransmitResponse retransmitResponse = new RetransmitResponse();

    private final RiskNotificationBroadcast riskNotificationBroadcast = new RiskNotificationBroadcast();

    private final ServiceAvailabilityBroadcast serviceAvailabilityBroadcast = new ServiceAvailabilityBroadcast();

    private final SessionPasswordChangeResponse sessionPasswordChangeResponse = new SessionPasswordChangeResponse();

    private final SubscribeResponse subscribeResponse = new SubscribeResponse();

    private final TmTradingSessionStatusBroadcast tmTradingSessionStatusBroadcast = new TmTradingSessionStatusBroadcast();

    private final ThrottleUpdateNotification throttleUpdateNotification = new ThrottleUpdateNotification();

    private final TradeBroadcast tradeBroadcast = new TradeBroadcast();

    private final TradeEnhancementBroadcast tradeEnhancementBroadcast = new TradeEnhancementBroadcast();

    private final UnsubscribeResponse unsubscribeResponse = new UnsubscribeResponse();

    private final UserLoginResponse userLoginResponse = new UserLoginResponse();

    private final UserLogoutResponse userLogoutResponse = new UserLogoutResponse();

    private final UserPasswordChangeResponse userPasswordChangeResponse = new UserPasswordChangeResponse();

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
     * @throws omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10391L) {
            debtInquiryResponse.wrap(buffer, offset, end);
            return debtInquiryResponse;
        }
        if (templateId == 10124L) {
            deleteAllOrderNrResponse.wrap(buffer, offset, end);
            return deleteAllOrderNrResponse;
        }
        if (templateId == 10409L) {
            deleteAllQuoteResponse.wrap(buffer, offset, end);
            return deleteAllQuoteResponse;
        }
        if (templateId == 10111L) {
            deleteOrderNrResponse.wrap(buffer, offset, end);
            return deleteOrderNrResponse;
        }
        if (templateId == 10022L) {
            gatewayResponse.wrap(buffer, offset, end);
            return gatewayResponse;
        }
        if (templateId == 10990L) {
            gwOrderAcknowledgement.wrap(buffer, offset, end);
            return gwOrderAcknowledgement;
        }
        if (templateId == 10023L) {
            heartbeatNotification.wrap(buffer, offset, end);
            return heartbeatNotification;
        }
        if (templateId == 10036L) {
            inquireSessionListResponse.wrap(buffer, offset, end);
            return inquireSessionListResponse;
        }
        if (templateId == 10001L) {
            logonResponse.wrap(buffer, offset, end);
            return logonResponse;
        }
        if (templateId == 10003L) {
            logoutResponse.wrap(buffer, offset, end);
            return logoutResponse;
        }
        if (templateId == 10406L) {
            massQuoteResponse.wrap(buffer, offset, end);
            return massQuoteResponse;
        }
        if (templateId == 10108L) {
            modifyOrderNrResponse.wrap(buffer, offset, end);
            return modifyOrderNrResponse;
        }
        if (templateId == 10102L) {
            newOrderNrResponse.wrap(buffer, offset, end);
            return newOrderNrResponse;
        }
        if (templateId == 10009L) {
            retransmitResponse.wrap(buffer, offset, end);
            return retransmitResponse;
        }
        if (templateId == 10033L) {
            riskNotificationBroadcast.wrap(buffer, offset, end);
            return riskNotificationBroadcast;
        }
        if (templateId == 10030L) {
            serviceAvailabilityBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityBroadcast;
        }
        if (templateId == 10995L) {
            sessionPasswordChangeResponse.wrap(buffer, offset, end);
            return sessionPasswordChangeResponse;
        }
        if (templateId == 10005L) {
            subscribeResponse.wrap(buffer, offset, end);
            return subscribeResponse;
        }
        if (templateId == 10501L) {
            tmTradingSessionStatusBroadcast.wrap(buffer, offset, end);
            return tmTradingSessionStatusBroadcast;
        }
        if (templateId == 10028L) {
            throttleUpdateNotification.wrap(buffer, offset, end);
            return throttleUpdateNotification;
        }
        if (templateId == 10500L) {
            tradeBroadcast.wrap(buffer, offset, end);
            return tradeBroadcast;
        }
        if (templateId == 10989L) {
            tradeEnhancementBroadcast.wrap(buffer, offset, end);
            return tradeEnhancementBroadcast;
        }
        if (templateId == 10007L) {
            unsubscribeResponse.wrap(buffer, offset, end);
            return unsubscribeResponse;
        }
        if (templateId == 10019L) {
            userLoginResponse.wrap(buffer, offset, end);
            return userLoginResponse;
        }
        if (templateId == 10024L) {
            userLogoutResponse.wrap(buffer, offset, end);
            return userLogoutResponse;
        }
        if (templateId == 10043L) {
            userPasswordChangeResponse.wrap(buffer, offset, end);
            return userPasswordChangeResponse;
        }
        return null;
    }
}
