package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Rate Precision Group.
 *
 * <p>
 * RatePrecisionGrp
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RatePrecisionGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #minimumValue()} starts, from the entry's start.
     */
    public static final int MINIMUM_VALUE_OFFSET = 0;

    /**
     * The decimal places of {@link #minimumValue()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_VALUE_DECIMALS = 8;

    /**
     * Where {@link #maximumValue()} starts, from the entry's start.
     */
    public static final int MAXIMUM_VALUE_OFFSET = 8;

    /**
     * The decimal places of {@link #maximumValue()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_VALUE_DECIMALS = 8;

    /**
     * Where {@link #ratePrecision()} starts, from the entry's start.
     */
    public static final int RATE_PRECISION_OFFSET = 16;

    /**
     * Where {@link #rightDps()} starts, from the entry's start.
     */
    public static final int RIGHT_DPS_OFFSET = 24;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RatePrecisionGroupEntry() {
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
     * MinimumValue
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_VALUE_DECIMALS
     */
    public long minimumValue() {
        return Codec.getLongBE(buffer, offset + MINIMUM_VALUE_OFFSET);
    }

    /**
     * MaximumValue
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_VALUE_DECIMALS
     */
    public long maximumValue() {
        return Codec.getLongBE(buffer, offset + MAXIMUM_VALUE_OFFSET);
    }

    /**
     * RatePrecision
     *
     * @return the value
     */
    public long ratePrecision() {
        return Codec.getLongBE(buffer, offset + RATE_PRECISION_OFFSET);
    }

    /**
     * RightDps
     *
     * @return the value
     */
    public short rightDps() {
        return (short) (buffer.getByte(offset + RIGHT_DPS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("minimumValue=").append(minimumValue());
        builder.append(", maximumValue=").append(maximumValue());
        builder.append(", ratePrecision=").append(ratePrecision());
        builder.append(", rightDps=").append(rightDps());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
