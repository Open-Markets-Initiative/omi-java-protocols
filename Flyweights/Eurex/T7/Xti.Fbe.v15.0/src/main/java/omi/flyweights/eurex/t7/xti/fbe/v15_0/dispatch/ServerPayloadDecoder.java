package omi.flyweights.eurex.t7.xti.fbe.v15_0.dispatch;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.BroadcastErrorNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.CrossRequestResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllOrderBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllOrderNrResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllOrderQuoteEventBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllOrderResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllQuoteBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteAllQuoteResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteOrderBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteOrderNrResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.DeleteOrderResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ExtendedDeletionReport;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ForcedLogoutNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ForcedUserLogoutNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.HeartbeatNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.InquireEnrichmentRuleIdListResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.InquireSessionListResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.InquireUserResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.IssuerNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.IssuerSecurityStateChangeResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.LegalNotificationBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.LogonResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.LogoutResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.MassQuoteResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ModifyOrderNrResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ModifyOrderResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.NewOrderNrResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.NewOrderResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.NewsBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OrderExecNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OrderExecReportBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OrderExecResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OtcResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OtcUploadBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OverallRiskLimitsDefinitionResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.OverallRiskLimitsReport;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.PartyActionReport;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.PartyEntitlementsUpdateReport;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.PingResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.PreTradeRiskLimitResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.QuoteActivationNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.QuoteActivationResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.QuoteExecutionReport;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.Reject;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RetransmitMeMessageResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RetransmitResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqRejectNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqReplyNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqReplyResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RfqSpecialistIssuerBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.RiskNotificationBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ServiceAvailabilityBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ServiceAvailabilityMarketBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.SpecialistDeleteAllOrderBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.SpecialistInstrumentEventNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.SpecialistOrderBookNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.SpecialistSecurityStateChangeResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.StatusBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.SubscribeResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesApproveBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesDeleteBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesExecutionBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesReversalBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesTradeBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TesTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.ThrottleUpdateNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TmTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TradeBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TradingActionResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.TrailingStopUpdateNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.UnsubscribeResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.UserLoginResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.UserLogoutResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightCreateDealNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightDealResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightDealStatusNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightDeleteAllQuoteNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightNegotiationNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightNegotiationRequesterNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightNegotiationStatusNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightOpenNegotiationNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightOpenNegotiationRequesterNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightQuoteNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightQuoteRequesterNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightQuoteResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightQuoteSnapshotNotification;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightResponse;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.messages.application.XetraEnLightStatusBroadcast;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final BroadcastErrorNotification broadcastErrorNotification = new BroadcastErrorNotification();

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

    private final ExtendedDeletionReport extendedDeletionReport = new ExtendedDeletionReport();

    private final ForcedLogoutNotification forcedLogoutNotification = new ForcedLogoutNotification();

    private final ForcedUserLogoutNotification forcedUserLogoutNotification = new ForcedUserLogoutNotification();

    private final HeartbeatNotification heartbeatNotification = new HeartbeatNotification();

    private final InquireEnrichmentRuleIdListResponse inquireEnrichmentRuleIdListResponse = new InquireEnrichmentRuleIdListResponse();

    private final InquireSessionListResponse inquireSessionListResponse = new InquireSessionListResponse();

    private final InquireUserResponse inquireUserResponse = new InquireUserResponse();

    private final IssuerNotification issuerNotification = new IssuerNotification();

    private final IssuerSecurityStateChangeResponse issuerSecurityStateChangeResponse = new IssuerSecurityStateChangeResponse();

    private final LegalNotificationBroadcast legalNotificationBroadcast = new LegalNotificationBroadcast();

    private final LogonResponse logonResponse = new LogonResponse();

    private final LogoutResponse logoutResponse = new LogoutResponse();

    private final MassQuoteResponse massQuoteResponse = new MassQuoteResponse();

    private final ModifyOrderNrResponse modifyOrderNrResponse = new ModifyOrderNrResponse();

    private final ModifyOrderResponse modifyOrderResponse = new ModifyOrderResponse();

    private final NewOrderNrResponse newOrderNrResponse = new NewOrderNrResponse();

    private final NewOrderResponse newOrderResponse = new NewOrderResponse();

    private final NewsBroadcast newsBroadcast = new NewsBroadcast();

    private final OtcResponse otcResponse = new OtcResponse();

    private final OtcUploadBroadcast otcUploadBroadcast = new OtcUploadBroadcast();

    private final OrderExecNotification orderExecNotification = new OrderExecNotification();

    private final OrderExecReportBroadcast orderExecReportBroadcast = new OrderExecReportBroadcast();

    private final OrderExecResponse orderExecResponse = new OrderExecResponse();

    private final OverallRiskLimitsDefinitionResponse overallRiskLimitsDefinitionResponse = new OverallRiskLimitsDefinitionResponse();

    private final OverallRiskLimitsReport overallRiskLimitsReport = new OverallRiskLimitsReport();

    private final PartyActionReport partyActionReport = new PartyActionReport();

    private final PartyEntitlementsUpdateReport partyEntitlementsUpdateReport = new PartyEntitlementsUpdateReport();

    private final PingResponse pingResponse = new PingResponse();

    private final PreTradeRiskLimitResponse preTradeRiskLimitResponse = new PreTradeRiskLimitResponse();

    private final QuoteActivationNotification quoteActivationNotification = new QuoteActivationNotification();

    private final QuoteActivationResponse quoteActivationResponse = new QuoteActivationResponse();

    private final QuoteExecutionReport quoteExecutionReport = new QuoteExecutionReport();

    private final RfqBroadcast rfqBroadcast = new RfqBroadcast();

    private final RfqRejectNotification rfqRejectNotification = new RfqRejectNotification();

    private final RfqReplyNotification rfqReplyNotification = new RfqReplyNotification();

    private final RfqReplyResponse rfqReplyResponse = new RfqReplyResponse();

    private final RfqResponse rfqResponse = new RfqResponse();

    private final RfqSpecialistIssuerBroadcast rfqSpecialistIssuerBroadcast = new RfqSpecialistIssuerBroadcast();

    private final Reject reject = new Reject();

    private final RetransmitMeMessageResponse retransmitMeMessageResponse = new RetransmitMeMessageResponse();

    private final RetransmitResponse retransmitResponse = new RetransmitResponse();

    private final RiskNotificationBroadcast riskNotificationBroadcast = new RiskNotificationBroadcast();

    private final ServiceAvailabilityBroadcast serviceAvailabilityBroadcast = new ServiceAvailabilityBroadcast();

    private final ServiceAvailabilityMarketBroadcast serviceAvailabilityMarketBroadcast = new ServiceAvailabilityMarketBroadcast();

    private final SpecialistDeleteAllOrderBroadcast specialistDeleteAllOrderBroadcast = new SpecialistDeleteAllOrderBroadcast();

    private final SpecialistInstrumentEventNotification specialistInstrumentEventNotification = new SpecialistInstrumentEventNotification();

    private final SpecialistOrderBookNotification specialistOrderBookNotification = new SpecialistOrderBookNotification();

    private final SpecialistSecurityStateChangeResponse specialistSecurityStateChangeResponse = new SpecialistSecurityStateChangeResponse();

    private final StatusBroadcast statusBroadcast = new StatusBroadcast();

    private final SubscribeResponse subscribeResponse = new SubscribeResponse();

    private final TesApproveBroadcast tesApproveBroadcast = new TesApproveBroadcast();

    private final TesBroadcast tesBroadcast = new TesBroadcast();

    private final TesDeleteBroadcast tesDeleteBroadcast = new TesDeleteBroadcast();

    private final TesExecutionBroadcast tesExecutionBroadcast = new TesExecutionBroadcast();

    private final TesResponse tesResponse = new TesResponse();

    private final TesReversalBroadcast tesReversalBroadcast = new TesReversalBroadcast();

    private final TesTradeBroadcast tesTradeBroadcast = new TesTradeBroadcast();

    private final TesTradingSessionStatusBroadcast tesTradingSessionStatusBroadcast = new TesTradingSessionStatusBroadcast();

    private final TmTradingSessionStatusBroadcast tmTradingSessionStatusBroadcast = new TmTradingSessionStatusBroadcast();

    private final ThrottleUpdateNotification throttleUpdateNotification = new ThrottleUpdateNotification();

    private final TradeBroadcast tradeBroadcast = new TradeBroadcast();

    private final TradingActionResponse tradingActionResponse = new TradingActionResponse();

    private final TradingSessionStatusBroadcast tradingSessionStatusBroadcast = new TradingSessionStatusBroadcast();

    private final TrailingStopUpdateNotification trailingStopUpdateNotification = new TrailingStopUpdateNotification();

    private final UnsubscribeResponse unsubscribeResponse = new UnsubscribeResponse();

    private final UserLoginResponse userLoginResponse = new UserLoginResponse();

    private final UserLogoutResponse userLogoutResponse = new UserLogoutResponse();

    private final XetraEnLightCreateDealNotification xetraEnLightCreateDealNotification = new XetraEnLightCreateDealNotification();

    private final XetraEnLightDealResponse xetraEnLightDealResponse = new XetraEnLightDealResponse();

    private final XetraEnLightDealStatusNotification xetraEnLightDealStatusNotification = new XetraEnLightDealStatusNotification();

    private final XetraEnLightDeleteAllQuoteNotification xetraEnLightDeleteAllQuoteNotification = new XetraEnLightDeleteAllQuoteNotification();

    private final XetraEnLightNegotiationNotification xetraEnLightNegotiationNotification = new XetraEnLightNegotiationNotification();

    private final XetraEnLightNegotiationRequesterNotification xetraEnLightNegotiationRequesterNotification = new XetraEnLightNegotiationRequesterNotification();

    private final XetraEnLightNegotiationStatusNotification xetraEnLightNegotiationStatusNotification = new XetraEnLightNegotiationStatusNotification();

    private final XetraEnLightOpenNegotiationNotification xetraEnLightOpenNegotiationNotification = new XetraEnLightOpenNegotiationNotification();

    private final XetraEnLightOpenNegotiationRequesterNotification xetraEnLightOpenNegotiationRequesterNotification = new XetraEnLightOpenNegotiationRequesterNotification();

    private final XetraEnLightQuoteNotification xetraEnLightQuoteNotification = new XetraEnLightQuoteNotification();

    private final XetraEnLightQuoteRequesterNotification xetraEnLightQuoteRequesterNotification = new XetraEnLightQuoteRequesterNotification();

    private final XetraEnLightQuoteResponse xetraEnLightQuoteResponse = new XetraEnLightQuoteResponse();

    private final XetraEnLightQuoteSnapshotNotification xetraEnLightQuoteSnapshotNotification = new XetraEnLightQuoteSnapshotNotification();

    private final XetraEnLightResponse xetraEnLightResponse = new XetraEnLightResponse();

    private final XetraEnLightStatusBroadcast xetraEnLightStatusBroadcast = new XetraEnLightStatusBroadcast();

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
     * @throws omi.flyweights.eurex.t7.xti.fbe.v15_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10032L) {
            broadcastErrorNotification.wrap(buffer, offset, end);
            return broadcastErrorNotification;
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
        if (templateId == 10128L) {
            extendedDeletionReport.wrap(buffer, offset, end);
            return extendedDeletionReport;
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
        if (templateId == 10036L) {
            inquireSessionListResponse.wrap(buffer, offset, end);
            return inquireSessionListResponse;
        }
        if (templateId == 10039L) {
            inquireUserResponse.wrap(buffer, offset, end);
            return inquireUserResponse;
        }
        if (templateId == 10316L) {
            issuerNotification.wrap(buffer, offset, end);
            return issuerNotification;
        }
        if (templateId == 10315L) {
            issuerSecurityStateChangeResponse.wrap(buffer, offset, end);
            return issuerSecurityStateChangeResponse;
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
        if (templateId == 10617L) {
            otcResponse.wrap(buffer, offset, end);
            return otcResponse;
        }
        if (templateId == 10618L) {
            otcUploadBroadcast.wrap(buffer, offset, end);
            return otcUploadBroadcast;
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
        if (templateId == 10903L) {
            overallRiskLimitsDefinitionResponse.wrap(buffer, offset, end);
            return overallRiskLimitsDefinitionResponse;
        }
        if (templateId == 10902L) {
            overallRiskLimitsReport.wrap(buffer, offset, end);
            return overallRiskLimitsReport;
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
        if (templateId == 10415L) {
            rfqBroadcast.wrap(buffer, offset, end);
            return rfqBroadcast;
        }
        if (templateId == 10420L) {
            rfqRejectNotification.wrap(buffer, offset, end);
            return rfqRejectNotification;
        }
        if (templateId == 10424L) {
            rfqReplyNotification.wrap(buffer, offset, end);
            return rfqReplyNotification;
        }
        if (templateId == 10423L) {
            rfqReplyResponse.wrap(buffer, offset, end);
            return rfqReplyResponse;
        }
        if (templateId == 10402L) {
            rfqResponse.wrap(buffer, offset, end);
            return rfqResponse;
        }
        if (templateId == 10419L) {
            rfqSpecialistIssuerBroadcast.wrap(buffer, offset, end);
            return rfqSpecialistIssuerBroadcast;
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
        if (templateId == 10030L) {
            serviceAvailabilityBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityBroadcast;
        }
        if (templateId == 10044L) {
            serviceAvailabilityMarketBroadcast.wrap(buffer, offset, end);
            return serviceAvailabilityMarketBroadcast;
        }
        if (templateId == 10137L) {
            specialistDeleteAllOrderBroadcast.wrap(buffer, offset, end);
            return specialistDeleteAllOrderBroadcast;
        }
        if (templateId == 10319L) {
            specialistInstrumentEventNotification.wrap(buffer, offset, end);
            return specialistInstrumentEventNotification;
        }
        if (templateId == 10136L) {
            specialistOrderBookNotification.wrap(buffer, offset, end);
            return specialistOrderBookNotification;
        }
        if (templateId == 10318L) {
            specialistSecurityStateChangeResponse.wrap(buffer, offset, end);
            return specialistSecurityStateChangeResponse;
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
        if (templateId == 10127L) {
            trailingStopUpdateNotification.wrap(buffer, offset, end);
            return trailingStopUpdateNotification;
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
        if (templateId == 10808L) {
            xetraEnLightCreateDealNotification.wrap(buffer, offset, end);
            return xetraEnLightCreateDealNotification;
        }
        if (templateId == 10805L) {
            xetraEnLightDealResponse.wrap(buffer, offset, end);
            return xetraEnLightDealResponse;
        }
        if (templateId == 10825L) {
            xetraEnLightDealStatusNotification.wrap(buffer, offset, end);
            return xetraEnLightDealStatusNotification;
        }
        if (templateId == 10824L) {
            xetraEnLightDeleteAllQuoteNotification.wrap(buffer, offset, end);
            return xetraEnLightDeleteAllQuoteNotification;
        }
        if (templateId == 10813L) {
            xetraEnLightNegotiationNotification.wrap(buffer, offset, end);
            return xetraEnLightNegotiationNotification;
        }
        if (templateId == 10812L) {
            xetraEnLightNegotiationRequesterNotification.wrap(buffer, offset, end);
            return xetraEnLightNegotiationRequesterNotification;
        }
        if (templateId == 10815L) {
            xetraEnLightNegotiationStatusNotification.wrap(buffer, offset, end);
            return xetraEnLightNegotiationStatusNotification;
        }
        if (templateId == 10811L) {
            xetraEnLightOpenNegotiationNotification.wrap(buffer, offset, end);
            return xetraEnLightOpenNegotiationNotification;
        }
        if (templateId == 10810L) {
            xetraEnLightOpenNegotiationRequesterNotification.wrap(buffer, offset, end);
            return xetraEnLightOpenNegotiationRequesterNotification;
        }
        if (templateId == 10807L) {
            xetraEnLightQuoteNotification.wrap(buffer, offset, end);
            return xetraEnLightQuoteNotification;
        }
        if (templateId == 10816L) {
            xetraEnLightQuoteRequesterNotification.wrap(buffer, offset, end);
            return xetraEnLightQuoteRequesterNotification;
        }
        if (templateId == 10803L) {
            xetraEnLightQuoteResponse.wrap(buffer, offset, end);
            return xetraEnLightQuoteResponse;
        }
        if (templateId == 10823L) {
            xetraEnLightQuoteSnapshotNotification.wrap(buffer, offset, end);
            return xetraEnLightQuoteSnapshotNotification;
        }
        if (templateId == 10822L) {
            xetraEnLightResponse.wrap(buffer, offset, end);
            return xetraEnLightResponse;
        }
        if (templateId == 10814L) {
            xetraEnLightStatusBroadcast.wrap(buffer, offset, end);
            return xetraEnLightStatusBroadcast;
        }
        return null;
    }
}
