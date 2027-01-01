package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.groups;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Reference Number Deltas.
 *
 * <p>
 * The block of single side deletes, one four byte reference number delta per entry at offset 4n + 7, repeated Total Number of Reference Number Deltas times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ReferenceNumberDeltasEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #referenceNumberDelta()} starts, from the entry's start.
     */
    public static final int REFERENCE_NUMBER_DELTA_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ReferenceNumberDeltasEntry() {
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
     * The order/quote reference number delta associated with the executed order.
     *
     * @return the value
     */
    public long referenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("referenceNumberDelta=").append(referenceNumberDelta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
