package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.dispatch;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.Establish;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.ExecutionAck;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.MassQuote;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.Negotiate;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.NewOrderCross;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.NewOrderSingle;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.OrderCancelReplaceRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.OrderCancelRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.OrderMassActionRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.OrderMassStatusRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.OrderStatusRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.PartyDetailsDefinitionRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.PartyDetailsListRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.QuoteCancel;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.RequestForQuote;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.RetransmitRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.SecurityDefinitionRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.Sequence;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.messages.application.Terminate;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientPayloadDecoder {

    private final Negotiate negotiate = new Negotiate();

    private final Establish establish = new Establish();

    private final Sequence sequence = new Sequence();

    private final Terminate terminate = new Terminate();

    private final RetransmitRequest retransmitRequest = new RetransmitRequest();

    private final NewOrderSingle newOrderSingle = new NewOrderSingle();

    private final OrderCancelReplaceRequest orderCancelReplaceRequest = new OrderCancelReplaceRequest();

    private final OrderCancelRequest orderCancelRequest = new OrderCancelRequest();

    private final MassQuote massQuote = new MassQuote();

    private final PartyDetailsDefinitionRequest partyDetailsDefinitionRequest = new PartyDetailsDefinitionRequest();

    private final QuoteCancel quoteCancel = new QuoteCancel();

    private final OrderMassActionRequest orderMassActionRequest = new OrderMassActionRequest();

    private final OrderMassStatusRequest orderMassStatusRequest = new OrderMassStatusRequest();

    private final OrderStatusRequest orderStatusRequest = new OrderStatusRequest();

    private final PartyDetailsListRequest partyDetailsListRequest = new PartyDetailsListRequest();

    private final ExecutionAck executionAck = new ExecutionAck();

    private final RequestForQuote requestForQuote = new RequestForQuote();

    private final NewOrderCross newOrderCross = new NewOrderCross();

    private final SecurityDefinitionRequest securityDefinitionRequest = new SecurityDefinitionRequest();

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
     * @throws omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 500L) {
            negotiate.wrap(buffer, offset, end);
            return negotiate;
        }
        if (templateId == 503L) {
            establish.wrap(buffer, offset, end);
            return establish;
        }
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
        if (templateId == 517L) {
            massQuote.wrap(buffer, offset, end);
            return massQuote;
        }
        if (templateId == 518L) {
            partyDetailsDefinitionRequest.wrap(buffer, offset, end);
            return partyDetailsDefinitionRequest;
        }
        if (templateId == 528L) {
            quoteCancel.wrap(buffer, offset, end);
            return quoteCancel;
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
        if (templateId == 537L) {
            partyDetailsListRequest.wrap(buffer, offset, end);
            return partyDetailsListRequest;
        }
        if (templateId == 539L) {
            executionAck.wrap(buffer, offset, end);
            return executionAck;
        }
        if (templateId == 543L) {
            requestForQuote.wrap(buffer, offset, end);
            return requestForQuote;
        }
        if (templateId == 544L) {
            newOrderCross.wrap(buffer, offset, end);
            return newOrderCross;
        }
        if (templateId == 560L) {
            securityDefinitionRequest.wrap(buffer, offset, end);
            return securityDefinitionRequest;
        }
        return null;
    }
}
