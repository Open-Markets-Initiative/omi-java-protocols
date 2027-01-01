package omi.flyweights.moex.asts.orderentry.twime.v1_2.dispatch;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.BusinessMessageRejectMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordAckMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordRejectMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentAckMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentRejectMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.ExecutionReportMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.RetransmissionMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.SequenceMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.SessionRejectMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application.TerminateMessage;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final RetransmissionMessage retransmissionMessage = new RetransmissionMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final SessionRejectMessage sessionRejectMessage = new SessionRejectMessage();

    private final EstablishmentAckMessage establishmentAckMessage = new EstablishmentAckMessage();

    private final EstablishmentRejectMessage establishmentRejectMessage = new EstablishmentRejectMessage();

    private final ChangePasswordAckMessage changePasswordAckMessage = new ChangePasswordAckMessage();

    private final ChangePasswordRejectMessage changePasswordRejectMessage = new ChangePasswordRejectMessage();

    private final BusinessMessageRejectMessage businessMessageRejectMessage = new BusinessMessageRejectMessage();

    private final ExecutionReportMessage executionReportMessage = new ExecutionReportMessage();

    private final OrderMassCancelReportMessage orderMassCancelReportMessage = new OrderMassCancelReportMessage();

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
     * @throws omi.flyweights.moex.asts.orderentry.twime.v1_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 3L) {
            retransmissionMessage.wrap(buffer, offset, end);
            return retransmissionMessage;
        }
        if (templateId == 4L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 5L) {
            sessionRejectMessage.wrap(buffer, offset, end);
            return sessionRejectMessage;
        }
        if (templateId == 7L) {
            establishmentAckMessage.wrap(buffer, offset, end);
            return establishmentAckMessage;
        }
        if (templateId == 8L) {
            establishmentRejectMessage.wrap(buffer, offset, end);
            return establishmentRejectMessage;
        }
        if (templateId == 10L) {
            changePasswordAckMessage.wrap(buffer, offset, end);
            return changePasswordAckMessage;
        }
        if (templateId == 11L) {
            changePasswordRejectMessage.wrap(buffer, offset, end);
            return changePasswordRejectMessage;
        }
        if (templateId == 12L) {
            businessMessageRejectMessage.wrap(buffer, offset, end);
            return businessMessageRejectMessage;
        }
        if (templateId == 17L) {
            executionReportMessage.wrap(buffer, offset, end);
            return executionReportMessage;
        }
        if (templateId == 18L) {
            orderMassCancelReportMessage.wrap(buffer, offset, end);
            return orderMassCancelReportMessage;
        }
        return null;
    }
}
