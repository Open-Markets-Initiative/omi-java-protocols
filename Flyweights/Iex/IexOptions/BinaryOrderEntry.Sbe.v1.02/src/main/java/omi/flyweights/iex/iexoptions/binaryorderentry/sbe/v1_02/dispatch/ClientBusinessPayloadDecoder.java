package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.dispatch;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.MassCancelRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.NewBulkQuoteMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.NewOrderSingleMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.OrderCancelReplaceRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.OrderCancelRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.PurgeRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.RiskActionRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.RiskLimitUpdateRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Business Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientBusinessPayloadDecoder {

    private final NewOrderSingleMessage newOrderSingleMessage = new NewOrderSingleMessage();

    private final OrderCancelReplaceRequestMessage orderCancelReplaceRequestMessage = new OrderCancelReplaceRequestMessage();

    private final OrderCancelRequestMessage orderCancelRequestMessage = new OrderCancelRequestMessage();

    private final NewBulkQuoteMessage newBulkQuoteMessage = new NewBulkQuoteMessage();

    private final MassCancelRequestMessage massCancelRequestMessage = new MassCancelRequestMessage();

    private final PurgeRequestMessage purgeRequestMessage = new PurgeRequestMessage();

    private final RiskLimitUpdateRequestMessage riskLimitUpdateRequestMessage = new RiskLimitUpdateRequestMessage();

    private final RiskActionRequestMessage riskActionRequestMessage = new RiskActionRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientBusinessPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            newOrderSingleMessage.wrap(buffer, offset, end);
            return newOrderSingleMessage;
        }
        if (templateId == 2L) {
            orderCancelReplaceRequestMessage.wrap(buffer, offset, end);
            return orderCancelReplaceRequestMessage;
        }
        if (templateId == 3L) {
            orderCancelRequestMessage.wrap(buffer, offset, end);
            return orderCancelRequestMessage;
        }
        if (templateId == 4L) {
            newBulkQuoteMessage.wrap(buffer, offset, end);
            return newBulkQuoteMessage;
        }
        if (templateId == 5L) {
            massCancelRequestMessage.wrap(buffer, offset, end);
            return massCancelRequestMessage;
        }
        if (templateId == 6L) {
            purgeRequestMessage.wrap(buffer, offset, end);
            return purgeRequestMessage;
        }
        if (templateId == 51L) {
            riskLimitUpdateRequestMessage.wrap(buffer, offset, end);
            return riskLimitUpdateRequestMessage;
        }
        if (templateId == 52L) {
            riskActionRequestMessage.wrap(buffer, offset, end);
            return riskActionRequestMessage;
        }
        return null;
    }
}
