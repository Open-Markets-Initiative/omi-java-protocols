package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.BlockStatusCode;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.DetailedQuoteResponsesEntry;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.DetailedQuoteResponsesList;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the DetailedQuoteBlockReplyMessage message from the Quoting protocol.
 *
 * <p>
 * Detailed Quote Reply Message including SentTimestamp. Response to Qa, Qm and Qd; adds individual Bid/Ask sequence numbers. Unsequenced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DetailedQuoteBlockReplyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Detailed Quote Block Reply Message";

    /**
     * The least length of the message in bytes, with no Detailed Quote Responses entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 25;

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
     * Where {@link #blockStatusCode()} starts, from the message's start.
     */
    public static final int BLOCK_STATUS_CODE_OFFSET = 20;

    /**
     * Where {@link #quoteCount()} starts, from the message's start.
     */
    public static final int QUOTE_COUNT_OFFSET = 21;

    /**
     * Where {@link #validQuoteCount()} starts, from the message's start.
     */
    public static final int VALID_QUOTE_COUNT_OFFSET = 23;

    /**
     * Where {@link #detailedQuoteResponses()} starts, from the message's start.
     */
    public static final int DETAILED_QUOTE_RESPONSES_OFFSET = 25;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final DetailedQuoteResponsesList detailedQuoteResponsesList = new DetailedQuoteResponsesList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DetailedQuoteBlockReplyMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Detailed Quote Responses entries as {@link #quoteCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = DETAILED_QUOTE_RESPONSES_OFFSET + (long) quoteCount() * DetailedQuoteResponsesEntry.BYTE_LENGTH;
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
     * See Status Code Appendix
     *
     * @return the value, or null when the protocol declares none for {@link #blockStatusCodeRaw()}
     */
    public BlockStatusCode blockStatusCode() {
        return BlockStatusCode.get(blockStatusCodeRaw());
    }

    /**
     * See Status Code Appendix
     *
     * @return the value as it was sent
     */
    public char blockStatusCodeRaw() {
        return (char) (buffer.getByte(offset + BLOCK_STATUS_CODE_OFFSET) & 0xFF);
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
     * The number of valid quotes in the submitted quote block. A valid quote is a quote or purge (0 x 0 quote) that has a Quote Status Code of space
     *
     * @return the value
     */
    public int validQuoteCount() {
        return Codec.getShortBE(buffer, offset + VALID_QUOTE_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * 1-200 quote responses of a Detailed Quote Block Reply, one per quote of the submitted block
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCount()} counts
     */
    public DetailedQuoteResponsesList detailedQuoteResponses() {
        return detailedQuoteResponsesList.wrap(buffer, offset + DETAILED_QUOTE_RESPONSES_OFFSET, quoteCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", sentTimestamp=").append(sentTimestamp());
        BlockStatusCode blockStatusCode = blockStatusCode();
        if (blockStatusCode == null) {
            builder.append(", blockStatusCode=").append(blockStatusCodeRaw());
        }
        else {
            builder.append(", blockStatusCode=").append(blockStatusCode.name());
        }
        builder.append(", quoteCount=").append(quoteCount());
        builder.append(", validQuoteCount=").append(validQuoteCount());
        builder.append(", detailedQuoteResponses=[");
        DetailedQuoteResponsesList entries = detailedQuoteResponses();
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
