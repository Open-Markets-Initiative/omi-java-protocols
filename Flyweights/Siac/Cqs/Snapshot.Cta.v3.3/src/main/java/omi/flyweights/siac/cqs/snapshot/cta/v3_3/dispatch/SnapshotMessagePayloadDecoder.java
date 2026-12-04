package omi.flyweights.siac.cqs.snapshot.cta.v3_3.dispatch;

import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.ConsolidatedSnapshotMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.FinraSnapshotMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.LineIntegrityMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.OddLotQuoteSnapshotMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.ParticipantSnapshotMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.messages.application.SymbolReferenceDataMessage;
import omi.flyweights.siac.cqs.snapshot.cta.v3_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Snapshot Message Payload selects by Snapshot Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SnapshotMessagePayloadDecoder {

    private final LineIntegrityMessage lineIntegrityMessage = new LineIntegrityMessage();

    private final SymbolReferenceDataMessage symbolReferenceDataMessage = new SymbolReferenceDataMessage();

    private final MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage marketWideCircuitBreakerDeclineLevelStatusSnapshotMessage = new MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage();

    private final ConsolidatedSnapshotMessage consolidatedSnapshotMessage = new ConsolidatedSnapshotMessage();

    private final ParticipantSnapshotMessage participantSnapshotMessage = new ParticipantSnapshotMessage();

    private final FinraSnapshotMessage finraSnapshotMessage = new FinraSnapshotMessage();

    private final OddLotQuoteSnapshotMessage oddLotQuoteSnapshotMessage = new OddLotQuoteSnapshotMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SnapshotMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param snapshotMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.cqs.snapshot.cta.v3_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char snapshotMessageType, DirectBuffer buffer, int offset, int end) {
        switch (snapshotMessageType) {
            case 'T':
                lineIntegrityMessage.wrap(buffer, offset, end);
                return lineIntegrityMessage;
            case 'S':
                symbolReferenceDataMessage.wrap(buffer, offset, end);
                return symbolReferenceDataMessage;
            case 'K':
                marketWideCircuitBreakerDeclineLevelStatusSnapshotMessage.wrap(buffer, offset, end);
                return marketWideCircuitBreakerDeclineLevelStatusSnapshotMessage;
            case 'A':
                consolidatedSnapshotMessage.wrap(buffer, offset, end);
                return consolidatedSnapshotMessage;
            case 'P':
                participantSnapshotMessage.wrap(buffer, offset, end);
                return participantSnapshotMessage;
            case 'F':
                finraSnapshotMessage.wrap(buffer, offset, end);
                return finraSnapshotMessage;
            case 'O':
                oddLotQuoteSnapshotMessage.wrap(buffer, offset, end);
                return oddLotQuoteSnapshotMessage;
            default:
                return null;
        }
    }
}
