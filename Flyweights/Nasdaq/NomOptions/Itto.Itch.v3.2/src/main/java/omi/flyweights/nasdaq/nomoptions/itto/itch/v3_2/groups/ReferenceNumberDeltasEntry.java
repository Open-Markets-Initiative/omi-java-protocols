package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.groups;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Flyweight;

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
