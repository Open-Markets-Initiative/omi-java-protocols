package omi.flyweights.siac.cts.output.cta.v1_91.dispatch;

import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.PriorDayTradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.messages.application.PriorDayTradeMessage;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Prior Day Message Payload selects by Prior Day Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PriorDayMessagePayloadDecoder {

    private final PriorDayTradeMessage priorDayTradeMessage = new PriorDayTradeMessage();

    private final PriorDayTradeCancelErrorMessage priorDayTradeCancelErrorMessage = new PriorDayTradeCancelErrorMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PriorDayMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param priorDayMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cts.output.cta.v1_91.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char priorDayMessageType, DirectBuffer buffer, int offset, int end) {
        switch (priorDayMessageType) {
            case 'T':
                priorDayTradeMessage.wrap(buffer, offset, end);
                return priorDayTradeMessage;
            case 'X':
                priorDayTradeCancelErrorMessage.wrap(buffer, offset, end);
                return priorDayTradeCancelErrorMessage;
            default:
                return null;
        }
    }
}
