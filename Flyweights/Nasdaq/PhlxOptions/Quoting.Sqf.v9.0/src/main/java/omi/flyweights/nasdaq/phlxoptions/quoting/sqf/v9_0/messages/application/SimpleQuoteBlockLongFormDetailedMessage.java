package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.SimpleQuotesLongFormEntry;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.groups.SimpleQuotesLongFormList;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the SimpleQuoteBlockLongFormDetailedMessage message from the Quoting protocol.
 *
 * <p>
 * Simple Quote Block (long form) including SentTimestamp, results in a Detailed Quote Block Reply (Qs).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleQuoteBlockLongFormDetailedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Quote Block Long Form Detailed Message";

    /**
     * The least length of the message in bytes, with no Simple Quotes Long Form entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 22;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 0;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 4;

    /**
     * Where {@link #sentTimestamp()} starts, from the message's start.
     */
    public static final int SENT_TIMESTAMP_OFFSET = 12;

    /**
     * Where {@link #quoteCount()} starts, from the message's start.
     */
    public static final int QUOTE_COUNT_OFFSET = 20;

    /**
     * Where {@link #simpleQuotesLongForm()} starts, from the message's start.
     */
    public static final int SIMPLE_QUOTES_LONG_FORM_OFFSET = 22;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final SimpleQuotesLongFormList simpleQuotesLongFormList = new SimpleQuotesLongFormList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleQuoteBlockLongFormDetailedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Simple Quotes Long Form entries as {@link #quoteCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SIMPLE_QUOTES_LONG_FORM_OFFSET + (long) quoteCount() * SimpleQuotesLongFormEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    /**
     * UNIX epoch time in nanoseconds. Time the message is sent to the Exchange; passed to CAT
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sentTimestamp() {
        return Codec.getLongBE(buffer, offset + SENT_TIMESTAMP_OFFSET);
    }

    /**
     * Number of quotes in the message (1 to 200)
     *
     * @return the value
     */
    public int quoteCount() {
        return Codec.getShortBE(buffer, offset + QUOTE_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Quotes of a Simple Quote Block (long form)
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCount()} counts
     */
    public SimpleQuotesLongFormList simpleQuotesLongForm() {
        return simpleQuotesLongFormList.wrap(buffer, offset + SIMPLE_QUOTES_LONG_FORM_OFFSET, quoteCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", sentTimestamp=").append(sentTimestamp());
        builder.append(", quoteCount=").append(quoteCount());
        builder.append(", simpleQuotesLongForm=[");
        SimpleQuotesLongFormList entries = simpleQuotesLongForm();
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
