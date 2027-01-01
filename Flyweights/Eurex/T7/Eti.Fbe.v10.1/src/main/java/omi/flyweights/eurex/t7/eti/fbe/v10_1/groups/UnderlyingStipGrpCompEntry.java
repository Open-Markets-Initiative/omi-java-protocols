package omi.flyweights.eurex.t7.eti.fbe.v10_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Underlying Stip Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class UnderlyingStipGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #underlyingStipValue()} starts, from the entry's start.
     */
    public static final int UNDERLYING_STIP_VALUE_OFFSET = 0;

    /**
     * Where {@link #underlyingStipType()} starts, from the entry's start.
     */
    public static final int UNDERLYING_STIP_TYPE_OFFSET = 32;

    private final TextView underlyingStipValueView = new TextView(32, (byte) ' ', false, true);

    private final TextView underlyingStipTypeView = new TextView(7, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public UnderlyingStipGrpCompEntry() {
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
     * Underlying Stip Value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingStipValue() {
        return underlyingStipValueView.wrap(buffer, offset + UNDERLYING_STIP_VALUE_OFFSET);
    }

    /**
     * Underlying Stip Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingStipType() {
        return underlyingStipTypeView.wrap(buffer, offset + UNDERLYING_STIP_TYPE_OFFSET);
    }

    /**
     * Underlying Stip Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingStipTypeRaw() {
        return Codec.getUnsigned7BE(buffer, offset + UNDERLYING_STIP_TYPE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("underlyingStipValue=").append(underlyingStipValue());
        builder.append(", underlyingStipType=").append(underlyingStipType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
