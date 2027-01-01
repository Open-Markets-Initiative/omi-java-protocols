package omi.flyweights.siac.cts.output.cta.v2_11_b.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.EndOfEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.EndOfStartOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.StartOfEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.StartOfStartOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.SymbolReferenceDataMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Administrative Message Payload selects by Administrative Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class AdministrativeMessagePayloadDecoder {

    private final StartOfEndOfDaySummaryMessage startOfEndOfDaySummaryMessage = new StartOfEndOfDaySummaryMessage();

    private final EndOfEndOfDaySummaryMessage endOfEndOfDaySummaryMessage = new EndOfEndOfDaySummaryMessage();

    private final StartOfStartOfDaySummaryMessage startOfStartOfDaySummaryMessage = new StartOfStartOfDaySummaryMessage();

    private final EndOfStartOfDaySummaryMessage endOfStartOfDaySummaryMessage = new EndOfStartOfDaySummaryMessage();

    private final SymbolReferenceDataMessage symbolReferenceDataMessage = new SymbolReferenceDataMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public AdministrativeMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param administrativeMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cts.output.cta.v2_11_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char administrativeMessageType, DirectBuffer buffer, int offset, int end) {
        switch (administrativeMessageType) {
            case 'A':
                startOfEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return startOfEndOfDaySummaryMessage;
            case 'B':
                endOfEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return endOfEndOfDaySummaryMessage;
            case 'C':
                startOfStartOfDaySummaryMessage.wrap(buffer, offset, end);
                return startOfStartOfDaySummaryMessage;
            case 'D':
                endOfStartOfDaySummaryMessage.wrap(buffer, offset, end);
                return endOfStartOfDaySummaryMessage;
            case 'S':
                symbolReferenceDataMessage.wrap(buffer, offset, end);
                return symbolReferenceDataMessage;
            default:
                return null;
        }
    }
}
