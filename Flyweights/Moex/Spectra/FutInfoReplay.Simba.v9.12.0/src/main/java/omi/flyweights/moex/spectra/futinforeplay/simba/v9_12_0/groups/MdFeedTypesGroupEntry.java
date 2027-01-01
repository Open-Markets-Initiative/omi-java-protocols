package omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.groups;

import omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Feed Types Group.
 *
 * <p>
 * NoMDFeedTypes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MdFeedTypesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #mdFeedType()} starts, from the entry's start.
     */
    public static final int MD_FEED_TYPE_OFFSET = 0;

    /**
     * Where {@link #marketDepth()} starts, from the entry's start.
     */
    public static final int MARKET_DEPTH_OFFSET = 25;

    /**
     * Where {@link #mdBookType()} starts, from the entry's start.
     */
    public static final int MD_BOOK_TYPE_OFFSET = 29;

    private final TextView mdFeedTypeView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MdFeedTypesGroupEntry() {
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
     * Feed type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdFeedType() {
        return mdFeedTypeView.wrap(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Order-book depth
     *
     * @return the value
     */
    public long marketDepth() {
        return Codec.getIntLE(buffer, offset + MARKET_DEPTH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order-book type
     *
     * @return the value
     */
    public long mdBookType() {
        return Codec.getIntLE(buffer, offset + MD_BOOK_TYPE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", mdBookType=").append(mdBookType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
