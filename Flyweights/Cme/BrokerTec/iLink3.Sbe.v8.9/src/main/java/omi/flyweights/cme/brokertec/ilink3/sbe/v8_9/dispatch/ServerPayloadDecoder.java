package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.dispatch;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.BusinessReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.EstablishmentAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.EstablishmentReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportCancel;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportElimination;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportModify;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportNew;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportStatus;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeAddendumOutright;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeAddendumSpread;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeAddendumSpreadLeg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeOutright;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeSpread;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.ExecutionReportTradeSpreadLeg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.MassQuoteAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.MassQuoteResponse;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.NegotiationReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.NegotiationResponse;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.NotApplied;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.OrderCancelReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.OrderCancelReplaceReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.OrderMassActionReport;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.PartyDetailsDefinitionRequestAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.PartyDetailsListReport;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.QuoteCancelAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.RequestForQuoteAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.Retransmission;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.RetransmitReject;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.SecurityDefinitionResponse;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.Sequence;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application.Terminate;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final NegotiationResponse negotiationResponse = new NegotiationResponse();

    private final NegotiationReject negotiationReject = new NegotiationReject();

    private final EstablishmentAck establishmentAck = new EstablishmentAck();

    private final EstablishmentReject establishmentReject = new EstablishmentReject();

    private final Sequence sequence = new Sequence();

    private final Terminate terminate = new Terminate();

    private final Retransmission retransmission = new Retransmission();

    private final RetransmitReject retransmitReject = new RetransmitReject();

    private final NotApplied notApplied = new NotApplied();

    private final PartyDetailsDefinitionRequestAck partyDetailsDefinitionRequestAck = new PartyDetailsDefinitionRequestAck();

    private final BusinessReject businessReject = new BusinessReject();

    private final ExecutionReportNew executionReportNew = new ExecutionReportNew();

    private final ExecutionReportReject executionReportReject = new ExecutionReportReject();

    private final ExecutionReportElimination executionReportElimination = new ExecutionReportElimination();

    private final ExecutionReportTradeOutright executionReportTradeOutright = new ExecutionReportTradeOutright();

    private final ExecutionReportTradeSpread executionReportTradeSpread = new ExecutionReportTradeSpread();

    private final ExecutionReportTradeSpreadLeg executionReportTradeSpreadLeg = new ExecutionReportTradeSpreadLeg();

    private final ExecutionReportModify executionReportModify = new ExecutionReportModify();

    private final ExecutionReportStatus executionReportStatus = new ExecutionReportStatus();

    private final ExecutionReportCancel executionReportCancel = new ExecutionReportCancel();

    private final OrderCancelReject orderCancelReject = new OrderCancelReject();

    private final OrderCancelReplaceReject orderCancelReplaceReject = new OrderCancelReplaceReject();

    private final PartyDetailsListReport partyDetailsListReport = new PartyDetailsListReport();

    private final MassQuoteAck massQuoteAck = new MassQuoteAck();

    private final RequestForQuoteAck requestForQuoteAck = new RequestForQuoteAck();

    private final ExecutionReportTradeAddendumOutright executionReportTradeAddendumOutright = new ExecutionReportTradeAddendumOutright();

    private final ExecutionReportTradeAddendumSpread executionReportTradeAddendumSpread = new ExecutionReportTradeAddendumSpread();

    private final ExecutionReportTradeAddendumSpreadLeg executionReportTradeAddendumSpreadLeg = new ExecutionReportTradeAddendumSpreadLeg();

    private final SecurityDefinitionResponse securityDefinitionResponse = new SecurityDefinitionResponse();

    private final OrderMassActionReport orderMassActionReport = new OrderMassActionReport();

    private final QuoteCancelAck quoteCancelAck = new QuoteCancelAck();

    private final MassQuoteResponse massQuoteResponse = new MassQuoteResponse();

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
     * @throws omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 501L) {
            negotiationResponse.wrap(buffer, offset, end);
            return negotiationResponse;
        }
        if (templateId == 502L) {
            negotiationReject.wrap(buffer, offset, end);
            return negotiationReject;
        }
        if (templateId == 504L) {
            establishmentAck.wrap(buffer, offset, end);
            return establishmentAck;
        }
        if (templateId == 505L) {
            establishmentReject.wrap(buffer, offset, end);
            return establishmentReject;
        }
        if (templateId == 506L) {
            sequence.wrap(buffer, offset, end);
            return sequence;
        }
        if (templateId == 507L) {
            terminate.wrap(buffer, offset, end);
            return terminate;
        }
        if (templateId == 509L) {
            retransmission.wrap(buffer, offset, end);
            return retransmission;
        }
        if (templateId == 510L) {
            retransmitReject.wrap(buffer, offset, end);
            return retransmitReject;
        }
        if (templateId == 513L) {
            notApplied.wrap(buffer, offset, end);
            return notApplied;
        }
        if (templateId == 519L) {
            partyDetailsDefinitionRequestAck.wrap(buffer, offset, end);
            return partyDetailsDefinitionRequestAck;
        }
        if (templateId == 521L) {
            businessReject.wrap(buffer, offset, end);
            return businessReject;
        }
        if (templateId == 522L) {
            executionReportNew.wrap(buffer, offset, end);
            return executionReportNew;
        }
        if (templateId == 523L) {
            executionReportReject.wrap(buffer, offset, end);
            return executionReportReject;
        }
        if (templateId == 524L) {
            executionReportElimination.wrap(buffer, offset, end);
            return executionReportElimination;
        }
        if (templateId == 525L) {
            executionReportTradeOutright.wrap(buffer, offset, end);
            return executionReportTradeOutright;
        }
        if (templateId == 526L) {
            executionReportTradeSpread.wrap(buffer, offset, end);
            return executionReportTradeSpread;
        }
        if (templateId == 527L) {
            executionReportTradeSpreadLeg.wrap(buffer, offset, end);
            return executionReportTradeSpreadLeg;
        }
        if (templateId == 531L) {
            executionReportModify.wrap(buffer, offset, end);
            return executionReportModify;
        }
        if (templateId == 532L) {
            executionReportStatus.wrap(buffer, offset, end);
            return executionReportStatus;
        }
        if (templateId == 534L) {
            executionReportCancel.wrap(buffer, offset, end);
            return executionReportCancel;
        }
        if (templateId == 535L) {
            orderCancelReject.wrap(buffer, offset, end);
            return orderCancelReject;
        }
        if (templateId == 536L) {
            orderCancelReplaceReject.wrap(buffer, offset, end);
            return orderCancelReplaceReject;
        }
        if (templateId == 538L) {
            partyDetailsListReport.wrap(buffer, offset, end);
            return partyDetailsListReport;
        }
        if (templateId == 545L) {
            massQuoteAck.wrap(buffer, offset, end);
            return massQuoteAck;
        }
        if (templateId == 546L) {
            requestForQuoteAck.wrap(buffer, offset, end);
            return requestForQuoteAck;
        }
        if (templateId == 548L) {
            executionReportTradeAddendumOutright.wrap(buffer, offset, end);
            return executionReportTradeAddendumOutright;
        }
        if (templateId == 549L) {
            executionReportTradeAddendumSpread.wrap(buffer, offset, end);
            return executionReportTradeAddendumSpread;
        }
        if (templateId == 550L) {
            executionReportTradeAddendumSpreadLeg.wrap(buffer, offset, end);
            return executionReportTradeAddendumSpreadLeg;
        }
        if (templateId == 561L) {
            securityDefinitionResponse.wrap(buffer, offset, end);
            return securityDefinitionResponse;
        }
        if (templateId == 562L) {
            orderMassActionReport.wrap(buffer, offset, end);
            return orderMassActionReport;
        }
        if (templateId == 563L) {
            quoteCancelAck.wrap(buffer, offset, end);
            return quoteCancelAck;
        }
        if (templateId == 571L) {
            massQuoteResponse.wrap(buffer, offset, end);
            return massQuoteResponse;
        }
        return null;
    }
}
