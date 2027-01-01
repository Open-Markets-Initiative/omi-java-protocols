package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.dispatch;

import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application.ContributorValueMessage;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application.IndexSummaryMessage;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application.IndexValueMessage;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application.IndexValueWithSessionMessage;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.messages.application.IndexValueWithStatusMessage;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template ID, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final IndexValueMessage indexValueMessage = new IndexValueMessage();

    private final ContributorValueMessage contributorValueMessage = new ContributorValueMessage();

    private final IndexSummaryMessage indexSummaryMessage = new IndexSummaryMessage();

    private final IndexValueWithStatusMessage indexValueWithStatusMessage = new IndexValueWithStatusMessage();

    private final IndexValueWithSessionMessage indexValueWithSessionMessage = new IndexValueWithSessionMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 22L) {
            indexValueMessage.wrap(buffer, offset, end);
            return indexValueMessage;
        }
        if (templateId == 23L) {
            contributorValueMessage.wrap(buffer, offset, end);
            return contributorValueMessage;
        }
        if (templateId == 24L) {
            indexSummaryMessage.wrap(buffer, offset, end);
            return indexSummaryMessage;
        }
        if (templateId == 25L) {
            indexValueWithStatusMessage.wrap(buffer, offset, end);
            return indexValueWithStatusMessage;
        }
        if (templateId == 27L) {
            indexValueWithSessionMessage.wrap(buffer, offset, end);
            return indexValueWithSessionMessage;
        }
        return null;
    }
}
