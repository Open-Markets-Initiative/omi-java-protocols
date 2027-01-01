package omi.flyweights.eurex.t7.xti.fbe.v13_0.dispatch;

import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ApproveTesTradeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.CrossRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.DeleteAllOrderRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.DeleteAllQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.DeleteOrderSingleRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.DeleteTesTradeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.EnterTesTradeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.Heartbeat;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.InquireEnrichmentRuleIdListRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.InquirePreTradeRiskLimitsRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.InquireSessionListRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.InquireUserRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.IssuerSecurityStateChangeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.LogonRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.LogonRequestEncrypted;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.LogoutRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.MassQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ModifyOrderRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ModifyOrderShortRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ModifyOrderSingleRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ModifyOrderSingleShortRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.ModifyTesTradeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.NewOrderRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.NewOrderShortRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.NewOrderSingleRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.NewOrderSingleShortRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.OtcUploadRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.PingRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.PreTradeRiskLimitsDefinitionRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.QuoteActivationRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.RetransmitMeMessageRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.RetransmitRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.RfqRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.SingleQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.SpecialistRfqRejectRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.SpecialistRfqReplyRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.SpecialistSecurityStateChangeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.SubscribeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.UnsubscribeRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.UserLoginRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.UserLoginRequestEncrypted;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.UserLogoutRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightApproveDealRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightDeleteAllQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightEnterQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightHitQuoteRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightOpenNegotiationRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightQuoteSnapshotRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightQuotingStatusRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application.XetraEnLightUpdateNegotiationRequest;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final ApproveTesTradeRequest approveTesTradeRequest = new ApproveTesTradeRequest();

    private final CrossRequest crossRequest = new CrossRequest();

    private final DeleteAllOrderRequest deleteAllOrderRequest = new DeleteAllOrderRequest();

    private final DeleteAllQuoteRequest deleteAllQuoteRequest = new DeleteAllQuoteRequest();

    private final DeleteOrderSingleRequest deleteOrderSingleRequest = new DeleteOrderSingleRequest();

    private final DeleteTesTradeRequest deleteTesTradeRequest = new DeleteTesTradeRequest();

    private final EnterTesTradeRequest enterTesTradeRequest = new EnterTesTradeRequest();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InquireEnrichmentRuleIdListRequest inquireEnrichmentRuleIdListRequest = new InquireEnrichmentRuleIdListRequest();

    private final InquirePreTradeRiskLimitsRequest inquirePreTradeRiskLimitsRequest = new InquirePreTradeRiskLimitsRequest();

    private final InquireSessionListRequest inquireSessionListRequest = new InquireSessionListRequest();

    private final InquireUserRequest inquireUserRequest = new InquireUserRequest();

    private final IssuerSecurityStateChangeRequest issuerSecurityStateChangeRequest = new IssuerSecurityStateChangeRequest();

    private final LogonRequest logonRequest = new LogonRequest();

    private final LogonRequestEncrypted logonRequestEncrypted = new LogonRequestEncrypted();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final MassQuoteRequest massQuoteRequest = new MassQuoteRequest();

    private final ModifyOrderRequest modifyOrderRequest = new ModifyOrderRequest();

    private final ModifyOrderShortRequest modifyOrderShortRequest = new ModifyOrderShortRequest();

    private final ModifyOrderSingleRequest modifyOrderSingleRequest = new ModifyOrderSingleRequest();

    private final ModifyOrderSingleShortRequest modifyOrderSingleShortRequest = new ModifyOrderSingleShortRequest();

    private final ModifyTesTradeRequest modifyTesTradeRequest = new ModifyTesTradeRequest();

    private final NewOrderRequest newOrderRequest = new NewOrderRequest();

    private final NewOrderShortRequest newOrderShortRequest = new NewOrderShortRequest();

    private final NewOrderSingleRequest newOrderSingleRequest = new NewOrderSingleRequest();

    private final NewOrderSingleShortRequest newOrderSingleShortRequest = new NewOrderSingleShortRequest();

    private final OtcUploadRequest otcUploadRequest = new OtcUploadRequest();

    private final PingRequest pingRequest = new PingRequest();

    private final PreTradeRiskLimitsDefinitionRequest preTradeRiskLimitsDefinitionRequest = new PreTradeRiskLimitsDefinitionRequest();

    private final QuoteActivationRequest quoteActivationRequest = new QuoteActivationRequest();

    private final RfqRequest rfqRequest = new RfqRequest();

    private final RetransmitMeMessageRequest retransmitMeMessageRequest = new RetransmitMeMessageRequest();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final SingleQuoteRequest singleQuoteRequest = new SingleQuoteRequest();

    private final SpecialistRfqRejectRequest specialistRfqRejectRequest = new SpecialistRfqRejectRequest();

    private final SpecialistRfqReplyRequest specialistRfqReplyRequest = new SpecialistRfqReplyRequest();

    private final SpecialistSecurityStateChangeRequest specialistSecurityStateChangeRequest = new SpecialistSecurityStateChangeRequest();

    private final SubscribeRequest subscribeRequest = new SubscribeRequest();

    private final UnsubscribeRequest unsubscribeRequest = new UnsubscribeRequest();

    private final UserLoginRequest userLoginRequest = new UserLoginRequest();

    private final UserLoginRequestEncrypted userLoginRequestEncrypted = new UserLoginRequestEncrypted();

    private final UserLogoutRequest userLogoutRequest = new UserLogoutRequest();

    private final XetraEnLightApproveDealRequest xetraEnLightApproveDealRequest = new XetraEnLightApproveDealRequest();

    private final XetraEnLightDeleteAllQuoteRequest xetraEnLightDeleteAllQuoteRequest = new XetraEnLightDeleteAllQuoteRequest();

    private final XetraEnLightEnterQuoteRequest xetraEnLightEnterQuoteRequest = new XetraEnLightEnterQuoteRequest();

    private final XetraEnLightHitQuoteRequest xetraEnLightHitQuoteRequest = new XetraEnLightHitQuoteRequest();

    private final XetraEnLightOpenNegotiationRequest xetraEnLightOpenNegotiationRequest = new XetraEnLightOpenNegotiationRequest();

    private final XetraEnLightQuoteSnapshotRequest xetraEnLightQuoteSnapshotRequest = new XetraEnLightQuoteSnapshotRequest();

    private final XetraEnLightQuotingStatusRequest xetraEnLightQuotingStatusRequest = new XetraEnLightQuotingStatusRequest();

    private final XetraEnLightUpdateNegotiationRequest xetraEnLightUpdateNegotiationRequest = new XetraEnLightUpdateNegotiationRequest();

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
     * @throws omi.flyweights.eurex.t7.xti.fbe.v13_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10603L) {
            approveTesTradeRequest.wrap(buffer, offset, end);
            return approveTesTradeRequest;
        }
        if (templateId == 10118L) {
            crossRequest.wrap(buffer, offset, end);
            return crossRequest;
        }
        if (templateId == 10120L) {
            deleteAllOrderRequest.wrap(buffer, offset, end);
            return deleteAllOrderRequest;
        }
        if (templateId == 10408L) {
            deleteAllQuoteRequest.wrap(buffer, offset, end);
            return deleteAllQuoteRequest;
        }
        if (templateId == 10109L) {
            deleteOrderSingleRequest.wrap(buffer, offset, end);
            return deleteOrderSingleRequest;
        }
        if (templateId == 10602L) {
            deleteTesTradeRequest.wrap(buffer, offset, end);
            return deleteTesTradeRequest;
        }
        if (templateId == 10600L) {
            enterTesTradeRequest.wrap(buffer, offset, end);
            return enterTesTradeRequest;
        }
        if (templateId == 10011L) {
            heartbeat.wrap(buffer, offset, end);
            return heartbeat;
        }
        if (templateId == 10040L) {
            inquireEnrichmentRuleIdListRequest.wrap(buffer, offset, end);
            return inquireEnrichmentRuleIdListRequest;
        }
        if (templateId == 10311L) {
            inquirePreTradeRiskLimitsRequest.wrap(buffer, offset, end);
            return inquirePreTradeRiskLimitsRequest;
        }
        if (templateId == 10035L) {
            inquireSessionListRequest.wrap(buffer, offset, end);
            return inquireSessionListRequest;
        }
        if (templateId == 10038L) {
            inquireUserRequest.wrap(buffer, offset, end);
            return inquireUserRequest;
        }
        if (templateId == 10314L) {
            issuerSecurityStateChangeRequest.wrap(buffer, offset, end);
            return issuerSecurityStateChangeRequest;
        }
        if (templateId == 10000L) {
            logonRequest.wrap(buffer, offset, end);
            return logonRequest;
        }
        if (templateId == 19000L) {
            logonRequestEncrypted.wrap(buffer, offset, end);
            return logonRequestEncrypted;
        }
        if (templateId == 10002L) {
            logoutRequest.wrap(buffer, offset, end);
            return logoutRequest;
        }
        if (templateId == 10405L) {
            massQuoteRequest.wrap(buffer, offset, end);
            return massQuoteRequest;
        }
        if (templateId == 10140L) {
            modifyOrderRequest.wrap(buffer, offset, end);
            return modifyOrderRequest;
        }
        if (templateId == 10141L) {
            modifyOrderShortRequest.wrap(buffer, offset, end);
            return modifyOrderShortRequest;
        }
        if (templateId == 10106L) {
            modifyOrderSingleRequest.wrap(buffer, offset, end);
            return modifyOrderSingleRequest;
        }
        if (templateId == 10126L) {
            modifyOrderSingleShortRequest.wrap(buffer, offset, end);
            return modifyOrderSingleShortRequest;
        }
        if (templateId == 10601L) {
            modifyTesTradeRequest.wrap(buffer, offset, end);
            return modifyTesTradeRequest;
        }
        if (templateId == 10138L) {
            newOrderRequest.wrap(buffer, offset, end);
            return newOrderRequest;
        }
        if (templateId == 10139L) {
            newOrderShortRequest.wrap(buffer, offset, end);
            return newOrderShortRequest;
        }
        if (templateId == 10100L) {
            newOrderSingleRequest.wrap(buffer, offset, end);
            return newOrderSingleRequest;
        }
        if (templateId == 10125L) {
            newOrderSingleShortRequest.wrap(buffer, offset, end);
            return newOrderSingleShortRequest;
        }
        if (templateId == 10616L) {
            otcUploadRequest.wrap(buffer, offset, end);
            return otcUploadRequest;
        }
        if (templateId == 10320L) {
            pingRequest.wrap(buffer, offset, end);
            return pingRequest;
        }
        if (templateId == 10312L) {
            preTradeRiskLimitsDefinitionRequest.wrap(buffer, offset, end);
            return preTradeRiskLimitsDefinitionRequest;
        }
        if (templateId == 10403L) {
            quoteActivationRequest.wrap(buffer, offset, end);
            return quoteActivationRequest;
        }
        if (templateId == 10401L) {
            rfqRequest.wrap(buffer, offset, end);
            return rfqRequest;
        }
        if (templateId == 10026L) {
            retransmitMeMessageRequest.wrap(buffer, offset, end);
            return retransmitMeMessageRequest;
        }
        if (templateId == 10008L) {
            retransmitRequest.wrap(buffer, offset, end);
            return retransmitRequest;
        }
        if (templateId == 10418L) {
            singleQuoteRequest.wrap(buffer, offset, end);
            return singleQuoteRequest;
        }
        if (templateId == 10421L) {
            specialistRfqRejectRequest.wrap(buffer, offset, end);
            return specialistRfqRejectRequest;
        }
        if (templateId == 10422L) {
            specialistRfqReplyRequest.wrap(buffer, offset, end);
            return specialistRfqReplyRequest;
        }
        if (templateId == 10317L) {
            specialistSecurityStateChangeRequest.wrap(buffer, offset, end);
            return specialistSecurityStateChangeRequest;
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
        if (templateId == 19018L) {
            userLoginRequestEncrypted.wrap(buffer, offset, end);
            return userLoginRequestEncrypted;
        }
        if (templateId == 10029L) {
            userLogoutRequest.wrap(buffer, offset, end);
            return userLogoutRequest;
        }
        if (templateId == 10819L) {
            xetraEnLightApproveDealRequest.wrap(buffer, offset, end);
            return xetraEnLightApproveDealRequest;
        }
        if (templateId == 10821L) {
            xetraEnLightDeleteAllQuoteRequest.wrap(buffer, offset, end);
            return xetraEnLightDeleteAllQuoteRequest;
        }
        if (templateId == 10802L) {
            xetraEnLightEnterQuoteRequest.wrap(buffer, offset, end);
            return xetraEnLightEnterQuoteRequest;
        }
        if (templateId == 10804L) {
            xetraEnLightHitQuoteRequest.wrap(buffer, offset, end);
            return xetraEnLightHitQuoteRequest;
        }
        if (templateId == 10800L) {
            xetraEnLightOpenNegotiationRequest.wrap(buffer, offset, end);
            return xetraEnLightOpenNegotiationRequest;
        }
        if (templateId == 10820L) {
            xetraEnLightQuoteSnapshotRequest.wrap(buffer, offset, end);
            return xetraEnLightQuoteSnapshotRequest;
        }
        if (templateId == 10817L) {
            xetraEnLightQuotingStatusRequest.wrap(buffer, offset, end);
            return xetraEnLightQuotingStatusRequest;
        }
        if (templateId == 10801L) {
            xetraEnLightUpdateNegotiationRequest.wrap(buffer, offset, end);
            return xetraEnLightUpdateNegotiationRequest;
        }
        return null;
    }
}
