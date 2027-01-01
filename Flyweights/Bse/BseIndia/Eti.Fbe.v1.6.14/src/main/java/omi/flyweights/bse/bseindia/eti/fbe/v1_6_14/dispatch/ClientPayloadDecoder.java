package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.dispatch;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DebtInquiryRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteAllOrderRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteAllQuoteRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteOrderComplexRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.DeleteOrderSingleRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.GatewayRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.Heartbeat;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.InquireSessionListRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.LogonRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.LogoutRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.MassQuoteRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ModifyOrderComplexRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ModifyOrderSingleRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.ModifyOrderSingleShortRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.MultiLegOrderRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.NewOrderComplexRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.NewOrderSingleRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.NewOrderSingleShortRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.RetransmitMeMessageRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.RetransmitRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.SessionPasswordChangeRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.SessionRegistrationRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.SubscribeRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UnsubscribeRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserLoginRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserLogoutRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application.UserPasswordChangeRequest;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final DebtInquiryRequest debtInquiryRequest = new DebtInquiryRequest();

    private final DeleteAllOrderRequest deleteAllOrderRequest = new DeleteAllOrderRequest();

    private final DeleteAllQuoteRequest deleteAllQuoteRequest = new DeleteAllQuoteRequest();

    private final DeleteOrderComplexRequest deleteOrderComplexRequest = new DeleteOrderComplexRequest();

    private final DeleteOrderSingleRequest deleteOrderSingleRequest = new DeleteOrderSingleRequest();

    private final GatewayRequest gatewayRequest = new GatewayRequest();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InquireSessionListRequest inquireSessionListRequest = new InquireSessionListRequest();

    private final LogonRequest logonRequest = new LogonRequest();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final MassQuoteRequest massQuoteRequest = new MassQuoteRequest();

    private final ModifyOrderComplexRequest modifyOrderComplexRequest = new ModifyOrderComplexRequest();

    private final ModifyOrderSingleRequest modifyOrderSingleRequest = new ModifyOrderSingleRequest();

    private final ModifyOrderSingleShortRequest modifyOrderSingleShortRequest = new ModifyOrderSingleShortRequest();

    private final MultiLegOrderRequest multiLegOrderRequest = new MultiLegOrderRequest();

    private final NewOrderComplexRequest newOrderComplexRequest = new NewOrderComplexRequest();

    private final NewOrderSingleRequest newOrderSingleRequest = new NewOrderSingleRequest();

    private final NewOrderSingleShortRequest newOrderSingleShortRequest = new NewOrderSingleShortRequest();

    private final RetransmitMeMessageRequest retransmitMeMessageRequest = new RetransmitMeMessageRequest();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final SessionPasswordChangeRequest sessionPasswordChangeRequest = new SessionPasswordChangeRequest();

    private final SessionRegistrationRequest sessionRegistrationRequest = new SessionRegistrationRequest();

    private final SubscribeRequest subscribeRequest = new SubscribeRequest();

    private final UnsubscribeRequest unsubscribeRequest = new UnsubscribeRequest();

    private final UserLoginRequest userLoginRequest = new UserLoginRequest();

    private final UserLogoutRequest userLogoutRequest = new UserLogoutRequest();

    private final UserPasswordChangeRequest userPasswordChangeRequest = new UserPasswordChangeRequest();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientPayloadDecoder() {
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
        if (templateId == 10390L) {
            debtInquiryRequest.wrap(buffer, offset, end);
            return debtInquiryRequest;
        }
        if (templateId == 10120L) {
            deleteAllOrderRequest.wrap(buffer, offset, end);
            return deleteAllOrderRequest;
        }
        if (templateId == 10408L) {
            deleteAllQuoteRequest.wrap(buffer, offset, end);
            return deleteAllQuoteRequest;
        }
        if (templateId == 10123L) {
            deleteOrderComplexRequest.wrap(buffer, offset, end);
            return deleteOrderComplexRequest;
        }
        if (templateId == 10109L) {
            deleteOrderSingleRequest.wrap(buffer, offset, end);
            return deleteOrderSingleRequest;
        }
        if (templateId == 10020L) {
            gatewayRequest.wrap(buffer, offset, end);
            return gatewayRequest;
        }
        if (templateId == 10011L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (templateId == 10035L) {
            inquireSessionListRequest.wrap(buffer, offset, end);
            return inquireSessionListRequest;
        }
        if (templateId == 10000L) {
            logonRequest.wrap(buffer, offset, end);
            return logonRequest;
        }
        if (templateId == 10002L) {
            logoutRequest.wrap(buffer, offset, end);
            return logoutRequest;
        }
        if (templateId == 10405L) {
            massQuoteRequest.wrap(buffer, offset, end);
            return massQuoteRequest;
        }
        if (templateId == 10114L) {
            modifyOrderComplexRequest.wrap(buffer, offset, end);
            return modifyOrderComplexRequest;
        }
        if (templateId == 10106L) {
            modifyOrderSingleRequest.wrap(buffer, offset, end);
            return modifyOrderSingleRequest;
        }
        if (templateId == 10126L) {
            modifyOrderSingleShortRequest.wrap(buffer, offset, end);
            return modifyOrderSingleShortRequest;
        }
        if (templateId == 10991L) {
            multiLegOrderRequest.wrap(buffer, offset, end);
            return multiLegOrderRequest;
        }
        if (templateId == 10113L) {
            newOrderComplexRequest.wrap(buffer, offset, end);
            return newOrderComplexRequest;
        }
        if (templateId == 10100L) {
            newOrderSingleRequest.wrap(buffer, offset, end);
            return newOrderSingleRequest;
        }
        if (templateId == 10125L) {
            newOrderSingleShortRequest.wrap(buffer, offset, end);
            return newOrderSingleShortRequest;
        }
        if (templateId == 10026L) {
            retransmitMeMessageRequest.wrap(buffer, offset, end);
            return retransmitMeMessageRequest;
        }
        if (templateId == 10008L) {
            retransmitRequest.wrap(buffer, offset, end);
            return retransmitRequest;
        }
        if (templateId == 10997L) {
            sessionPasswordChangeRequest.wrap(buffer, offset, end);
            return sessionPasswordChangeRequest;
        }
        if (templateId == 10053L) {
            sessionRegistrationRequest.wrap(buffer, offset, end);
            return sessionRegistrationRequest;
        }
        if (templateId == 10025L) {
            subscribeRequest.wrap(buffer, offset, end);
            return subscribeRequest;
        }
        if (templateId == 10006L) {
            unsubscribeRequest.wrap(buffer, offset, end);
            return unsubscribeRequest;
        }
        if (templateId == 10018L) {
            userLoginRequest.wrap(buffer, offset, end);
            return userLoginRequest;
        }
        if (templateId == 10029L) {
            userLogoutRequest.wrap(buffer, offset, end);
            return userLogoutRequest;
        }
        if (templateId == 10996L) {
            userPasswordChangeRequest.wrap(buffer, offset, end);
            return userPasswordChangeRequest;
        }
        return null;
    }
}
