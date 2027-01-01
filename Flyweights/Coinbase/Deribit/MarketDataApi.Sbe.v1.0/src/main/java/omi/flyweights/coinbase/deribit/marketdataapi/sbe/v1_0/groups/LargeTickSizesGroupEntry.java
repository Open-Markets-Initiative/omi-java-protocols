package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.groups;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Large Tick Sizes Group.
 *
 * <p>
 * largeTickSizes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LargeTickSizesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #largeTickSize()} starts, from the entry's start.
     */
    public static final int LARGE_TICK_SIZE_OFFSET = 0;

    /**
     * The decimal places of {@link #largeTickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_SIZE_DECIMALS = 9;

    /**
     * Where {@link #thresholdPrice()} starts, from the entry's start.
     */
    public static final int THRESHOLD_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #thresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_PRICE_DECIMALS = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LargeTickSizesGroupEntry() {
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
     * largeTickSize
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_SIZE_DECIMALS
     */
    public long largeTickSize() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_SIZE_OFFSET);
    }

    /**
     * thresholdPrice
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_PRICE_DECIMALS
     */
    public long thresholdPrice() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("largeTickSize=").append(largeTickSize());
        builder.append(", thresholdPrice=").append(thresholdPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
