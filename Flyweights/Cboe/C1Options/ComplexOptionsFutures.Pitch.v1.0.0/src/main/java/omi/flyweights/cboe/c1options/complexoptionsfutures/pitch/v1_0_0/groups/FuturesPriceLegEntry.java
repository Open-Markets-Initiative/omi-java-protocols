package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Futures Price Leg.
 *
 * <p>
 * The following fields repeat Futures Leg Price Count times. Futures Price Leg Index is zero-based.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FuturesPriceLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #legIndex()} starts, from the entry's start.
     */
    public static final int LEG_INDEX_OFFSET = 0;

    /**
     * Where {@link #futuresLegPrice()} starts, from the entry's start.
     */
    public static final int FUTURES_LEG_PRICE_OFFSET = 1;

    /**
     * The decimal places of {@link #futuresLegPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FUTURES_LEG_PRICE_DECIMALS = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FuturesPriceLegEntry() {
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
     * The Leg Index the future price corresponds to. Leg Index is zero-based.
     *
     * @return the value
     */
    public short legIndex() {
        return (short) (buffer.getByte(offset + LEG_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Futures leg price
     *
     * @return the raw integer, the value times ten to the power of FUTURES_LEG_PRICE_DECIMALS
     */
    public long futuresLegPrice() {
        return Codec.getLongLE(buffer, offset + FUTURES_LEG_PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legIndex=").append(legIndex());
        builder.append(", futuresLegPrice=").append(futuresLegPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
