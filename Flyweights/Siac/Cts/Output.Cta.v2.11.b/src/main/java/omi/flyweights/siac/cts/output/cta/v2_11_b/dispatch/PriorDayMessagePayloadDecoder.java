package omi.flyweights.siac.cts.output.cta.v2_11_b.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalPriorDayTradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalPriorDayTradeCorrectionMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalPriorDayTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.PriorDayTradeCancelErrorMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.PriorDayTradeCorrectionMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.PriorDayTradeMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Prior Day Message Payload selects by Prior Day Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PriorDayMessagePayloadDecoder {

    private final PriorDayTradeCorrectionMessage priorDayTradeCorrectionMessage = new PriorDayTradeCorrectionMessage();

    private final PriorDayTradeMessage priorDayTradeMessage = new PriorDayTradeMessage();

    private final PriorDayTradeCancelErrorMessage priorDayTradeCancelErrorMessage = new PriorDayTradeCancelErrorMessage();

    private final FractionalPriorDayTradeCorrectionMessage fractionalPriorDayTradeCorrectionMessage = new FractionalPriorDayTradeCorrectionMessage();

    private final FractionalPriorDayTradeMessage fractionalPriorDayTradeMessage = new FractionalPriorDayTradeMessage();

    private final FractionalPriorDayTradeCancelErrorMessage fractionalPriorDayTradeCancelErrorMessage = new FractionalPriorDayTradeCancelErrorMessage();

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
     * @throws omi.flyweights.siac.cts.output.cta.v2_11_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char priorDayMessageType, DirectBuffer buffer, int offset, int end) {
        switch (priorDayMessageType) {
            case 'C':
                priorDayTradeCorrectionMessage.wrap(buffer, offset, end);
                return priorDayTradeCorrectionMessage;
            case 'T':
                priorDayTradeMessage.wrap(buffer, offset, end);
                return priorDayTradeMessage;
            case 'X':
                priorDayTradeCancelErrorMessage.wrap(buffer, offset, end);
                return priorDayTradeCancelErrorMessage;
            case 'O':
                fractionalPriorDayTradeCorrectionMessage.wrap(buffer, offset, end);
                return fractionalPriorDayTradeCorrectionMessage;
            case 'R':
                fractionalPriorDayTradeMessage.wrap(buffer, offset, end);
                return fractionalPriorDayTradeMessage;
            case 'E':
                fractionalPriorDayTradeCancelErrorMessage.wrap(buffer, offset, end);
                return fractionalPriorDayTradeCancelErrorMessage;
            default:
                return null;
        }
    }
}
