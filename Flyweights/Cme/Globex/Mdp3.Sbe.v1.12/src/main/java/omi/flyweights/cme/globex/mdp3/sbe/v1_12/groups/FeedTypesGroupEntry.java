package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Feed Types Group.
 *
 * <p>
 * Number of repeating FeedType entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FeedTypesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #mdFeedType()} starts, from the entry's start.
     */
    public static final int MD_FEED_TYPE_OFFSET = 0;

    /**
     * Where {@link #marketDepth()} starts, from the entry's start.
     */
    public static final int MARKET_DEPTH_OFFSET = 3;

    private final TextView mdFeedTypeView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FeedTypesGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Describes a class of service for a given data feed. GBX- Real Book, GBI-Implied Book
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdFeedType() {
        return mdFeedTypeView.wrap(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Describes a class of service for a given data feed. GBX- Real Book, GBI-Implied Book
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdFeedTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Book depth
     *
     * @return the value
     */
    public byte marketDepth() {
        return buffer.getByte(offset + MARKET_DEPTH_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdFeedType=").append(mdFeedType());
        builder.append(", marketDepth=").append(marketDepth());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
