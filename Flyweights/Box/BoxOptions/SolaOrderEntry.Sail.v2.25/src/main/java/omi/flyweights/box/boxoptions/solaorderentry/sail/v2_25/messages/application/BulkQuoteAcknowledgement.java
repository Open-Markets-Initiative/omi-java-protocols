package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.BulkQuoteAcknowledgementOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.BulkQuoteAcknowledgementOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the BulkQuoteAcknowledgement message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkQuoteAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Quote Acknowledgement";

    /**
     * The least length of the message in bytes, with no Bulk Quote Acknowledgement Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 2;

    /**
     * Where {@link #numberOfQuotesInError()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTES_IN_ERROR_OFFSET = 10;

    /**
     * Where {@link #bulkQuoteAcknowledgementOccurrence()} starts, from the message's start.
     */
    public static final int BULK_QUOTE_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET = 13;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView quoteIdView = new TextView(8, (byte) '0', true, false);

    private final BulkQuoteAcknowledgementOccurrenceList bulkQuoteAcknowledgementOccurrenceList = new BulkQuoteAcknowledgementOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkQuoteAcknowledgement() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Bulk Quote Acknowledgement Occurrence entries as {@link #numberOfQuotesInError()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = BULK_QUOTE_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET + bulkQuoteAcknowledgementOccurrenceCount() * BulkQuoteAcknowledgementOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long bulkQuoteAcknowledgementOccurrenceCount() {
        long count = numberOfQuotesInError();
        if (count < 0) {
            throw new DecodeException("Bulk Quote Acknowledgement counts its Bulk Quote Acknowledgement Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteId() {
        return quoteIdView.wrap(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteIdRaw() {
        return Codec.getLongBE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfQuotesInError() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_QUOTES_IN_ERROR_OFFSET, 3);
    }

    /**
     * The guide states this block as 1 to 280 occurrences.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfQuotesInError()} counts
     */
    public BulkQuoteAcknowledgementOccurrenceList bulkQuoteAcknowledgementOccurrence() {
        return bulkQuoteAcknowledgementOccurrenceList.wrap(buffer, offset + BULK_QUOTE_ACKNOWLEDGEMENT_OCCURRENCE_OFFSET, (int) bulkQuoteAcknowledgementOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", numberOfQuotesInError=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_QUOTES_IN_ERROR_OFFSET, 3);
        builder.append(", bulkQuoteAcknowledgementOccurrence=[");
        BulkQuoteAcknowledgementOccurrenceList entries = bulkQuoteAcknowledgementOccurrence();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
