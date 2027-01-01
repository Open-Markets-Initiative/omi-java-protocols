package omi.flyweights.eurex.t7.eti.fbe.v15_0.dispatch;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddComplexInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddFlexibleInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddScaledSimpleInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketApproveBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketDeleteBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketExecutionBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketRollBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BroadcastErrorNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ClipDeletionNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ClipExecutionNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ClipResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.CrossRequestResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllOrderBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllOrderQuoteEventBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllOrderResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllQuoteBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteOrderBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteOrderResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ForcedLogoutNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ForcedUserLogoutNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.HeartbeatNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireEnrichmentRuleIdListResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireMarginBasedRiskLimitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireMmParameterResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireSessionListResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireUserResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.LegalNotificationBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.LogonResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.LogoutResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MassOrderAck;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MassQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MmParameterDefinitionResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ModifyOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ModifyOrderResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.NewOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.NewOrderResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.NewsBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.OrderExecNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.OrderExecReportBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.OrderExecResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PartyActionReport;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PartyEntitlementsUpdateReport;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PingResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PreTradeRiskLimitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.QuoteActivationNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.QuoteActivationResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.QuoteExecutionReport;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.Reject;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RetransmitMeMessageResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RetransmitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RfqResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RiskNotificationBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ServiceAvailabilityBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ServiceAvailabilityMarketBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsCreateDealNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsDealNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsDealResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsInquireSmartRespondentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationRequesterNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationStatusNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsOpenNegotiationNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsOpenNegotiationRequesterNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteSnapshotNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.StatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SubscribeResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesApproveBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesDeleteBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesExecutionBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesInquireBoundaryPricesResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesReversalBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesTradeBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesUploadBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ThrottleUpdateNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TmTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TradeBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TradingActionResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.UnsubscribeResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.UpdateReferencePricesResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.UpdateRemainingRiskAllowanceBaseResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.UserLoginResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.UserLogoutResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final AddComplexInstrumentResponse addComplexInstrumentResponse = new AddComplexInstrumentResponse();

    private final AddFlexibleInstrumentResponse addFlexibleInstrumentResponse = new AddFlexibleInstrumentResponse();

    private final AddScaledSimpleInstrumentResponse addScaledSimpleInstrumentResponse = new AddScaledSimpleInstrumentResponse();

    private final BasketApproveBroadcast basketApproveBroadcast = new BasketApproveBroadcast();

    private final BasketBroadcast basketBroadcast = new BasketBroadcast();

    private final BasketDeleteBroadcast basketDeleteBroadcast = new BasketDeleteBroadcast();

    private final BasketExecutionBroadcast basketExecutionBroadcast = new BasketExecutionBroadcast();

    private final BasketResponse basketResponse = new BasketResponse();

    private final BasketRollBroadcast basketRollBroadcast = new BasketRollBroadcast();

    private final BroadcastErrorNotification broadcastErrorNotification = new BroadcastErrorNotification();

    private final ClipDeletionNotification clipDeletionNotification = new ClipDeletionNotification();

    private final ClipExecutionNotification clipExecutionNotification = new ClipExecutionNotification();

    private final ClipResponse clipResponse = new ClipResponse();

    private final CrossRequestResponse crossRequestResponse = new CrossRequestResponse();

    private final DeleteAllOrderBroadcast deleteAllOrderBroadcast = new DeleteAllOrderBroadcast();

    private final DeleteAllOrderNrResponse deleteAllOrderNrResponse = new DeleteAllOrderNrResponse();

    private final DeleteAllOrderQuoteEventBroadcast deleteAllOrderQuoteEventBroadcast = new DeleteAllOrderQuoteEventBroadcast();

    private final DeleteAllOrderResponse deleteAllOrderResponse = new DeleteAllOrderResponse();

    private final DeleteAllQuoteBroadcast deleteAllQuoteBroadcast = new DeleteAllQuoteBroadcast();

    private final DeleteAllQuoteResponse deleteAllQuoteResponse = new DeleteAllQuoteResponse();

    private final DeleteOrderBroadcast deleteOrderBroadcast = new DeleteOrderBroadcast();

    private final DeleteOrderNrResponse deleteOrderNrResponse = new DeleteOrderNrResponse();

    private final DeleteOrderResponse deleteOrderResponse = new DeleteOrderResponse();

    private final ForcedLogoutNotification forcedLogoutNotification = new ForcedLogoutNotification();

    private final ForcedUserLogoutNotification forcedUserLogoutNotification = new ForcedUserLogoutNotification();

    private final HeartbeatNotification heartbeatNotification = new HeartbeatNotification();

    private final InquireEnrichmentRuleIdListResponse inquireEnrichmentRuleIdListResponse = new InquireEnrichmentRuleIdListResponse();

    private final InquireMmParameterResponse inquireMmParameterResponse = new InquireMmParameterResponse();

    private final InquireMarginBasedRiskLimitResponse inquireMarginBasedRiskLimitResponse = new InquireMarginBasedRiskLimitResponse();

    private final InquireSessionListResponse inquireSessionListResponse = new InquireSessionListResponse();

    private final InquireUserResponse inquireUserResponse = new InquireUserResponse();

    private final LegalNotificationBroadcast legalNotificationBroadcast = new LegalNotificationBroadcast();

    private final LogonResponse logonResponse = new LogonResponse();

    private final LogoutResponse logoutResponse = new LogoutResponse();

    private final MmParameterDefinitionResponse mmParameterDefinitionResponse = new MmParameterDefinitionResponse();

    private final MassOrderAck massOrderAck = new MassOrderAck();

    private final MassQuoteResponse massQuoteResponse = new MassQuoteResponse();

    private final ModifyOrderNrResponse modifyOrderNrResponse = new ModifyOrderNrResponse();

    private final ModifyOrderResponse modifyOrderResponse = new ModifyOrderResponse();

    private final NewOrderNrResponse newOrderNrResponse = new NewOrderNrResponse();

    private final NewOrderResponse newOrderResponse = new NewOrderResponse();

    private final NewsBroadcast newsBroadcast = new NewsBroadcast();

    private final OrderExecNotification orderExecNotification = new OrderExecNotification();

    private final OrderExecReportBroadcast orderExecReportBroadcast = new OrderExecReportBroadcast();

    private final OrderExecResponse orderExecResponse = new OrderExecResponse();

    private final PartyActionReport partyActionReport = new PartyActionReport();

    private final PartyEntitlementsUpdateReport partyEntitlementsUpdateReport = new PartyEntitlementsUpdateReport();

    private final PingResponse pingResponse = new PingResponse();

    private final PreTradeRiskLimitResponse preTradeRiskLimitResponse = new PreTradeRiskLimitResponse();

    private final QuoteActivationNotification quoteActivationNotification = new QuoteActivationNotification();

    private final QuoteActivationResponse quoteActivationResponse = new QuoteActivationResponse();

    private final QuoteExecutionReport quoteExecutionReport = new QuoteExecutionReport();

    private final RfqResponse rfqResponse = new RfqResponse();

    private final Reject reject = new Reject();

    private final RetransmitMeMessageResponse retransmitMeMessageResponse = new RetransmitMeMessageResponse();

    private final RetransmitResponse retransmitResponse = new RetransmitResponse();

    private final RiskNotificationBroadcast riskNotificationBroadcast = new RiskNotificationBroadcast();

    private final SrqsCreateDealNotification srqsCreateDealNotification = new SrqsCreateDealNotification();

    private final SrqsDealNotification srqsDealNotification = new SrqsDealNotification();

    private final SrqsDealResponse srqsDealResponse = new SrqsDealResponse();

    private final SrqsInquireSmartRespondentResponse srqsInquireSmartRespondentResponse = new SrqsInquireSmartRespondentResponse();

    private final SrqsNegotiationNotification srqsNegotiationNotification = new SrqsNegotiationNotification();

    private final SrqsNegotiationRequesterNotification srqsNegotiationRequesterNotification = new SrqsNegotiationRequesterNotification();

    private final SrqsNegotiationStatusNotification srqsNegotiationStatusNotification = new SrqsNegotiationStatusNotification();

    private final SrqsOpenNegotiationNotification srqsOpenNegotiationNotification = new SrqsOpenNegotiationNotification();

    private final SrqsOpenNegotiationRequesterNotification srqsOpenNegotiationRequesterNotification = new SrqsOpenNegotiationRequesterNotification();

    private final SrqsQuoteNotification srqsQuoteNotification = new SrqsQuoteNotification();

    private final SrqsQuoteResponse srqsQuoteResponse = new SrqsQuoteResponse();

    private final SrqsQuoteSnapshotNotification srqsQuoteSnapshotNotification = new SrqsQuoteSnapshotNotification();

    private final SrqsResponse srqsResponse = new SrqsResponse();

    private final SrqsStatusBroadcast srqsStatusBroadcast = new SrqsStatusBroadcast();

    private final ServiceAvailabilityBroadcast serviceAvailabilityBroadcast = new ServiceAvailabilityBroadcast();

    private final ServiceAvailabilityMarketBroadcast serviceAvailabilityMarketBroadcast = new ServiceAvailabilityMarketBroadcast();

    private final StatusBroadcast statusBroadcast = new StatusBroadcast();

    private final SubscribeResponse subscribeResponse = new SubscribeResponse();

    private final TesApproveBroadcast tesApproveBroadcast = new TesApproveBroadcast();

    private final TesBroadcast tesBroadcast = new TesBroadcast();

    private final TesDeleteBroadcast tesDeleteBroadcast = new TesDeleteBroadcast();

    private final TesExecutionBroadcast tesExecutionBroadcast = new TesExecutionBroadcast();

    private final TesInquireBoundaryPricesResponse tesInquireBoundaryPricesResponse = new TesInquireBoundaryPricesResponse();

    private final TesResponse tesResponse = new TesResponse();

    private final TesReversalBroadcast tesReversalBroadcast = new TesReversalBroadcast();

    private final TesTradeBroadcast tesTradeBroadcast = new TesTradeBroadcast();

    private final TesTradingSessionStatusBroadcast tesTradingSessionStatusBroadcast = new TesTradingSessionStatusBroadcast();

    private final TesUploadBroadcast tesUploadBroadcast = new TesUploadBroadcast();

    private final TmTradingSessionStatusBroadcast tmTradingSessionStatusBroadcast = new TmTradingSessionStatusBroadcast();

    private final ThrottleUpdateNotification throttleUpdateNotification = new ThrottleUpdateNotification();

    private final TradeBroadcast tradeBroadcast = new TradeBroadcast();

    private final TradingActionResponse tradingActionResponse = new TradingActionResponse();

    private final TradingSessionStatusBroadcast tradingSessionStatusBroadcast = new TradingSessionStatusBroadcast();

    private final UnsubscribeResponse unsubscribeResponse = new UnsubscribeResponse();

    private final UpdateReferencePricesResponse updateReferencePricesResponse = new UpdateReferencePricesResponse();

    private final UpdateRemainingRiskAllowanceBaseResponse updateRemainingRiskAllowanceBaseResponse = new UpdateRemainingRiskAllowanceBaseResponse();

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
     * @throws omi.flyweights.eurex.t7.eti.fbe.v15_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10302L) {
            addComplexInstrumentResponse.wrap(buffer, offset, end);
            return addComplexInstrumentResponse;
        }
        if (templateId == 10310L) {
            addFlexibleInstrumentResponse.wrap(buffer, offset, end);
            return addFlexibleInstrumentResponse;
        }
        if (templateId == 10328L) {
            addScaledSimpleInstrumentResponse.wrap(buffer, offset, end);
            return addScaledSimpleInstrumentResponse;
        }
        if (templateId == 10627L) {
            basketApproveBroadcast.wrap(buffer, offset, end);
            return basketApproveBroadcast;
        }
        if (templateId == 10625L) {
            basketBroadcast.wrap(buffer, offset, end);
            return basketBroadcast;
        }
        if (templateId == 10626L) {
            basketDeleteBroadcast.wrap(buffer, offset, end);
            return basketDeleteBroadcast;
        }
        if (templateId == 10628L) {
            basketExecutionBroadcast.wrap(buffer, offset, end);
            return basketExecutionBroadcast;
        }
        if (templateId == 10624L) {
            basketResponse.wrap(buffer, offset, end);
            return basketResponse;
        }
        if (templateId == 10634L) {
            basketRollBroadcast.wrap(buffer, offset, end);
            return basketRollBroadcast;
        }
        if (templateId == 10032L) {
            broadcastErrorNotification.wrap(buffer, offset, end);
            return broadcastErrorNotification;
        }
        if (templateId == 10134L) {
            clipDeletionNotification.wrap(buffer, offset, end);
            return clipDeletionNotification;
        }
        if (templateId == 10135L) {
            clipExecutionNotification.wrap(buffer, offset, end);
            return clipExecutionNotification;
        }
        if (templateId == 10133L) {
            clipResponse.wrap(buffer, offset, end);
            return clipResponse;
        }
        if (templateId == 10119L) {
            crossRequestResponse.wrap(buffer, offset, end);
            return crossRequestResponse;
        }
        if (templateId == 10122L) {
            deleteAllOrderBroadcast.wrap(buffer, offset, end);
            return deleteAllOrderBroadcast;
        }
        if (templateId == 10124L) {
            deleteAllOrderNrResponse.wrap(buffer, offset, end);
            return deleteAllOrderNrResponse;
        }
        if (templateId == 10308L) {
            deleteAllOrderQuoteEventBroadcast.wrap(buffer, offset, end);
            return deleteAllOrderQuoteEventBroadcast;
        }
        if (templateId == 10121L) {
            deleteAllOrderResponse.wrap(buffer, offset, end);
            return deleteAllOrderResponse;
        }
        if (templateId == 10410L) {
            deleteAllQuoteBroadcast.wrap(buffer, offset, end);
            return deleteAllQuoteBroadcast;
        }
        if (templateId == 10409L) {
            deleteAllQuoteResponse.wrap(buffer, offset, end);
            return deleteAllQuoteResponse;
        }
        if (templateId == 10112L) {
            deleteOrderBroadcast.wrap(buffer, offset, end);
            return deleteOrderBroadcast;
        }
        if (templateId == 10111L) {
            deleteOrderNrResponse.wrap(buffer, offset, end);
            return deleteOrderNrResponse;
        }
        if (templateId == 10110L) {
            deleteOrderResponse.wrap(buffer, offset, end);
            return deleteOrderResponse;
        }
        if (templateId == 10012L) {
            forcedLogoutNotification.wrap(buffer, offset, end);
            return forcedLogoutNotification;
        }
        if (templateId == 10043L) {
            forcedUserLogoutNotification.wrap(buffer, offset, end);
            return forcedUserLogoutNotification;
        }
        if (templateId == 10023L) {
            heartbeatNotification.wrap(buffer, offset, end);
            return heartbeatNotification;
        }
        if (templateId == 10041L) {
            inquireEnrichmentRuleIdListResponse.wrap(buffer, offset, end);
            return inquireEnrichmentRuleIdListResponse;
        }
        if (templateId == 10306L) {
            inquireMmParameterResponse.wrap(buffer, offset, end);
            return inquireMmParameterResponse;
        }
        if (templateId == 10324L) {
            inquireMarginBasedRiskLimitResponse.wrap(buffer, offset, end);
            return inquireMarginBasedRiskLimitResponse;
        }
        if (templateId == 10036L) {
            inquireSessionListResponse.wrap(buffer, offset, end);
            return inquireSessionListResponse;
        }
        if (templateId == 10039L) {
            inquireUserResponse.wrap(buffer, offset, end);
            return inquireUserResponse;
        }
        if (templateId == 10037L) {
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
        if (templateId == 10304L) {
            mmParameterDefinitionResponse.wrap(buffer, offset, end);
            return mmParameterDefinitionResponse;
        }
        if (templateId == 10116L) {
            massOrderAck.wrap(buffer, offset, end);
            return massOrderAck;
        }
        if (templateId == 10406L) {
            massQuoteResponse.wrap(buffer, offset, end);
            return massQuoteResponse;
        }
        if (templateId == 10108L) {
            modifyOrderNrResponse.wrap(buffer, offset, end);
            return modifyOrderNrResponse;
        }
        if (templateId == 10107L) {
            modifyOrderResponse.wrap(buffer, offset, end);
            return modifyOrderResponse;
        }
        if (templateId == 10102L) {
            newOrderNrResponse.wrap(buffer, offset, end);
            return newOrderNrResponse;
        }
        if (templateId == 10101L) {
            newOrderResponse.wrap(buffer, offset, end);
            return newOrderResponse;
        }
        if (templateId == 10031L) {
            newsBroadcast.wrap(buffer, offset, end);
            return newsBroadcast;
        }
        if (templateId == 10104L) {
            orderExecNotification.wrap(buffer, offset, end);
            return orderExecNotification;
        }
        if (templateId == 10117L) {
            orderExecReportBroadcast.wrap(buffer, offset, end);
            return orderExecReportBroadcast;
        }
        if (templateId == 10103L) {
            orderExecResponse.wrap(buffer, offset, end);
            return orderExecResponse;
        }
        if (templateId == 10042L) {
            partyActionReport.wrap(buffer, offset, end);
            return partyActionReport;
        }
        if (templateId == 10034L) {
            partyEntitlementsUpdateReport.wrap(buffer, offset, end);
            return partyEntitlementsUpdateReport;
        }
        if (templateId == 10321L) {
            pingResponse.wrap(buffer, offset, end);
            return pingResponse;
        }
        if (templateId == 10313L) {
            preTradeRiskLimitResponse.wrap(buffer, offset, end);
            return preTradeRiskLimitResponse;
        }
        if (templateId == 10411L) {
            quoteActivationNotification.wrap(buffer, offset, end);
            return quoteActivationNotification;
        }
        if (templateId == 10404L) {
            quoteActivationResponse.wrap(buffer, offset, end);
            return quoteActivationResponse;
        }
        if (templateId == 10407L) {
            quoteExecutionReport.wrap(buffer, offset, end);
            return quoteExecutionReport;
        }
        if (templateId == 10402L) {
            rfqResponse.wrap(buffer, offset, end);
            return rfqResponse;
        }
        if (templateId == 10010L) {
            reject.wrap(buffer, offset, end);
            return reject;
        }
        if (templateId == 10027L) {
            retransmitMeMessageResponse.wrap(buffer, offset, end);
            return retransmitMeMessageResponse;
        }
        if (templateId == 10009L) {
            retransmitResponse.wrap(buffer, offset, end);
            return retransmitResponse;
        }
        if (templateId == 10033L) {
            riskNotificationBroadcast.wrap(buffer, offset, end);
            return riskNotificationBroadcast;
        }
        if (templateId == 10708L) {
            srqsCreateDealNotification.wrap(buffer, offset, end);
            return srqsCreateDealNotification;
        }
        if (templateId == 10709L) {
            srqsDealNotification.wrap(buffer, offset, end);
            return srqsDealNotification;
        }
        if (templateId == 10705L) {
            srqsDealResponse.wrap(buffer, offset, end);
            return srqsDealResponse;
        }
        if (templateId == 10719L) {
            srqsInquireSmartRespondentResponse.wrap(buffer, offset, end);
            return srqsInquireSmartRespondentResponse;
        }
        if (templateId == 10713L) {
            srqsNegotiationNotification.wrap(buffer, offset, end);
            return srqsNegotiationNotification;
        }
        if (templateId == 10712L) {
            srqsNegotiationRequesterNotification.wrap(buffer, offset, end);
            return srqsNegotiationRequesterNotification;
        }
        if (templateId == 10715L) {
            srqsNegotiationStatusNotification.wrap(buffer, offset, end);
            return srqsNegotiationStatusNotification;
        }
        if (templateId == 10711L) {
            srqsOpenNegotiationNotification.wrap(buffer, offset, end);
            return srqsOpenNegotiationNotification;
        }
        if (templateId == 10710L) {
            srqsOpenNegotiationRequesterNotification.wrap(buffer, offset, end);
            return srqsOpenNegotiationRequesterNotification;
        }
        if (templateId == 10707L) {
            srqsQuoteNotification.wrap(buffer, offset, end);
            return srqsQuoteNotification;
        }
        if (templateId == 10703L) {
            srqsQuoteResponse.wrap(buffer, offset, end);
            return srqsQuoteResponse;
        }
        if (templateId == 10723L) {
            srqsQuoteSnapshotNotification.wrap(buffer, offset, end);
            return srqsQuoteSnapshotNotification;
        }
        if (templateId == 10722L) {
            srqsResponse.wrap(buffer, offset, end);
            return srqsResponse;
        }
        if (templateId == 10714L) {
            srqsStatusBroadcast.wrap(buffer, offset, end);
            return srqsStatusBroadcast;
        }
        if (templateId == 10030L) {
            serviceAvailabilityBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityBroadcast;
        }
        if (templateId == 10044L) {
            serviceAvailabilityMarketBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityMarketBroadcast;
        }
        if (templateId == 10045L) {
            statusBroadcast.wrap(buffer, offset, end);
            return statusBroadcast;
        }
        if (templateId == 10005L) {
            subscribeResponse.wrap(buffer, offset, end);
            return subscribeResponse;
        }
        if (templateId == 10607L) {
            tesApproveBroadcast.wrap(buffer, offset, end);
            return tesApproveBroadcast;
        }
        if (templateId == 10604L) {
            tesBroadcast.wrap(buffer, offset, end);
            return tesBroadcast;
        }
        if (templateId == 10606L) {
            tesDeleteBroadcast.wrap(buffer, offset, end);
            return tesDeleteBroadcast;
        }
        if (templateId == 10610L) {
            tesExecutionBroadcast.wrap(buffer, offset, end);
            return tesExecutionBroadcast;
        }
        if (templateId == 10330L) {
            tesInquireBoundaryPricesResponse.wrap(buffer, offset, end);
            return tesInquireBoundaryPricesResponse;
        }
        if (templateId == 10611L) {
            tesResponse.wrap(buffer, offset, end);
            return tesResponse;
        }
        if (templateId == 10632L) {
            tesReversalBroadcast.wrap(buffer, offset, end);
            return tesReversalBroadcast;
        }
        if (templateId == 10614L) {
            tesTradeBroadcast.wrap(buffer, offset, end);
            return tesTradeBroadcast;
        }
        if (templateId == 10615L) {
            tesTradingSessionStatusBroadcast.wrap(buffer, offset, end);
            return tesTradingSessionStatusBroadcast;
        }
        if (templateId == 10613L) {
            tesUploadBroadcast.wrap(buffer, offset, end);
            return tesUploadBroadcast;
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
        if (templateId == 10905L) {
            tradingActionResponse.wrap(buffer, offset, end);
            return tradingActionResponse;
        }
        if (templateId == 10307L) {
            tradingSessionStatusBroadcast.wrap(buffer, offset, end);
            return tradingSessionStatusBroadcast;
        }
        if (templateId == 10007L) {
            unsubscribeResponse.wrap(buffer, offset, end);
            return unsubscribeResponse;
        }
        if (templateId == 10332L) {
            updateReferencePricesResponse.wrap(buffer, offset, end);
            return updateReferencePricesResponse;
        }
        if (templateId == 10326L) {
            updateRemainingRiskAllowanceBaseResponse.wrap(buffer, offset, end);
            return updateRemainingRiskAllowanceBaseResponse;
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
