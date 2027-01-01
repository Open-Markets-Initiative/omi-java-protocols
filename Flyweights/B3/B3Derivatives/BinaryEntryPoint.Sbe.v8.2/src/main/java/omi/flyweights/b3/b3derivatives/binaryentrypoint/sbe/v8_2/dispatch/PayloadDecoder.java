package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.dispatch;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.AllocationInstructionMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.AllocationReportMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.BusinessMessageRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.EstablishAckMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.EstablishMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.EstablishRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportCancelMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportForwardMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportModifyMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportNewMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.ExecutionReportTradeMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NegotiateMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NegotiateRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NegotiateResponseMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NewOrderCrossMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NewOrderSingleMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.NotAppliedMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.OrderCancelRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.OrderMassActionReportMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.OrderMassActionRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.PositionMaintenanceCancelRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.PositionMaintenanceReportMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.PositionMaintenanceRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.QuoteCancelMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.QuoteMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.QuoteRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.QuoteRequestRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.QuoteStatusReportMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.RetransmissionMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.RetransmitRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.RetransmitRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.SecurityDefinitionRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.SecurityDefinitionResponseMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.SequenceMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.SimpleModifyOrderMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.SimpleNewOrderMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.messages.application.TerminateMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final NegotiateMessage negotiateMessage = new NegotiateMessage();

    private final NegotiateResponseMessage negotiateResponseMessage = new NegotiateResponseMessage();

    private final NegotiateRejectMessage negotiateRejectMessage = new NegotiateRejectMessage();

    private final EstablishMessage establishMessage = new EstablishMessage();

    private final EstablishAckMessage establishAckMessage = new EstablishAckMessage();

    private final EstablishRejectMessage establishRejectMessage = new EstablishRejectMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final NotAppliedMessage notAppliedMessage = new NotAppliedMessage();

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final RetransmissionMessage retransmissionMessage = new RetransmissionMessage();

    private final RetransmitRejectMessage retransmitRejectMessage = new RetransmitRejectMessage();

    private final SimpleNewOrderMessage simpleNewOrderMessage = new SimpleNewOrderMessage();

    private final SimpleModifyOrderMessage simpleModifyOrderMessage = new SimpleModifyOrderMessage();

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final NewOrderCrossMessage newOrderCrossMessage = new NewOrderCrossMessage();

    private final ExecutionReportNewMessage executionReportNewMessage = new ExecutionReportNewMessage();

    private final ExecutionReportModifyMessage executionReportModifyMessage = new ExecutionReportModifyMessage();

    private final ExecutionReportCancelMessage executionReportCancelMessage = new ExecutionReportCancelMessage();

    private final ExecutionReportTradeMessage executionReportTradeMessage = new ExecutionReportTradeMessage();

    private final ExecutionReportRejectMessage executionReportRejectMessage = new ExecutionReportRejectMessage();

    private final ExecutionReportForwardMessage executionReportForwardMessage = new ExecutionReportForwardMessage();

    private final BusinessMessageRejectMessage businessMessageRejectMessage = new BusinessMessageRejectMessage();

    private final SecurityDefinitionRequestMessage securityDefinitionRequestMessage = new SecurityDefinitionRequestMessage();

    private final SecurityDefinitionResponseMessage securityDefinitionResponseMessage = new SecurityDefinitionResponseMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final QuoteStatusReportMessage quoteStatusReportMessage = new QuoteStatusReportMessage();

    private final QuoteMessage quoteMessage = new QuoteMessage();

    private final QuoteCancelMessage quoteCancelMessage = new QuoteCancelMessage();

    private final QuoteRequestRejectMessage quoteRequestRejectMessage = new QuoteRequestRejectMessage();

    private final PositionMaintenanceCancelRequestMessage positionMaintenanceCancelRequestMessage = new PositionMaintenanceCancelRequestMessage();

    private final PositionMaintenanceRequestMessage positionMaintenanceRequestMessage = new PositionMaintenanceRequestMessage();

    private final PositionMaintenanceReportMessage positionMaintenanceReportMessage = new PositionMaintenanceReportMessage();

    private final AllocationInstructionMessage allocationInstructionMessage = new AllocationInstructionMessage();

    private final AllocationReportMessage allocationReportMessage = new AllocationReportMessage();

    private final OrderMassActionRequestMessage orderMassActionRequestMessage = new OrderMassActionRequestMessage();

    private final OrderMassActionReportMessage orderMassActionReportMessage = new OrderMassActionReportMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            negotiateMessage.wrap(buffer, offset, end);
            return negotiateMessage;
        }
        if (templateId == 2L) {
            negotiateResponseMessage.wrap(buffer, offset, end);
            return negotiateResponseMessage;
        }
        if (templateId == 3L) {
            negotiateRejectMessage.wrap(buffer, offset, end);
            return negotiateRejectMessage;
        }
        if (templateId == 4L) {
            establishMessage.wrap(buffer, offset, end);
            return establishMessage;
        }
        if (templateId == 5L) {
            establishAckMessage.wrap(buffer, offset, end);
            return establishAckMessage;
        }
        if (templateId == 6L) {
            establishRejectMessage.wrap(buffer, offset, end);
            return establishRejectMessage;
        }
        if (templateId == 7L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 8L) {
            notAppliedMessage.wrap(buffer, offset, end);
            return notAppliedMessage;
        }
        if (templateId == 9L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 12L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 13L) {
            retransmissionMessage.wrap(buffer, offset, end);
            return retransmissionMessage;
        }
        if (templateId == 14L) {
            retransmitRejectMessage.wrap(buffer, offset, end);
            return retransmitRejectMessage;
        }
        if (templateId == 100L) {
            simpleNewOrderMessage.wrap(buffer, offset, end);
            return simpleNewOrderMessage;
        }
        if (templateId == 101L) {
            simpleModifyOrderMessage.wrap(buffer, offset, end);
            return simpleModifyOrderMessage;
        }
        if (templateId == 102L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 104L) {
            orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
            return orderCancelReplaceRequestMessage;
        }
        if (templateId == 105L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 106L) {
            newOrderCrossMessage.wrap(buffer, offset, end);
            return newOrderCrossMessage;
        }
        if (templateId == 200L) {
            executionReportNewMessage.wrap(buffer, offset, end);
            return executionReportNewMessage;
        }
        if (templateId == 201L) {
            executionReportModifyMessage.wrap(buffer, offset, end);
            return executionReportModifyMessage;
        }
        if (templateId == 202L) {
            executionReportCancelMessage.wrap(buffer, offset, end);
            return executionReportCancelMessage;
        }
        if (templateId == 203L) {
            executionReportTradeMessage.wrap(buffer, offset, end);
            return executionReportTradeMessage;
        }
        if (templateId == 204L) {
            executionReportRejectMessage.wrap(buffer, offset, end);
            return executionReportRejectMessage;
        }
        if (templateId == 205L) {
            executionReportForwardMessage.wrap(buffer, offset, end);
            return executionReportForwardMessage;
        }
        if (templateId == 206L) {
            businessMessageRejectMessage.wrap(buffer, offset, end);
            return businessMessageRejectMessage;
        }
        if (templateId == 300L) {
            securityDefinitionRequestMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestMessage;
        }
        if (templateId == 301L) {
            securityDefinitionResponseMessage.wrap(buffer, offset, end);
            return securityDefinitionResponseMessage;
        }
        if (templateId == 401L) {
            quoteRequestMessage.wrap(buffer, offset, end);
            return quoteRequestMessage;
        }
        if (templateId == 402L) {
            quoteStatusReportMessage.wrap(buffer, offset, end);
            return quoteStatusReportMessage;
        }
        if (templateId == 403L) {
            quoteMessage.wrap(buffer, offset, end);
            return quoteMessage;
        }
        if (templateId == 404L) {
            quoteCancelMessage.wrap(buffer, offset, end);
            return quoteCancelMessage;
        }
        if (templateId == 405L) {
            quoteRequestRejectMessage.wrap(buffer, offset, end);
            return quoteRequestRejectMessage;
        }
        if (templateId == 501L) {
            positionMaintenanceCancelRequestMessage.wrap(buffer, offset, end);
            return positionMaintenanceCancelRequestMessage;
        }
        if (templateId == 502L) {
            positionMaintenanceRequestMessage.wrap(buffer, offset, end);
            return positionMaintenanceRequestMessage;
        }
        if (templateId == 503L) {
            positionMaintenanceReportMessage.wrap(buffer, offset, end);
            return positionMaintenanceReportMessage;
        }
        if (templateId == 601L) {
            allocationInstructionMessage.wrap(buffer, offset, end);
            return allocationInstructionMessage;
        }
        if (templateId == 602L) {
            allocationReportMessage.wrap(buffer, offset, end);
            return allocationReportMessage;
        }
        if (templateId == 701L) {
            orderMassActionRequestMessage.wrap(buffer, offset, end);
            return orderMassActionRequestMessage;
        }
        if (templateId == 702L) {
            orderMassActionReportMessage.wrap(buffer, offset, end);
            return orderMassActionReportMessage;
        }
        return null;
    }
}
