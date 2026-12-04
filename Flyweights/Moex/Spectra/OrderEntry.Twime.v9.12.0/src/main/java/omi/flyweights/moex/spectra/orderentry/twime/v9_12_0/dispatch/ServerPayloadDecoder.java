package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.dispatch;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.BusinessMessageRejectMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.EmptyBookMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentAckMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentRejectMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionMultilegReportMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionSingleReportMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.FloodRejectMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergResponseMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleResponseMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelResponseMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelResponseMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceResponseMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmissionMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.SequenceMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.SessionRejectMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.SystemEventMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application.TerminateMessage;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerPayloadDecoder {

    private final EstablishmentAckMessage establishmentAckMessage = new EstablishmentAckMessage();

    private final EstablishmentRejectMessage establishmentRejectMessage = new EstablishmentRejectMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final RetransmissionMessage retransmissionMessage = new RetransmissionMessage();

    private final SequenceMessage sequenceMessage = new SequenceMessage();

    private final FloodRejectMessage floodRejectMessage = new FloodRejectMessage();

    private final SessionRejectMessage sessionRejectMessage = new SessionRejectMessage();

    private final BusinessMessageRejectMessage businessMessageRejectMessage = new BusinessMessageRejectMessage();

    private final NewOrderSingleResponseMessage newOrderSingleResponseMessage = new NewOrderSingleResponseMessage();

    private final NewOrderIcebergResponseMessage newOrderIcebergResponseMessage = new NewOrderIcebergResponseMessage();

    private final OrderCancelResponseMessage orderCancelResponseMessage = new OrderCancelResponseMessage();

    private final OrderReplaceResponseMessage orderReplaceResponseMessage = new OrderReplaceResponseMessage();

    private final OrderMassCancelResponseMessage orderMassCancelResponseMessage = new OrderMassCancelResponseMessage();

    private final ExecutionSingleReportMessage executionSingleReportMessage = new ExecutionSingleReportMessage();

    private final ExecutionMultilegReportMessage executionMultilegReportMessage = new ExecutionMultilegReportMessage();

    private final EmptyBookMessage emptyBookMessage = new EmptyBookMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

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
     * @throws omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 5001L) {
            establishmentAckMessage.wrap(buffer, offset, end);
            return establishmentAckMessage;
        }
        if (templateId == 5002L) {
            establishmentRejectMessage.wrap(buffer, offset, end);
            return establishmentRejectMessage;
        }
        if (templateId == 5003L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 5005L) {
            retransmissionMessage.wrap(buffer, offset, end);
            return retransmissionMessage;
        }
        if (templateId == 5006L) {
            sequenceMessage.wrap(buffer, offset, end);
            return sequenceMessage;
        }
        if (templateId == 5007L) {
            floodRejectMessage.wrap(buffer, offset, end);
            return floodRejectMessage;
        }
        if (templateId == 5008L) {
            sessionRejectMessage.wrap(buffer, offset, end);
            return sessionRejectMessage;
        }
        if (templateId == 5009L) {
            businessMessageRejectMessage.wrap(buffer, offset, end);
            return businessMessageRejectMessage;
        }
        if (templateId == 7015L) {
            newOrderSingleResponseMessage.wrap(buffer, offset, end);
            return newOrderSingleResponseMessage;
        }
        if (templateId == 7016L) {
            newOrderIcebergResponseMessage.wrap(buffer, offset, end);
            return newOrderIcebergResponseMessage;
        }
        if (templateId == 7017L) {
            orderCancelResponseMessage.wrap(buffer, offset, end);
            return orderCancelResponseMessage;
        }
        if (templateId == 7018L) {
            orderReplaceResponseMessage.wrap(buffer, offset, end);
            return orderReplaceResponseMessage;
        }
        if (templateId == 7007L) {
            orderMassCancelResponseMessage.wrap(buffer, offset, end);
            return orderMassCancelResponseMessage;
        }
        if (templateId == 7019L) {
            executionSingleReportMessage.wrap(buffer, offset, end);
            return executionSingleReportMessage;
        }
        if (templateId == 7020L) {
            executionMultilegReportMessage.wrap(buffer, offset, end);
            return executionMultilegReportMessage;
        }
        if (templateId == 7010L) {
            emptyBookMessage.wrap(buffer, offset, end);
            return emptyBookMessage;
        }
        if (templateId == 7014L) {
            systemEventMessage.wrap(buffer, offset, end);
            return systemEventMessage;
        }
        return null;
    }
}
