package omi.flyweights.eurex.t7.eti.fbe.v15_0.dispatch;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddComplexInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddFlexibleInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.AddScaledSimpleInstrumentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketDeleteBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketExecutionBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.BasketResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ClipResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.CrossRequestResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteAllQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.DeleteOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.HeartbeatNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireMarginBasedRiskLimitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireMmParameterResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.InquireSessionListResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.LogoutResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MassOrderAck;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MassQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.MmParameterDefinitionResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ModifyOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.NewOrderNrResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PartyActionReport;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PartyEntitlementsUpdateReport;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PingResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.PreTradeRiskLimitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.QuoteActivationResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RetransmitResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RfqResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.RiskNotificationBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ServiceAvailabilityBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ServiceAvailabilityMarketBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsDealNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsDealResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsInquireSmartRespondentResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationRequesterNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsNegotiationStatusNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsOpenNegotiationNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsQuoteSnapshotNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SrqsStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.StatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.SubscribeResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesDeleteBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesExecutionBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesInquireBoundaryPricesResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesResponse;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesReversalBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesTradeBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TesTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.ThrottleUpdateNotification;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TmTradingSessionStatusBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TradeBroadcast;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application.TradingActionResponse;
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

    private final BasketDeleteBroadcast basketDeleteBroadcast = new BasketDeleteBroadcast();

    private final BasketExecutionBroadcast basketExecutionBroadcast = new BasketExecutionBroadcast();

    private final BasketResponse basketResponse = new BasketResponse();

    private final ClipResponse clipResponse = new ClipResponse();

    private final CrossRequestResponse crossRequestResponse = new CrossRequestResponse();

    private final DeleteAllOrderNrResponse deleteAllOrderNrResponse = new DeleteAllOrderNrResponse();

    private final DeleteAllQuoteResponse deleteAllQuoteResponse = new DeleteAllQuoteResponse();

    private final DeleteOrderNrResponse deleteOrderNrResponse = new DeleteOrderNrResponse();

    private final HeartbeatNotification heartbeatNotification = new HeartbeatNotification();

    private final InquireMmParameterResponse inquireMmParameterResponse = new InquireMmParameterResponse();

    private final InquireMarginBasedRiskLimitResponse inquireMarginBasedRiskLimitResponse = new InquireMarginBasedRiskLimitResponse();

    private final InquireSessionListResponse inquireSessionListResponse = new InquireSessionListResponse();

    private final LogoutResponse logoutResponse = new LogoutResponse();

    private final MmParameterDefinitionResponse mmParameterDefinitionResponse = new MmParameterDefinitionResponse();

    private final MassOrderAck massOrderAck = new MassOrderAck();

    private final MassQuoteResponse massQuoteResponse = new MassQuoteResponse();

    private final ModifyOrderNrResponse modifyOrderNrResponse = new ModifyOrderNrResponse();

    private final NewOrderNrResponse newOrderNrResponse = new NewOrderNrResponse();

    private final PartyActionReport partyActionReport = new PartyActionReport();

    private final PartyEntitlementsUpdateReport partyEntitlementsUpdateReport = new PartyEntitlementsUpdateReport();

    private final PingResponse pingResponse = new PingResponse();

    private final PreTradeRiskLimitResponse preTradeRiskLimitResponse = new PreTradeRiskLimitResponse();

    private final QuoteActivationResponse quoteActivationResponse = new QuoteActivationResponse();

    private final RfqResponse rfqResponse = new RfqResponse();

    private final RetransmitResponse retransmitResponse = new RetransmitResponse();

    private final RiskNotificationBroadcast riskNotificationBroadcast = new RiskNotificationBroadcast();

    private final SrqsDealNotification srqsDealNotification = new SrqsDealNotification();

    private final SrqsDealResponse srqsDealResponse = new SrqsDealResponse();

    private final SrqsInquireSmartRespondentResponse srqsInquireSmartRespondentResponse = new SrqsInquireSmartRespondentResponse();

    private final SrqsNegotiationNotification srqsNegotiationNotification = new SrqsNegotiationNotification();

    private final SrqsNegotiationRequesterNotification srqsNegotiationRequesterNotification = new SrqsNegotiationRequesterNotification();

    private final SrqsNegotiationStatusNotification srqsNegotiationStatusNotification = new SrqsNegotiationStatusNotification();

    private final SrqsOpenNegotiationNotification srqsOpenNegotiationNotification = new SrqsOpenNegotiationNotification();

    private final SrqsQuoteNotification srqsQuoteNotification = new SrqsQuoteNotification();

    private final SrqsQuoteResponse srqsQuoteResponse = new SrqsQuoteResponse();

    private final SrqsQuoteSnapshotNotification srqsQuoteSnapshotNotification = new SrqsQuoteSnapshotNotification();

    private final SrqsResponse srqsResponse = new SrqsResponse();

    private final SrqsStatusBroadcast srqsStatusBroadcast = new SrqsStatusBroadcast();

    private final ServiceAvailabilityBroadcast serviceAvailabilityBroadcast = new ServiceAvailabilityBroadcast();

    private final ServiceAvailabilityMarketBroadcast serviceAvailabilityMarketBroadcast = new ServiceAvailabilityMarketBroadcast();

    private final StatusBroadcast statusBroadcast = new StatusBroadcast();

    private final SubscribeResponse subscribeResponse = new SubscribeResponse();

    private final TesDeleteBroadcast tesDeleteBroadcast = new TesDeleteBroadcast();

    private final TesExecutionBroadcast tesExecutionBroadcast = new TesExecutionBroadcast();

    private final TesInquireBoundaryPricesResponse tesInquireBoundaryPricesResponse = new TesInquireBoundaryPricesResponse();

    private final TesResponse tesResponse = new TesResponse();

    private final TesReversalBroadcast tesReversalBroadcast = new TesReversalBroadcast();

    private final TesTradeBroadcast tesTradeBroadcast = new TesTradeBroadcast();

    private final TesTradingSessionStatusBroadcast tesTradingSessionStatusBroadcast = new TesTradingSessionStatusBroadcast();

    private final TmTradingSessionStatusBroadcast tmTradingSessionStatusBroadcast = new TmTradingSessionStatusBroadcast();

    private final ThrottleUpdateNotification throttleUpdateNotification = new ThrottleUpdateNotification();

    private final TradeBroadcast tradeBroadcast = new TradeBroadcast();

    private final TradingActionResponse tradingActionResponse = new TradingActionResponse();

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
        if (templateId == 10133L) {
            clipResponse.wrap(buffer, offset, end);
            return clipResponse;
        }
        if (templateId == 10119L) {
            crossRequestResponse.wrap(buffer, offset, end);
            return crossRequestResponse;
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
        if (templateId == 10023L) {
            heartbeatNotification.wrap(buffer, offset, end);
            return heartbeatNotification;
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
        if (templateId == 10102L) {
            newOrderNrResponse.wrap(buffer, offset, end);
            return newOrderNrResponse;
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
        if (templateId == 10404L) {
            quoteActivationResponse.wrap(buffer, offset, end);
            return quoteActivationResponse;
        }
        if (templateId == 10402L) {
            rfqResponse.wrap(buffer, offset, end);
            return rfqResponse;
        }
        if (templateId == 10009L) {
            retransmitResponse.wrap(buffer, offset, end);
            return retransmitResponse;
        }
        if (templateId == 10033L) {
            riskNotificationBroadcast.wrap(buffer, offset, end);
            return riskNotificationBroadcast;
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
