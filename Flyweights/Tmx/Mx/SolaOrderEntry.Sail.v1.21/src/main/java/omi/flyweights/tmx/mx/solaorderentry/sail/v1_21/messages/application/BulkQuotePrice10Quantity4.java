package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.BulkQuotePrice10Quantity4OccurrenceEntry;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.BulkQuotePrice10Quantity4OccurrenceList;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.DecodeException;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the BulkQuotePrice10Quantity4 message from the SolaOrderEntry protocol.
 *
 * <p>
 * This is a set of messages sent by the Participant to enter Bulk Quotes. The second letter of Message Type indicates the quantity and price formats. It is acknowledged by the LA: Bulk Quote Acknowledgement message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkQuotePrice10Quantity4 extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Quote Price 10 Quantity 4";

    /**
     * The least length of the message in bytes, with no Bulk Quote Price 10 Quantity 4 Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #quoteIdentifierOnThisGroup()} starts, from the message's start.
     */
    public static final int QUOTE_IDENTIFIER_ON_THIS_GROUP_OFFSET = 24;

    /**
     * Where {@link #numberOfQuotes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTES_OFFSET = 32;

    /**
     * Where {@link #bulkQuotePrice10Quantity4Occurrence()} starts, from the message's start.
     */
    public static final int BULK_QUOTE_PRICE_10_QUANTITY_4_OCCURRENCE_OFFSET = 35;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView quoteIdentifierOnThisGroupView = new TextView(8, (byte) '0', true, false);

    private final BulkQuotePrice10Quantity4OccurrenceList bulkQuotePrice10Quantity4OccurrenceList = new BulkQuotePrice10Quantity4OccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkQuotePrice10Quantity4() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Bulk Quote Price 10 Quantity 4 Occurrence entries as {@link #numberOfQuotes()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = BULK_QUOTE_PRICE_10_QUANTITY_4_OCCURRENCE_OFFSET + bulkQuotePrice10Quantity4OccurrenceCount() * BulkQuotePrice10Quantity4OccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long bulkQuotePrice10Quantity4OccurrenceCount() {
        long count = numberOfQuotes();
        if (count < 0) {
            throw new DecodeException("Bulk Quote Price 10 Quantity 4 counts its Bulk Quote Price 10 Quantity 4 Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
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
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteIdentifierOnThisGroup() {
        return quoteIdentifierOnThisGroupView.wrap(buffer, offset + QUOTE_IDENTIFIER_ON_THIS_GROUP_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quoteIdentifierOnThisGroupRaw() {
        return Codec.getLongBE(buffer, offset + QUOTE_IDENTIFIER_ON_THIS_GROUP_OFFSET);
    }

    /**
     * Stated inline as Numeric (3)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfQuotes() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_QUOTES_OFFSET, 3);
    }

    /**
     * 1 to 280 occurrences
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfQuotes()} counts
     */
    public BulkQuotePrice10Quantity4OccurrenceList bulkQuotePrice10Quantity4Occurrence() {
        return bulkQuotePrice10Quantity4OccurrenceList.wrap(buffer, offset + BULK_QUOTE_PRICE_10_QUANTITY_4_OCCURRENCE_OFFSET, (int) bulkQuotePrice10Quantity4OccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", group=").append(group());
        builder.append(", quoteIdentifierOnThisGroup=").append(quoteIdentifierOnThisGroup());
        builder.append(", numberOfQuotes=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_QUOTES_OFFSET, 3);
        builder.append(", bulkQuotePrice10Quantity4Occurrence=[");
        BulkQuotePrice10Quantity4OccurrenceList entries = bulkQuotePrice10Quantity4Occurrence();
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
