package omi.flyweights.siac.opra.output.obi.v6_4_c.dispatch;

import omi.flyweights.siac.opra.output.obi.v6_4_c.messages.application.EquityAndIndexEndOfDaySummaryMessage;
import omi.flyweights.siac.opra.output.obi.v6_4_c.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Equity And Index End Of Day Summary Message Payload selects by Equity And Index End Of Day Summary Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class EquityAndIndexEndOfDaySummaryMessagePayloadDecoder {

    private final EquityAndIndexEndOfDaySummaryMessage equityAndIndexEndOfDaySummaryMessage = new EquityAndIndexEndOfDaySummaryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public EquityAndIndexEndOfDaySummaryMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param equityAndIndexEndOfDaySummaryMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.output.obi.v6_4_c.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char equityAndIndexEndOfDaySummaryMessageType, DirectBuffer buffer, int offset, int end) {
        switch (equityAndIndexEndOfDaySummaryMessageType) {
            case ' ':
                equityAndIndexEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return equityAndIndexEndOfDaySummaryMessage;
            default:
                return null;
        }
    }
}
