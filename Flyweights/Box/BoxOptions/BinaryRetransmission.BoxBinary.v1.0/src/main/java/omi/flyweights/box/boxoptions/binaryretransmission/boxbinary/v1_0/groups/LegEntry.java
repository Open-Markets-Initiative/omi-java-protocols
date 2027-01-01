package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Leg.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #legProductId()} starts, from the entry's start.
     */
    public static final int LEG_PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegEntry() {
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
     * Unique Identifier for the Leg: Non-FLEX Option [Message Type 20] or FLEX Option [Message Type 21]
     *
     * @return the value
     */
    public long legProductId() {
        return Codec.getIntLE(buffer, offset + LEG_PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Ratio of the Complex Instrument
     *
     * @return the value
     */
    public int legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legProductId=").append(legProductId());
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
