package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.dispatch;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.AllocationReportMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.EstablishAckMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.EstablishRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.NegotiateRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.NegotiateResponseMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.NotAppliedMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.OrderMassActionRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.PositionMaintenanceCancelRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.RetransmissionMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.RetransmitRejectMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.RetransmitRequestMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.SecurityDefinitionResponseMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.SequenceMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application.TerminateMessage;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final NegotiateResponseMessage negotiateResponseMessage = new NegotiateResponseMessage();

    private final NegotiateRejectMessage negotiateRejectMessage = new NegotiateRejectMessage();

    private final EstablishAckMessage establishAckMessage = new EstablishAckMessage();

    private final EstablishRejectMessage establishRejectMessage = new EstablishRejectMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final NotAppliedMessage notAppliedMessage = new NotAppliedMessage();

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final RetransmissionMessage retransmissionMessage = new RetransmissionMessage();

    private final RetransmitRejectMessage retransmitRejectMessage = new RetransmitRejectMessage();

    private final SecurityDefinitionResponseMessage securityDefinitionResponseMessage = new SecurityDefinitionResponseMessage();

    private final PositionMaintenanceCancelRequestMessage positionMaintenanceCancelRequestMessage = new PositionMaintenanceCancelRequestMessage();

    private final AllocationReportMessage allocationReportMessage = new AllocationReportMessage();

    private final OrderMassActionRequestMessage orderMassActionRequestMessage = new OrderMassActionRequestMessage();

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
     * @throws omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 2L) {
            negotiateResponseMessage.wrap(buffer, offset, end);
            return negotiateResponseMessage;
        }
        if (templateId == 3L) {
            negotiateRejectMessage.wrap(buffer, offset, end);
            return negotiateRejectMessage;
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
        if (templateId == 301L) {
            securityDefinitionResponseMessage.wrap(buffer, offset, end);
            return securityDefinitionResponseMessage;
        }
        if (templateId == 501L) {
            positionMaintenanceCancelRequestMessage.wrap(buffer, offset, end);
            return positionMaintenanceCancelRequestMessage;
        }
        if (templateId == 602L) {
            allocationReportMessage.wrap(buffer, offset, end);
            return allocationReportMessage;
        }
        if (templateId == 701L) {
            orderMassActionRequestMessage.wrap(buffer, offset, end);
            return orderMassActionRequestMessage;
        }
        return null;
    }
}
