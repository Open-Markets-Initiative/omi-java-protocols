package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.dispatch;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.ExecutionAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.NewOrderSingle;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.OrderCancelReplaceRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.OrderCancelRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.OrderMassActionRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.OrderMassStatusRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.OrderStatusRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.RetransmitRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.Sequence;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application.Terminate;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final Sequence sequence = new Sequence();

    private final Terminate terminate = new Terminate();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final NewOrderSingle newOrderSingle = new NewOrderSingle();

    private final OrderCancelReplaceRequest orderCancelReplaceRequest = new OrderCancelReplaceRequest();

    private final OrderCancelRequest orderCancelRequest = new OrderCancelRequest();

    private final OrderMassActionRequest orderMassActionRequest = new OrderMassActionRequest();

    private final OrderMassStatusRequest orderMassStatusRequest = new OrderMassStatusRequest();

    private final OrderStatusRequest orderStatusRequest = new OrderStatusRequest();

    private final ExecutionAck executionAck = new ExecutionAck();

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
     * @throws omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 506L) {
            sequence.wrap(buffer, offset, end);
            return sequence;
        }
        if (templateId == 507L) {
            terminate.wrap(buffer, offset, end);
            return terminate;
        }
        if (templateId == 508L) {
            retransmitRequest.wrap(buffer, offset, end);
            return retransmitRequest;
        }
        if (templateId == 514L) {
            newOrderSingle.wrap(buffer, offset, end);
            return newOrderSingle;
        }
        if (templateId == 515L) {
            orderCancelReplaceRequest.wrap(buffer, offset, end);
            return orderCancelReplaceRequest;
        }
        if (templateId == 516L) {
            orderCancelRequest.wrap(buffer, offset, end);
            return orderCancelRequest;
        }
        if (templateId == 529L) {
            orderMassActionRequest.wrap(buffer, offset, end);
            return orderMassActionRequest;
        }
        if (templateId == 530L) {
            orderMassStatusRequest.wrap(buffer, offset, end);
            return orderMassStatusRequest;
        }
        if (templateId == 533L) {
            orderStatusRequest.wrap(buffer, offset, end);
            return orderStatusRequest;
        }
        if (templateId == 539L) {
            executionAck.wrap(buffer, offset, end);
            return executionAck;
        }
        return null;
    }
}
