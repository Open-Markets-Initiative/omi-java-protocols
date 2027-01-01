package omi.flyweights.siac.cts.output.cta.v2_11_b.dispatch;

import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ConsolidatedEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ConsolidatedStartOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalConsolidatedEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.FractionalParticipantEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ParticipantEndOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application.ParticipantStartOfDaySummaryMessage;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Summary Message Payload selects by Summary Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SummaryMessagePayloadDecoder {

    private final ConsolidatedStartOfDaySummaryMessage consolidatedStartOfDaySummaryMessage = new ConsolidatedStartOfDaySummaryMessage();

    private final ParticipantStartOfDaySummaryMessage participantStartOfDaySummaryMessage = new ParticipantStartOfDaySummaryMessage();

    private final ConsolidatedEndOfDaySummaryMessage consolidatedEndOfDaySummaryMessage = new ConsolidatedEndOfDaySummaryMessage();

    private final FractionalConsolidatedEndOfDaySummaryMessage fractionalConsolidatedEndOfDaySummaryMessage = new FractionalConsolidatedEndOfDaySummaryMessage();

    private final ParticipantEndOfDaySummaryMessage participantEndOfDaySummaryMessage = new ParticipantEndOfDaySummaryMessage();

    private final FractionalParticipantEndOfDaySummaryMessage fractionalParticipantEndOfDaySummaryMessage = new FractionalParticipantEndOfDaySummaryMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SummaryMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param summaryMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cts.output.cta.v2_11_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char summaryMessageType, DirectBuffer buffer, int offset, int end) {
        switch (summaryMessageType) {
            case 'A':
                consolidatedStartOfDaySummaryMessage.wrap(buffer, offset, end);
                return consolidatedStartOfDaySummaryMessage;
            case 'B':
                participantStartOfDaySummaryMessage.wrap(buffer, offset, end);
                return participantStartOfDaySummaryMessage;
            case 'C':
                consolidatedEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return consolidatedEndOfDaySummaryMessage;
            case 'T':
                fractionalConsolidatedEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return fractionalConsolidatedEndOfDaySummaryMessage;
            case 'D':
                participantEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return participantEndOfDaySummaryMessage;
            case 'P':
                fractionalParticipantEndOfDaySummaryMessage.wrap(buffer, offset, end);
                return fractionalParticipantEndOfDaySummaryMessage;
            default:
                return null;
        }
    }
}
