package omi.flyweights.eurex.t7.eti.fbe.v12_0.dispatch;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.AddComplexInstrumentRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.AddFlexibleInstrumentRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.AddScaledSimpleInstrumentRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.AmendBasketTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ApproveBasketTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ApproveReverseTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ApproveTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.CrossRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteAllOrderRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteAllQuoteRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteBasketTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteClipRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteOrderComplexRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteOrderRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteOrderSingleRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.DeleteTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.EnterBasketTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.EnterClipRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.EnterTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.Heartbeat;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquireEnrichmentRuleIdListRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquireMarginBasedRiskLimitRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquireMmParameterRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquirePreTradeRiskLimitsRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquireSessionListRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.InquireUserRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.LogonRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.LogonRequestEncrypted;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.LogoutRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.MassOrder;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.MassQuoteRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.MmParameterDefinitionRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyBasketTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderComplexRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderComplexShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderSingleRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyOrderSingleShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ModifyTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderComplexRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderComplexShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderSingleRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.NewOrderSingleShortRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.PingRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.PreTradeRiskLimitsDefinitionRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.QuoteActivationRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.RetransmitMeMessageRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.RetransmitRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.ReverseTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.RfqRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsEnterQuoteRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsHitQuoteRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsInquireSmartRespondentRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsOpenNegotiationRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsQuoteSnapshotRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsQuotingStatusRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsUpdateDealStatusRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SrqsUpdateNegotiationRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.SubscribeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.TesCompressionRunStatusRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UnsubscribeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UpdateRemainingRiskAllowanceBaseRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UploadTesTradeRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UserLoginRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UserLoginRequestEncrypted;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application.UserLogoutRequest;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final AddComplexInstrumentRequest addComplexInstrumentRequest = new AddComplexInstrumentRequest();

    private final AddFlexibleInstrumentRequest addFlexibleInstrumentRequest = new AddFlexibleInstrumentRequest();

    private final AddScaledSimpleInstrumentRequest addScaledSimpleInstrumentRequest = new AddScaledSimpleInstrumentRequest();

    private final AmendBasketTradeRequest amendBasketTradeRequest = new AmendBasketTradeRequest();

    private final ApproveBasketTradeRequest approveBasketTradeRequest = new ApproveBasketTradeRequest();

    private final ApproveReverseTesTradeRequest approveReverseTesTradeRequest = new ApproveReverseTesTradeRequest();

    private final ApproveTesTradeRequest approveTesTradeRequest = new ApproveTesTradeRequest();

    private final CrossRequest crossRequest = new CrossRequest();

    private final DeleteAllOrderRequest deleteAllOrderRequest = new DeleteAllOrderRequest();

    private final DeleteAllQuoteRequest deleteAllQuoteRequest = new DeleteAllQuoteRequest();

    private final DeleteBasketTradeRequest deleteBasketTradeRequest = new DeleteBasketTradeRequest();

    private final DeleteClipRequest deleteClipRequest = new DeleteClipRequest();

    private final DeleteOrderComplexRequest deleteOrderComplexRequest = new DeleteOrderComplexRequest();

    private final DeleteOrderRequest deleteOrderRequest = new DeleteOrderRequest();

    private final DeleteOrderSingleRequest deleteOrderSingleRequest = new DeleteOrderSingleRequest();

    private final DeleteTesTradeRequest deleteTesTradeRequest = new DeleteTesTradeRequest();

    private final EnterBasketTradeRequest enterBasketTradeRequest = new EnterBasketTradeRequest();

    private final EnterClipRequest enterClipRequest = new EnterClipRequest();

    private final EnterTesTradeRequest enterTesTradeRequest = new EnterTesTradeRequest();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InquireEnrichmentRuleIdListRequest inquireEnrichmentRuleIdListRequest = new InquireEnrichmentRuleIdListRequest();

    private final InquireMmParameterRequest inquireMmParameterRequest = new InquireMmParameterRequest();

    private final InquireMarginBasedRiskLimitRequest inquireMarginBasedRiskLimitRequest = new InquireMarginBasedRiskLimitRequest();

    private final InquirePreTradeRiskLimitsRequest inquirePreTradeRiskLimitsRequest = new InquirePreTradeRiskLimitsRequest();

    private final InquireSessionListRequest inquireSessionListRequest = new InquireSessionListRequest();

    private final InquireUserRequest inquireUserRequest = new InquireUserRequest();

    private final LogonRequest logonRequest = new LogonRequest();

    private final LogonRequestEncrypted logonRequestEncrypted = new LogonRequestEncrypted();

    private final LogoutRequest logoutRequest = new LogoutRequest();

    private final MmParameterDefinitionRequest mmParameterDefinitionRequest = new MmParameterDefinitionRequest();

    private final MassOrder massOrder = new MassOrder();

    private final MassQuoteRequest massQuoteRequest = new MassQuoteRequest();

    private final ModifyBasketTradeRequest modifyBasketTradeRequest = new ModifyBasketTradeRequest();

    private final ModifyOrderComplexRequest modifyOrderComplexRequest = new ModifyOrderComplexRequest();

    private final ModifyOrderComplexShortRequest modifyOrderComplexShortRequest = new ModifyOrderComplexShortRequest();

    private final ModifyOrderRequest modifyOrderRequest = new ModifyOrderRequest();

    private final ModifyOrderShortRequest modifyOrderShortRequest = new ModifyOrderShortRequest();

    private final ModifyOrderSingleRequest modifyOrderSingleRequest = new ModifyOrderSingleRequest();

    private final ModifyOrderSingleShortRequest modifyOrderSingleShortRequest = new ModifyOrderSingleShortRequest();

    private final ModifyTesTradeRequest modifyTesTradeRequest = new ModifyTesTradeRequest();

    private final NewOrderComplexRequest newOrderComplexRequest = new NewOrderComplexRequest();

    private final NewOrderComplexShortRequest newOrderComplexShortRequest = new NewOrderComplexShortRequest();

    private final NewOrderRequest newOrderRequest = new NewOrderRequest();

    private final NewOrderShortRequest newOrderShortRequest = new NewOrderShortRequest();

    private final NewOrderSingleRequest newOrderSingleRequest = new NewOrderSingleRequest();

    private final NewOrderSingleShortRequest newOrderSingleShortRequest = new NewOrderSingleShortRequest();

    private final PingRequest pingRequest = new PingRequest();

    private final PreTradeRiskLimitsDefinitionRequest preTradeRiskLimitsDefinitionRequest = new PreTradeRiskLimitsDefinitionRequest();

    private final QuoteActivationRequest quoteActivationRequest = new QuoteActivationRequest();

    private final RfqRequest rfqRequest = new RfqRequest();

    private final RetransmitMeMessageRequest retransmitMeMessageRequest = new RetransmitMeMessageRequest();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final ReverseTesTradeRequest reverseTesTradeRequest = new ReverseTesTradeRequest();

    private final SrqsEnterQuoteRequest srqsEnterQuoteRequest = new SrqsEnterQuoteRequest();

    private final SrqsHitQuoteRequest srqsHitQuoteRequest = new SrqsHitQuoteRequest();

    private final SrqsInquireSmartRespondentRequest srqsInquireSmartRespondentRequest = new SrqsInquireSmartRespondentRequest();

    private final SrqsOpenNegotiationRequest srqsOpenNegotiationRequest = new SrqsOpenNegotiationRequest();

    private final SrqsQuoteSnapshotRequest srqsQuoteSnapshotRequest = new SrqsQuoteSnapshotRequest();

    private final SrqsQuotingStatusRequest srqsQuotingStatusRequest = new SrqsQuotingStatusRequest();

    private final SrqsUpdateDealStatusRequest srqsUpdateDealStatusRequest = new SrqsUpdateDealStatusRequest();

    private final SrqsUpdateNegotiationRequest srqsUpdateNegotiationRequest = new SrqsUpdateNegotiationRequest();

    private final SubscribeRequest subscribeRequest = new SubscribeRequest();

    private final TesCompressionRunStatusRequest tesCompressionRunStatusRequest = new TesCompressionRunStatusRequest();

    private final UnsubscribeRequest unsubscribeRequest = new UnsubscribeRequest();

    private final UpdateRemainingRiskAllowanceBaseRequest updateRemainingRiskAllowanceBaseRequest = new UpdateRemainingRiskAllowanceBaseRequest();

    private final UploadTesTradeRequest uploadTesTradeRequest = new UploadTesTradeRequest();

    private final UserLoginRequest userLoginRequest = new UserLoginRequest();

    private final UserLoginRequestEncrypted userLoginRequestEncrypted = new UserLoginRequestEncrypted();

    private final UserLogoutRequest userLogoutRequest = new UserLogoutRequest();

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
     * @throws omi.flyweights.eurex.t7.eti.fbe.v12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10301L) {
            addComplexInstrumentRequest.wrap(buffer, offset, end);
            return addComplexInstrumentRequest;
        }
        if (templateId == 10309L) {
            addFlexibleInstrumentRequest.wrap(buffer, offset, end);
            return addFlexibleInstrumentRequest;
        }
        if (templateId == 10327L) {
            addScaledSimpleInstrumentRequest.wrap(buffer, offset, end);
            return addScaledSimpleInstrumentRequest;
        }
        if (templateId == 10629L) {
            amendBasketTradeRequest.wrap(buffer, offset, end);
            return amendBasketTradeRequest;
        }
        if (templateId == 10623L) {
            approveBasketTradeRequest.wrap(buffer, offset, end);
            return approveBasketTradeRequest;
        }
        if (templateId == 10631L) {
            approveReverseTesTradeRequest.wrap(buffer, offset, end);
            return approveReverseTesTradeRequest;
        }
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
        if (templateId == 10622L) {
            deleteBasketTradeRequest.wrap(buffer, offset, end);
            return deleteBasketTradeRequest;
        }
        if (templateId == 10132L) {
            deleteClipRequest.wrap(buffer, offset, end);
            return deleteClipRequest;
        }
        if (templateId == 10123L) {
            deleteOrderComplexRequest.wrap(buffer, offset, end);
            return deleteOrderComplexRequest;
        }
        if (templateId == 10142L) {
            deleteOrderRequest.wrap(buffer, offset, end);
            return deleteOrderRequest;
        }
        if (templateId == 10109L) {
            deleteOrderSingleRequest.wrap(buffer, offset, end);
            return deleteOrderSingleRequest;
        }
        if (templateId == 10602L) {
            deleteTesTradeRequest.wrap(buffer, offset, end);
            return deleteTesTradeRequest;
        }
        if (templateId == 10620L) {
            enterBasketTradeRequest.wrap(buffer, offset, end);
            return enterBasketTradeRequest;
        }
        if (templateId == 10131L) {
            enterClipRequest.wrap(buffer, offset, end);
            return enterClipRequest;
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
        if (templateId == 10305L) {
            inquireMmParameterRequest.wrap(buffer, offset, end);
            return inquireMmParameterRequest;
        }
        if (templateId == 10323L) {
            inquireMarginBasedRiskLimitRequest.wrap(buffer, offset, end);
            return inquireMarginBasedRiskLimitRequest;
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
        if (templateId == 10303L) {
            mmParameterDefinitionRequest.wrap(buffer, offset, end);
            return mmParameterDefinitionRequest;
        }
        if (templateId == 10115L) {
            massOrder.wrap(buffer, offset, end);
            return massOrder;
        }
        if (templateId == 10405L) {
            massQuoteRequest.wrap(buffer, offset, end);
            return massQuoteRequest;
        }
        if (templateId == 10621L) {
            modifyBasketTradeRequest.wrap(buffer, offset, end);
            return modifyBasketTradeRequest;
        }
        if (templateId == 10114L) {
            modifyOrderComplexRequest.wrap(buffer, offset, end);
            return modifyOrderComplexRequest;
        }
        if (templateId == 10130L) {
            modifyOrderComplexShortRequest.wrap(buffer, offset, end);
            return modifyOrderComplexShortRequest;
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
        if (templateId == 10113L) {
            newOrderComplexRequest.wrap(buffer, offset, end);
            return newOrderComplexRequest;
        }
        if (templateId == 10129L) {
            newOrderComplexShortRequest.wrap(buffer, offset, end);
            return newOrderComplexShortRequest;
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
        if (templateId == 10630L) {
            reverseTesTradeRequest.wrap(buffer, offset, end);
            return reverseTesTradeRequest;
        }
        if (templateId == 10702L) {
            srqsEnterQuoteRequest.wrap(buffer, offset, end);
            return srqsEnterQuoteRequest;
        }
        if (templateId == 10704L) {
            srqsHitQuoteRequest.wrap(buffer, offset, end);
            return srqsHitQuoteRequest;
        }
        if (templateId == 10718L) {
            srqsInquireSmartRespondentRequest.wrap(buffer, offset, end);
            return srqsInquireSmartRespondentRequest;
        }
        if (templateId == 10700L) {
            srqsOpenNegotiationRequest.wrap(buffer, offset, end);
            return srqsOpenNegotiationRequest;
        }
        if (templateId == 10720L) {
            srqsQuoteSnapshotRequest.wrap(buffer, offset, end);
            return srqsQuoteSnapshotRequest;
        }
        if (templateId == 10717L) {
            srqsQuotingStatusRequest.wrap(buffer, offset, end);
            return srqsQuotingStatusRequest;
        }
        if (templateId == 10706L) {
            srqsUpdateDealStatusRequest.wrap(buffer, offset, end);
            return srqsUpdateDealStatusRequest;
        }
        if (templateId == 10701L) {
            srqsUpdateNegotiationRequest.wrap(buffer, offset, end);
            return srqsUpdateNegotiationRequest;
        }
        if (templateId == 10025L) {
            subscribeRequest.wrap(buffer, offset, end);
            return subscribeRequest;
        }
        if (templateId == 10616L) {
            tesCompressionRunStatusRequest.wrap(buffer, offset, end);
            return tesCompressionRunStatusRequest;
        }
        if (templateId == 10006L) {
            unsubscribeRequest.wrap(buffer, offset, end);
            return unsubscribeRequest;
        }
        if (templateId == 10325L) {
            updateRemainingRiskAllowanceBaseRequest.wrap(buffer, offset, end);
            return updateRemainingRiskAllowanceBaseRequest;
        }
        if (templateId == 10612L) {
            uploadTesTradeRequest.wrap(buffer, offset, end);
            return uploadTesTradeRequest;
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
        return null;
    }
}
