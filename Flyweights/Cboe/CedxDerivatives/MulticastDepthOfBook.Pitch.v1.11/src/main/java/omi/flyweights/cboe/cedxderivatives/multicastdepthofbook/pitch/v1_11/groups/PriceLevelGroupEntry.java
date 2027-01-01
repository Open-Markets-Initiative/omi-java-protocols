package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.groups;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Price Level Group.
 *
 * <p>
 * Price Level
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PriceLevelGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #priceLevel()} starts, from the entry's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 0;

    /**
     * The decimal places of {@link #priceLevel()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LEVEL_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the entry's start.
     */
    public static final int VOLUME_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PriceLevelGroupEntry() {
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
     * Price Level
     *
     * @return the raw integer, the value times ten to the power of PRICE_LEVEL_DECIMALS
     */
    public long priceLevel() {
        return Codec.getLongLE(buffer, offset + PRICE_LEVEL_OFFSET);
    }

    /**
     * Total volume of responses at this Price Level
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("priceLevel=").append(priceLevel());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
