package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.groups;

import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Codec;
import omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Dac Delta.
 *
 * <p>
 * Repeating delta value for DAC auctions. Repeats DAC Delta Count times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DacDeltaEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #deltaValue()} starts, from the entry's start.
     */
    public static final int DELTA_VALUE_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DacDeltaEntry() {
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
     * Delta value, from -1.0000 to 1.0000 (four implied decimal places).
     *
     * @return the value
     */
    public short deltaValue() {
        return Codec.getShortLE(buffer, offset + DELTA_VALUE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("deltaValue=").append(deltaValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
