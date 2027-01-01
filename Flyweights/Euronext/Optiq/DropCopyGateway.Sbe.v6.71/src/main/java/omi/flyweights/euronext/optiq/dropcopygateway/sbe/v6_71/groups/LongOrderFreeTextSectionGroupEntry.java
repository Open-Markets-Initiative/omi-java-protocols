package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Order Free Text Section Group.
 *
 * <p>
 * FreeTextSection
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOrderFreeTextSectionGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #freeText()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_OFFSET = 0;

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOrderFreeTextSectionGroupEntry() {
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
     * freeText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("freeText=").append(freeText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
